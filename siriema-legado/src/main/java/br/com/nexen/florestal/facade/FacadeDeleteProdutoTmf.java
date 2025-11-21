package br.com.nexen.florestal.facade;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import javax.persistence.Query;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.DescontoSolicitadoTMF;
import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteProdutoTmf extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		Integer indice = null;
		String aux = "";
		if (facadeContext.getRequest().getParameter("indice") != null) {
			aux = facadeContext.getRequest().getParameter("indice").substring(3,
					facadeContext.getRequest().getParameter("indice").length());
			indice = new Integer(aux.toString());
		}
		if (indice != null) {
			if (facadeContext.getRequest().getSession(true).getAttribute("produtos") != null) {
				List<ProdutoTMF> produtos = (List<ProdutoTMF>) facadeContext.getRequest().getSession(true).getAttribute(
						"produtos");
				produtos.remove(indice - 1);
				facadeContext.getRequest().getSession(true).setAttribute("produtos", produtos);
			}
		}

	}

	@SuppressWarnings("unchecked")
	public void afterExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		List<ProdutoTMF> produtos = (List<ProdutoTMF>) facadeContext.getRequest().getSession(true)
				.getAttribute("produtos");
		Double valorTotalTMF = 0.0;
		Integer pkTMF = (Integer) facadeContext.getRequest().getSession(true).getAttribute("pkTMF");

		if (produtos != null && !produtos.isEmpty()) {
			for (ListIterator<ProdutoTMF> iter = produtos.listIterator(); iter.hasNext();) {
				ProdutoTMF produtoTMF = iter.next();
				valorTotalTMF += produtoTMF
						.getValorTMF();
			}
		}
		Pessoa destinatario = (Pessoa) facadeContext.getRequest().getSession(true).getAttribute(
				"destinatario");
		List<DescontoTMF> descontosTMF = new ArrayList<DescontoTMF>();
		Integer fkCaf = null;
		if (facadeContext.getFields().get("fkDestinatario") != null
				&& !facadeContext.getFields().get("fkDestinatario").equals("")) {
			fkCaf = new Integer(facadeContext.getFields().get("fkDestinatario").toString());
		}

		if (destinatario != null) {
			Caf cafDestinatario = destinatario.getCaf();
			if (cafDestinatario != null) {
				fkCaf = cafDestinatario.getPkCaf();
			} else {
				throw new FacadeInfoException(
						"O Destinatário da Nota Fiscal não possui um CAF.");
			}
		}

		Double valorDescontoTMF = 0d;
		Double saldoDescontoSolicitadoTMF = 0d;
		Double saldoDescontoTMF = 0d;
		Double descontoTotalTMF = 0d;
		Integer anoReferencia = CalendarioUtil.getAnoAtual();
		
		// Data limite baseada no DECRETO N° 12.697, DE 6 DE JANEIRO DE 2009. (30 de abril do ano atual)
		Calendar dataAtual = Calendar.getInstance();
		dataAtual.setTime(new Date());
		Calendar dataLimite = Calendar.getInstance();
		dataLimite.set(anoReferencia, 03, 30);

		// Caso a data atual seja menor ou igual a data limite o ano de referencia deve ser o anterior ao ano vigente
		if(dataAtual.before(dataLimite) || dataAtual.equals(dataLimite)){
			anoReferencia--;
		}

		/**
		 * CALCULO DO DESCONTO PARA A TMF
		 */
		/**
		 * Resgatando todos os descontos solicitados para a CAF do
		 * destinatario(Pessoa logada no sistema)
		 */
		
		StringBuilder qry = new StringBuilder();
		qry.append("Select d from DescontoSolicitadoTMF d ");
		qry.append("where d.caf.pkCaf = :pkCaf ");
		qry.append("and d.status = :status ");
		qry.append("and d.anoReferencia = :anoReferencia");
		
		Query query = facadeContext.getEntityManager().createQuery(qry.toString());
		query.setParameter("pkCaf", fkCaf);
		query.setParameter("status", DescontoSolicitadoTMF.APROVADO);
		query.setParameter("anoReferencia", anoReferencia);
		Iterator<?> iDescontoSolicitado = query.getResultList().iterator();
		
		while (iDescontoSolicitado.hasNext()) {
			DescontoSolicitadoTMF descontoSolicitadoTMF = (DescontoSolicitadoTMF) iDescontoSolicitado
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
										.getPkDescontoSolicitadoTMF(), pkTMF);
				if (saldoDescontoTMF == null) {
					saldoDescontoTMF = 0.0d;
				}
				/**
				 * Saldo atual do desconto solicitado
				 */
				saldoDescontoSolicitadoTMF = descontoSolicitadoTMF.getValor() - saldoDescontoTMF;
				BigDecimal saldoDescontoSolicitadoTMFAux = new BigDecimal(saldoDescontoSolicitadoTMF,MathContext.DECIMAL32).setScale(2, BigDecimal.ROUND_DOWN);
				saldoDescontoSolicitadoTMF = saldoDescontoSolicitadoTMFAux.doubleValue();
				TipoDescontoTMF tipoDescontoTMF = descontoSolicitadoTMF.getTipoDescontoTMF();
				/**
				 * Valor do desconto de acordo com o percentual do Tipo de
				 * desconto em questao
				 */
				valorDescontoTMF += Math.rint((valorTotalTMF * tipoDescontoTMF.getPercentual() / 100)*100.0)/100.0;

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
					descontoTMF.setDescontoSolicitadoTMF(descontoSolicitadoTMF);
					descontoTMF.setValor(Math.rint(valorDescontoTMF*100.0)/100.0);
					descontosTMF.add(descontoTMF);
				} else {
					descontoTotalTMF += saldoDescontoSolicitadoTMF;
					/**
					 * Guardando o objeto de referencia para cada desconto
					 * concedito para a TMF caso o saldoDescontoSolicitadoTMF >
					 * 0
					 */
					if (saldoDescontoSolicitadoTMF > 0) {
						descontoTMF.setDescontoSolicitadoTMF(descontoSolicitadoTMF);
						descontoTMF.setValor(Math.rint(saldoDescontoSolicitadoTMF*100.0)/100.0);
						descontosTMF.add(descontoTMF);
					}
				}
				saldoDescontoTMF = 0.0;
				valorDescontoTMF = 0.0;
			}
		}
		/**
		 * Colocando na session
		 */
		if (descontoTotalTMF == 0.0) {
			facadeContext.getRequest().getSession(true).setAttribute("descontosTMF", null);
		} else {
			facadeContext.getRequest().getSession(true).setAttribute("descontosTMF", descontosTMF);
		}
	}
}
