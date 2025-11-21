package br.com.nexen.florestal.facade;

import java.math.BigDecimal;
import java.math.MathContext;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.StringTokenizer;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.ConfiguracaoTMF;
import br.com.nexen.florestal.model.DescontoSolicitadoTMF;
import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.florestal.util.DataUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.XContext;

/**
 * Editar a TMF ajustada
 * 
 * @author Letícia Calmon
 * 
 */
public class FacadeUpdateAjusteTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public void execute(XFacadeContext facadeContext)
			throws FacadeWarnException, FacadeErrorException,
			FacadeInfoException, FacadeException {

		TMF tmfAjustada = TMF.findByPrimaryKey(facadeContext.getRequest()
				.getXOId());
		TMF tmfOriginal = tmfAjustada.getTmf();

		Caf cafRemetente = tmfAjustada.getRemetente();
		Caf cafDestinatario = tmfAjustada.getDestinatario();

		List<ProdutoTMF> produtos = ProdutoTMF.findProdutosByTMF(tmfOriginal
				.getPkTMF());

		/**
		 * Verifica se a pessoa informou os produtos da nota
		 */
		if (produtos == null || produtos.size() == 0) {
			throw new FacadeInfoException(
					"É necessário informar o(s) produto(s) da nota fiscal.");
		}

		/**
		 * Verifica se o remetente possui um CAF válido
		 */
		if (cafRemetente.getStatus() != Caf.ATIVO) {
			throw new FacadeInfoException(
					"O Remetente da Nota Fiscal não possui um CAF válido.");
		}

		/**
		 * Verifica se o destinatario possui um CAF válido
		 */
		if (cafDestinatario.getStatus() != Caf.ATIVO) {
			throw new FacadeInfoException(
					"O Destinatário da Nota Fiscal não possui um CAF válido.");
		}

		/**
		 * Formatando o número das notas, completando com zeros a esquerda
		 */
		String notaFiscal = facadeContext.getFields().get("numeroNotaFiscal")
				.toString();

		if (notaFiscal.length() < 20) {
			int dif = 20 - notaFiscal.length();
			for (int i = 0; i < dif; i++) {
				notaFiscal = "0" + notaFiscal;
			}
		}

		/**
		 * Validando a nota fiscal, para que não existam notas formadas apenas
		 * por zeros
		 */
		StringTokenizer sTNota = new StringTokenizer(notaFiscal, "0");

		if (!sTNota.hasMoreTokens()) {
			throw new FacadeWarnException(
					" O número da nota fiscal não é válido.");
		}

		/**
		 * Verifica se o número da nota já foi informado para aquele Remetente
		 */
		// Integer fkRemetente = (Integer)
		// facadeContext.getFields().get("fkRemetente");
		Integer fkRemetente = (Integer) cafRemetente.getPkCaf();
		Integer numeroNotaFiscal = Integer.valueOf(facadeContext.getFields()
				.get("numeroNotaFiscal").toString());
		Integer statusImpressao = null;
		if (facadeContext.getFields().get("statusImpressao") != null) {
			statusImpressao = Integer.valueOf(facadeContext.getFields().get(
					"statusImpressao").toString());
		}

		TMF tmf = (TMF) TMF.findByRemetenteNumeroNotaFiscalStatusImpressao(
				fkRemetente, numeroNotaFiscal, statusImpressao);
		if (tmf != null
				&& !tmf.getPkTMF().equals(facadeContext.getRequest().getXOId())
				&& !tmf.getStatusImpressao().equals(
						TMF.StatusImpressao.CANCELADA)) {
			throw new FacadeInfoException(
					"Já existe uma TMF com número da Nota Fiscal <b>"
							+ notaFiscal + "</b> e " + "Remetente <b>"
							+ cafRemetente.getPessoa().getNumeroIdentificacao()
							+ "</b>.");
		}

		/**
		 * Pega os produtos da TMF original e atualiza com os novos valores
		 */
		List<ProdutoTMF> produtosAjustada = new ArrayList<ProdutoTMF>();
		Double valorTotalProdutos = 0.0;
		if (produtos != null && !produtos.isEmpty()) {
			for (ListIterator<ProdutoTMF> iter = produtos.listIterator(); iter.hasNext();) {
				ProdutoTMF produtoTMF = iter.next();
				ProdutoTMF produtoTMFAjustada = new ProdutoTMF();
				// Buscando o objeto ConfiguracaoTmf de acordocom o
				// produto/Unidade e o
				// tipo de origem selecionados na pagina
				ConfiguracaoTMF configuracaoTMF = ConfiguracaoTMF
						.findByProdutoUnidadeTipoOrigem(produtoTMF
								.getProdutoUnidade().getPkProdutoUnidade(),
								produtoTMF.getTipoOrigem().getPkTipoOrigem());
				Double valorConfig = null;
				// Se a busca for retornada, em valorConfig guarda o valor da
				// configuracao da TMF para o calculo
				if (configuracaoTMF != null) {
					valorConfig = configuracaoTMF.getValor().doubleValue();
				}
				// Retornando o valor em UFERMS
				Double valorUferms = NumberUtil
						.convertToDouble(XContext.VariableModule
								.getVariableByName("VALOR.UFERMS"));

				Double valor = 0.0;
				if (facadeContext.getFields().get("diferenca_" + iter.nextIndex()).toString() != "") {
					Double volume = NumberUtil.convertToDouble(facadeContext.getFields().get(
							"diferenca_" + iter.nextIndex()).toString());
					produtoTMFAjustada.setProdutoUnidade(produtoTMF.getProdutoUnidade());
					produtoTMFAjustada.setTipoOrigem(produtoTMF.getTipoOrigem());
					produtoTMFAjustada.setVolume(volume);
					valor = volume * valorUferms * valorConfig;
					valor = Math.rint(valor*100.0)/100.0; //Faz o Arredondamento para 02 Casas Decimais
					produtoTMFAjustada.setValorTMF(valor);
					valorTotalProdutos += valor;
					produtosAjustada.add(produtoTMFAjustada);
				}
			}
		}
		facadeContext.getRequest().getSession(true).setAttribute("produtos",
				produtosAjustada);

		// Date dataNotaFiscal = dateFormat.parse(facadeContext.getFields().get(
		// "dataNotaFiscal").toString());
		if (facadeContext.getFields().containsKey("dataNotaFiscal")
				&& !facadeContext.getFields().get("dataNotaFiscal").equals("")) {
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			try {
				Date dataNotaFiscal = dateFormat.parse(facadeContext.getFields()
					.get("dataNotaFiscal").toString());
				if (dataNotaFiscal.after(new Date())) {
					throw new FacadeWarnException(
						"A Data de Emissão da Nota Fiscal informada não é válida.");
				}
				tmfAjustada.setDataNotaFiscal(DataUtil.getData(facadeContext
					.getFields().get("dataNotaFiscal").toString()));
			} catch (ParseException e) {
				e.printStackTrace();
				throw new FacadeInfoException("Informe a Data de Emissão da Nota Fiscal.");
			}
		}


		/**
		 * Quando for um Editar Ajuste de TMF, não permitir alterar o Numero da
		 * Nota Fiscal!!! Se o Numero da NF estiver errado, o procedimento será:
		 * Cancelar o Ajuste e emitir outro Ajuste Tudo isso é permitido até não
		 * se imprimir o Boleto,pois depois de impresso não pode mais fazer isso
		 */
		/**
		 * if (facadeContext.getFields().containsKey("numeroNotaFiscal") &&
		 * !facadeContext.getFields().get("numeroNotaFiscal").equals("")) {
		 * tmfAjustada.setNumeroNotaFiscal(notaFiscal); }
		 **/
		tmfAjustada.setValorTotalProdutos(Math.rint(valorTotalProdutos*100.0)/100.0);

		
		facadeContext.getRequest().getSession(true).setAttribute("tmf",
				tmfAjustada);
		facadeContext.getRequest().getSession(true).setAttribute("tmfOriginal",
				tmfOriginal);

	}	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		TMF tmf = (TMF) facadeContext.getRequest().getSession(true)
				.getAttribute("tmf");
		List<DescontoTMF> descontosTMF = new ArrayList<DescontoTMF>();
		facadeContext.getRequest().getSession().removeAttribute("tmf");
		Double valorTotalTMF = tmf.getValorTotalProdutos();
		Integer anoAtual = CalendarioUtil.getAnoAtual();

		Double valorDescontoTMF = 0d;
		Double saldoDescontoSolicitadoTMF = 0d;
		Double saldoDescontoTMF = 0d;
		Double descontoTotalTMF = 0d;

		/**
		 * CALCULO DO DESCONTO PARA A TMF
		 */
		/**
		 * Resgatando todos os descontos solicitados para a CAF do
		 * destinatario(Pessoa logada no sistema)
		 */
		Iterator<DescontoSolicitadoTMF> iDescontoSolicitado = DescontoSolicitadoTMF
				.findDescontoSolicitadoTMFByFkCafAndStatusAndAnoReferencia(tmf
						.getDestinatario(), DescontoSolicitadoTMF.APROVADO,
						anoAtual);
		while (iDescontoSolicitado.hasNext()) {
			DescontoSolicitadoTMF descontoSolicitadoTMF = (DescontoSolicitadoTMF) iDescontoSolicitado
					.next();
			DescontoTMF descontoTMF = new DescontoTMF();
			if (descontoSolicitadoTMF != null
					&& descontoSolicitadoTMF.getAnoReferencia().intValue() != 2008) {
				/**
				 * Resgatando os descontos de TMF ja concedidos anteriormente
				 * para calcular o quanto do desconto solicitado ja foi
				 * utilizado
				 */
				Iterator<DescontoTMF> iDescontoTMF = DescontoTMF
						.findDescontoTMFByFkDescontoSolicitadoTMF(descontoSolicitadoTMF
								.getPkDescontoSolicitadoTMF());
				/**
				 * Somando todos o total dos descontos ja concedidos nas tmf's
				 * para este CAF
				 */
				BigDecimal saldoAux = new BigDecimal(saldoDescontoTMF
						.doubleValue(), MathContext.DECIMAL32).setScale(2,
						BigDecimal.ROUND_DOWN);
				while (iDescontoTMF.hasNext()) {
					DescontoTMF descontoTMFAux = (DescontoTMF) iDescontoTMF
							.next();
					BigDecimal descontoTMFAuxValor;
					if (!tmf.getPkTMF().equals(
							descontoTMFAux.getTMF().getPkTMF())) { // Somara
																	// todos os
																	// descontos
																	// com
						descontoTMFAuxValor = new BigDecimal(descontoTMFAux
								.getValor(), MathContext.DECIMAL32).setScale(2,
								BigDecimal.ROUND_DOWN); // Excessão do que está
														// Editando
						saldoAux = saldoAux.add(descontoTMFAuxValor,
								MathContext.DECIMAL32).setScale(2,
								BigDecimal.ROUND_DOWN);
					}
				}
				saldoDescontoTMF = saldoAux.doubleValue();
				/**
				 * Saldo atual do desconto solicitado
				 */
				saldoDescontoSolicitadoTMF = descontoSolicitadoTMF.getValor()
						- saldoDescontoTMF;
				BigDecimal saldoDescontoSolicitadoTMFAux = new BigDecimal(
						saldoDescontoSolicitadoTMF, MathContext.DECIMAL32)
						.setScale(2);
				saldoDescontoSolicitadoTMF = saldoDescontoSolicitadoTMFAux
						.doubleValue();
				TipoDescontoTMF tipoDescontoTMF = descontoSolicitadoTMF
						.getTipoDescontoTMF();
				/**
				 * Valor do desconto de acordo com o percentual do Tipo de
				 * desconto em questao
				 */
				valorDescontoTMF += Math.rint((valorTotalTMF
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
			} else if (descontoSolicitadoTMF != null) {
				descontoTotalTMF = Math.rint((valorTotalTMF
						* (descontoSolicitadoTMF.getTipoDescontoTMF()
								.getPercentual()) / 100) * 100.0) / 100.0;
				descontoTMF.setDescontoSolicitadoTMF(DescontoSolicitadoTMF
						.findByPrimaryKey(descontoSolicitadoTMF
								.getPkDescontoSolicitadoTMF()));
				descontoTMF.setValor(descontoTotalTMF);
				descontosTMF.add(descontoTMF);
			}
		}
		/**
		 * Colocando na session
		 */
		facadeContext.getRequest().getSession(true).setAttribute(
				"descontosTMF", descontosTMF);

		/**
		 * Colocando na session
		 */
		tmf.setValorTotalProdutos(Math.rint(valorTotalTMF * 100.0) / 100.0);
		tmf.setValorTotalDesconto(Math.rint(descontoTotalTMF * 100.0) / 100.0);
		tmf.setValorDevido(Math
				.rint((valorTotalTMF - descontoTotalTMF) * 100.0) / 100.0);
		facadeContext.getRequest().getSession(true).setAttribute("tmf", tmf);
		// facadeContext.getRequest().setXDestiny("externo/TMF/ConfirmaAjuste.jsp");
		facadeContext.getRequest().setXDestiny(
				"externo/TMF/ConfirmaUpdateAjuste.jsp");

	}

}
