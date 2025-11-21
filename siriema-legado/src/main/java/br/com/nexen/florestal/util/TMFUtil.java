package br.com.nexen.florestal.util;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.DescontoSolicitadoTMF;
import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class TMFUtil {

	/**
	 * CALCULO DO DESCONTO PARA A TMF
	 */
	public static Double calculaDesconto(XFacadeContext facadeContext,
			Caf cafDestinatario, TMF tmf, List<DescontoTMF> descontosTMF) {
		Double valorDescontoTMF = 0d;
		Double saldoDescontoSolicitadoTMF = 0d;
		Double saldoDescontoTMF = 0d;
		Double descontoTotalTMF = 0d;
		Integer anoReferencia = CalendarioUtil.getAnoAtual();

		// Data limite baseada no DECRETO N° 12.697, DE 6 DE JANEIRO DE 2009.
		// (30 de abril do ano atual)
		Calendar dataAtual = Calendar.getInstance();
		dataAtual.setTime(new Date());
		Calendar dataLimite = Calendar.getInstance();
		dataLimite.set(anoReferencia, 03, 30);

		// Caso a data atual seja menor ou igual a data limite o ano de
		// referencia deve ser o anterior ao ano vigente
		if (dataAtual.before(dataLimite) || dataAtual.equals(dataLimite)) {
			anoReferencia--;
		}

		/**
		 * Resgatando todos os descontos solicitados para a CAF do
		 * destinatario(Pessoa logada no sistema)
		 */
		Iterator<DescontoSolicitadoTMF> iDescontoSolicitado = DescontoSolicitadoTMF
				.findDescontoSolicitadoTMFByFkCafAndStatusAndAnoReferencia(
						cafDestinatario, DescontoSolicitadoTMF.APROVADO,
						anoReferencia);
		while (iDescontoSolicitado.hasNext()) {
			DescontoSolicitadoTMF descontoSolicitadoTMF = iDescontoSolicitado
					.next();
			DescontoTMF descontoTMF = new DescontoTMF();
			if (descontoSolicitadoTMF != null) {
				/**
				 * Resgatando os descontos de TMF ja concedidos anteriormente
				 * para calcular o quanto do desconto solicitado ja foi
				 * utilizado
				 */
				saldoDescontoTMF = DescontoTMF
						.findTotalDescontoTMFByFkDescontoSolicitadoTMF(
								descontoSolicitadoTMF
										.getPkDescontoSolicitadoTMF(), tmf
										.getPkTMF());
				if (saldoDescontoTMF == null) {
					saldoDescontoTMF = 0.0d;
				}

				/**
				 * Saldo atual do desconto solicitado
				 */
				saldoDescontoSolicitadoTMF =  new BigDecimal(descontoSolicitadoTMF.getValor(),MathContext.DECIMAL32).setScale(2).doubleValue() - saldoDescontoTMF;
				BigDecimal saldoDescontoSolicitadoTMFAux = new BigDecimal(saldoDescontoSolicitadoTMF,MathContext.DECIMAL32).setScale(2);
				saldoDescontoSolicitadoTMF = saldoDescontoSolicitadoTMFAux.doubleValue();
				TipoDescontoTMF tipoDescontoTMF = descontoSolicitadoTMF.getTipoDescontoTMF();
				
				/**
				 * Valor do desconto de acordo com o percentual do Tipo de
				 * desconto em questao
				 */
				valorDescontoTMF += Math.rint((tmf.getValorTotalProdutos()
						* (tipoDescontoTMF.getPercentual()) / 100) * 100.0) / 100.0;
				/**
				 * Verifica se ainda existe saldoSolicitado disponivel para
				 * fornecer o desconto. Se houver, soma ao desconto total o
				 * valorDodesconto calculado para a TMF. Se nao houver, soma ao
				 * desconto total o valor disponivel no saldoSolicitado
				 */
				if (saldoDescontoSolicitadoTMF > valorDescontoTMF) {
					descontoTotalTMF += valorDescontoTMF;
					/**
					 * Guardando o objeto de referencia para cada desconto
					 * concedito para a TMF
					 */
					descontoTMF.setDescontoSolicitadoTMF(DescontoSolicitadoTMF
							.findByPrimaryKey(descontoSolicitadoTMF
									.getPkDescontoSolicitadoTMF()));
					descontoTMF.setTMF(tmf);
					descontoTMF
							.setValor(Math.rint(valorDescontoTMF * 100.0) / 100.0);
					descontosTMF.add(descontoTMF);
				} else {
					descontoTotalTMF += saldoDescontoSolicitadoTMF;
					/**
					 * Guardando o objeto de referencia para cada desconto
					 * concedito para a TMF caso o saldoDescontoSolicitadoTMF >
					 * 0
					 */
					if (saldoDescontoSolicitadoTMF > 0) {
						descontoTMF
								.setDescontoSolicitadoTMF(DescontoSolicitadoTMF
										.findByPrimaryKey(descontoSolicitadoTMF
												.getPkDescontoSolicitadoTMF()));
						descontoTMF.setTMF(tmf);
						descontoTMF
								.setValor(Math
										.rint(saldoDescontoSolicitadoTMF * 100.0) / 100.0);
						descontosTMF.add(descontoTMF);
					}
				}
				saldoDescontoTMF = 0.0;
				valorDescontoTMF = 0.0;
			}
		}
		return descontoTotalTMF;
	}

}
