package br.com.nexen.florestal.facade;

import java.util.List;
import java.util.StringTokenizer;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class FacadeValidaTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		/**
		 * Valida campo obrigatórios
		 */

		Validator.assertRequired(facadeContext.getFields().get("tipo"),
				"Favor informar o tipo da pessoa, [física] ou [jurídica]");
		Validator.assertRequired(
				facadeContext.getFields().get("identificacao"),
				"Favor informar a identificação da pessoa.");
		Validator.assertRequired(facadeContext.getFields().get("fkRemetente"),
				"Favor informar o remetente da nota.");
		Validator.assertRequired(facadeContext.getFields()
				.get("dataNotaFiscal"),
				"Favor informar a data de emissao da nota fiscal.");
		Validator.assertRequired(facadeContext.getFields().get("fkRemetente"),
				"Favor Informar o remetente da nota fiscal.");

		List<ProdutoTMF> produtos = (List<ProdutoTMF>) facadeContext
				.getRequest().getSession(true).getAttribute("produtos");

		/**
		 * Verifica se a pessoa informou os produtos da nota
		 */
		if (produtos == null || produtos.size() == 0) {
			throw new FacadeInfoException(
					"É necessário informar o(s) produto(s) da nota fiscal.");
		}

		/**
		 * Verifica se o destinatario é valido
		 */
		String tipoIdentificacao = facadeContext.getFields().get("tipo")
				.toString();
		int tipoIdent = 2; // CNPJ = 2
		if (tipoIdentificacao.equals("cpf")) {
			tipoIdent = 0;
		}
		Pessoa destinatario = Pessoa.findByIdentificacao(facadeContext
				.getFields().get("identificacao").toString(), tipoIdent);
		Caf cafDestinatario = destinatario.getCaf();
		Validator
				.assertNotNull(
						destinatario,
						"Não foi encontrada nenhuma Pessoa em nossa base de dados para a identificação informada.");
		Validator.assertNotNull(cafDestinatario,
				"O Destinatário da Nota Fiscal não possui um CAF.");
		Validator.assertEquals(
				"O Destinatário da Nota Fiscal não possui um CAF válido.",
				cafDestinatario.getStatus(), Caf.ATIVO);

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
		facadeContext.getFields().remove("numeroNotaFiscal");
		facadeContext.getFields().put("numeroNotaFiscal", notaFiscal);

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
		Caf cafRemetente = Caf.findByPrimaryKey(new Integer(facadeContext
				.getFields().get("fkRemetente").toString()));
//
//		TMF tmf = TMF.findByRemetenteNumeroNotaFiscalStatusImpressao(
//				cafRemetente.getPkCaf(), notaFiscal,
//				TMF.StatusImpressao.CANCELADA);
//		if (tmf!=null && !tmf.getPkTMF().equals(facadeContext.getRequest().getXOId())) {
//			Validator.assertNull(tmf,
//					"Já existe uma TMF com número da Nota Fiscal <b>"
//							+ notaFiscal + "</b> e " + "Remetente <b>"
//							+ cafRemetente.getPessoa().getNumeroIdentificacao()
//							+ "</b>.");
//		}
		facadeContext.setAttribute("cafRemetente", cafRemetente);
		facadeContext.setAttribute("produtos", produtos);
		facadeContext.setAttribute("destinatario", destinatario);
		facadeContext.setAttribute("cafDestinatario", cafDestinatario);
	}
}
