package br.com.nexen.florestal.facade;

import java.math.BigDecimal;
import java.math.MathContext;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.ConfiguracaoTMF;
import br.com.nexen.florestal.model.DescontoSolicitadoTMF;
import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.XContext;

/**
 * TMF ajustada pelo Destinatário
 * 
 * @author Letícia Calmon
 * 
 */
public class FacadeAjustarTMFDestinatario extends EmptyFacade {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(FacadeAjustarTMFDestinatario.class);
	
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeWarnException, FacadeErrorException,
			FacadeInfoException, FacadeException {

		TMF tmfOriginal = TMF.findByPrimaryKey(new Integer(facadeContext
				.getFields().get("fkTMF").toString()));

		Caf cafRemetente = tmfOriginal.getRemetente();
		Caf cafDestinatario = tmfOriginal.getDestinatario();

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
		Iterator<TMF> tmf = TMF
				.findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressao(
						cafRemetente.getPkCaf(), notaFiscal,
						TMF.StatusImpressao.CANCELADA);

		if (tmf != null && tmf.hasNext()) {
			throw new FacadeInfoException(
					"Já existe uma TMF com número da Nota Fiscal <b>"
							+ notaFiscal + "</b> e " + "Remetente <b>"
							+ cafRemetente.getPessoa().getNumeroIdentificacao()
							+ "</b>.");
		}

	}

	public void execute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		TMF tmf = new TMF();
		TMF tmfOriginal = TMF.findByPrimaryKey(new Integer(facadeContext
				.getFields().get("fkTMF").toString()));

		if (facadeContext.getFields().containsKey("numeroNotaFiscal")
				&& !facadeContext.getFields().get("numeroNotaFiscal")
						.equals("")) {
			/**
			 * Formatando o número das notas, completando com zeros a esquerda
			 */
			String notaFiscal = facadeContext.getFields().get(
					"numeroNotaFiscal").toString();

			if (notaFiscal.length() < 20) {
				int dif = 20 - notaFiscal.length();
				for (int i = 0; i < dif; i++) {
					notaFiscal = "0" + notaFiscal;
				}
			}
			tmf.setNumeroNotaFiscal(notaFiscal);
		}

		/**
		 * Pega os produtos da TMF original e atualiza com os novos valores
		 */
		List<ProdutoTMF> produtos = ProdutoTMF.findProdutosByTMF(tmfOriginal
				.getPkTMF());
		List<ProdutoTMF> produtosAjustada = new ArrayList<ProdutoTMF>();
		Double valorTotalProdutos = 0.0;
		if (produtos != null && !produtos.isEmpty()) {
			for (ListIterator<ProdutoTMF> iter = produtos.listIterator(); iter
					.hasNext();) {
				ProdutoTMF produtoTMF = iter.next();
				ProdutoTMF produtoTMFAjustada = new ProdutoTMF();
				// Buscando o objeto ConfiguracaoTmf de acordocom o
				// produto/Unidade e o
				// tipo de origem selecionados na pagina
				ConfiguracaoTMF configuracaoTMF = ConfiguracaoTMF
						.findByProdutoUnidadeTipoOrigem(produtoTMF
								.getProdutoUnidade().getPkProdutoUnidade(),
								produtoTMF.getTipoOrigem().getPkTipoOrigem());
				
				logger.debug("Produto Unidade: "+produtoTMF
								.getProdutoUnidade().getPkProdutoUnidade());
				logger.debug("Tipo origem: "+produtoTMF.getTipoOrigem().getPkTipoOrigem());
				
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
				if (facadeContext.getFields().get(
						"diferenca_" + iter.nextIndex()).toString() != "") {
					Double volume = NumberUtil.convertToDouble(facadeContext
							.getFields().get("diferenca_" + iter.nextIndex())
							.toString());
					produtoTMFAjustada.setProdutoUnidade(produtoTMF
							.getProdutoUnidade());
					produtoTMFAjustada
							.setTipoOrigem(produtoTMF.getTipoOrigem());
					produtoTMFAjustada.setVolume(volume);
					valor = volume * valorUferms * valorConfig;
					valor = Math.rint(valor * 100.0) / 100.0; // Faz o
																// Arredondamento
																// para 02 Casas
																// Decimais
					produtoTMFAjustada.setValorTMF(valor);
					valorTotalProdutos += valor;
					produtosAjustada.add(produtoTMFAjustada);
				}
			}
		}
		facadeContext.getRequest().getSession(true).setAttribute("produtos",
				produtosAjustada);

		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		if (facadeContext.getFields().containsKey("dataNotaFiscal")
				&& !facadeContext.getFields().get("dataNotaFiscal").equals("")) {
			try {
				Date date = dateFormat.parse(facadeContext.getFields().get(
						"dataNotaFiscal").toString());
				if (date.after(new Date())) {
					throw new FacadeWarnException(
							"A Data de Emissão da Nota Fiscal informada não é válida.");
				}
				tmf.setDataNotaFiscal(date);
			} catch (ParseException e) {
				throw new FacadeErrorException(
						"Erro ao converter a data da nota fiscal!"
								+ "Contate o administrador do sistema.");
			}
		}

		tmf.setDestinatario(tmfOriginal.getDestinatario());
		tmf.setRemetente(tmfOriginal.getRemetente());
		tmf.setEmissor(tmf.getDestinatario());
		tmf.setDataEmissao(new Date());
		tmf
				.setValorTotalProdutos(Math.rint(valorTotalProdutos * 100.0) / 100.0);
		tmf.setStatusImpressao(TMF.StatusImpressao.PENDENTE);
		tmf.setStatusPagamento(TMF.StatusPagamento.NAO_PAGO);
		tmf.setStatusBloqueio(TMF.StatusBloqueio.Desbloqueada);
		tmf.setTmf(tmfOriginal);
		tmf.setTipoTMF(TMF.AJUSTADA);
		facadeContext.getRequest().getSession(true).setAttribute("tmf", tmf);
		// XContext.logger.debug("TMF:
		// "+facadeContext.getRequest().getSession(true).getAttribute("tmf"));

		tmfOriginal.setTmf(tmf);
		tmfOriginal.setTipoTMF(TMF.ORIGINAL);
		facadeContext.getRequest().getSession(true).setAttribute("tmfOriginal",
				tmfOriginal);
	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		TMF tmf = (TMF) facadeContext.getRequest().getSession(true)
				.getAttribute("tmf");
		List<DescontoTMF> descontosTMF = new ArrayList<DescontoTMF>();
		facadeContext.getRequest().getSession().removeAttribute("tmf");
		Double valorTotalTMF = tmf.getValorTotalProdutos();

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
		 * CALCULO DO DESCONTO PARA A TMF
		 */
		/**
		 * Resgatando todos os descontos solicitados para a CAF do
		 * destinatario(Pessoa logada no sistema)
		 */
		Iterator<DescontoSolicitadoTMF> iDescontoSolicitado = DescontoSolicitadoTMF
				.findDescontoSolicitadoTMFByFkCafAndStatusAndAnoReferencia(tmf
						.getDestinatario(), DescontoSolicitadoTMF.APROVADO,
						anoReferencia);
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
										.getPkDescontoSolicitadoTMF(), null);
				if (saldoDescontoTMF == null) {
					saldoDescontoTMF = 0.0d;
				}
				/**
				 * Saldo atual do desconto solicitado
				 */
				saldoDescontoSolicitadoTMF = new BigDecimal(
						descontoSolicitadoTMF.getValor(), MathContext.DECIMAL32)
						.setScale(2, BigDecimal.ROUND_DOWN).doubleValue()
						- saldoDescontoTMF;
				BigDecimal saldoDescontoSolicitadoTMFAux = new BigDecimal(
						saldoDescontoSolicitadoTMF, MathContext.DECIMAL32)
						.setScale(2, BigDecimal.ROUND_DOWN);
				saldoDescontoSolicitadoTMF = saldoDescontoSolicitadoTMFAux
						.doubleValue();
				TipoDescontoTMF tipoDescontoTMF = descontoSolicitadoTMF
						.getTipoDescontoTMF();
				/**
				 * Valor do desconto de acordo com o percentual do Tipo de
				 * desconto em questao
				 */
				valorDescontoTMF += Math.rint((valorTotalTMF
						* tipoDescontoTMF.getPercentual() / 100) * 100.0) / 100.0;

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
					 * concedido para a TMF
					 */
					descontoTMF.setDescontoSolicitadoTMF(DescontoSolicitadoTMF
							.findByPrimaryKey(descontoSolicitadoTMF
									.getPkDescontoSolicitadoTMF()));
					descontoTMF
							.setValor(Math.rint(valorDescontoTMF * 100.0) / 100.0);
					descontosTMF.add(descontoTMF);
				} else {
					descontoTotalTMF += saldoDescontoSolicitadoTMF;
					/**
					 * Guardando o objeto de referencia para cada desconto
					 * concedido para a TMF caso o saldoDescontoSolicitadoTMF >
					 * 0
					 */
					if (saldoDescontoSolicitadoTMF > 0) {
						descontoTMF
								.setDescontoSolicitadoTMF(DescontoSolicitadoTMF
										.findByPrimaryKey(descontoSolicitadoTMF
												.getPkDescontoSolicitadoTMF()));
						descontoTMF
								.setValor(Math
										.rint(saldoDescontoSolicitadoTMF * 100.0) / 100.0);
						descontosTMF.add(descontoTMF);
					}
				}
				saldoDescontoTMF = 0.0;
				valorDescontoTMF = 0.0;
				if (descontoTotalTMF < 0) {
					descontoTotalTMF = 0.0d;
				}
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
		facadeContext.getRequest()
				.setXDestiny("externo/TMF/ConfirmaAjuste.jsp");
	}

}
