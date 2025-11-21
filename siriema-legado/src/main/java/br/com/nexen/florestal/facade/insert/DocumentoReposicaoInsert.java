package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.DocumentoReposicao;
import br.com.nexen.florestal.model.DocumentoReposicaoProduto;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.Produto;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.Validator;

public class DocumentoReposicaoInsert extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {

		/**
		 * Valida unicidade do número do documento
		 */
		Validator.assertRequired(facadeContext.getFields().get("numero"),
				"Favor informar o campo [Número].");
		String numero = facadeContext.getFields().get("numero").toString();

		DocumentoReposicao documento = DocumentoReposicao.findByNumero(numero);

		if (documento != null) {
			throw new FacadeWarnException("O documento de reposição [" + numero
					+ "] já está cadastrado.");
		}

		/**
		 * Valida a existência da pessoa
		 */
		Validator.assertRequired(facadeContext.getRequest().getParameter(
				"tipoIdentificacao"),
				"Favor informar o campo [Tipo de Identificação].");
		Integer tipoIdentificacao = new Integer(facadeContext.getRequest()
				.getParameter("tipoIdentificacao"));

		Validator.assertRequired(facadeContext.getRequest().getParameter(
				"numeroIdentificacao"),
				"Favor informar o campo [Número de Identificação].");
		String numeroIdentificacao = facadeContext.getRequest().getParameter(
				"numeroIdentificacao");

		Pessoa pessoa = Pessoa.findByIdentificacao(numeroIdentificacao,
				tipoIdentificacao.intValue());

		if (pessoa == null) {
			throw new FacadeWarnException("O número de identificação  ["
					+ numeroIdentificacao + "] não está cadastrado.");
		} else {
			facadeContext.getFields().put("pessoa.pkPessoa",
					pessoa.getPkPessoa());
		}

		/**
		 * Valida atributos obrigatórios
		 */
		Validator.assertRequired(facadeContext.getFields().get("dataEmissao"),
				"Favor informar o campo [Data Emissão].");
		Validator.assertRequired(facadeContext.getFields().get("volume"),
				"Favor informar o campo [Volume].");
		Validator.assertRequired(facadeContext.getFields().get("orgao.pkOrgao"),
				"Favor informar o campo [Órgão].");
		Validator.assertRequired(facadeContext.getFields().get("essencia.pkEssencia"),
				"Favor informar o campo [Essência].");
		Validator.assertRequired(facadeContext.getFields().get("imovel.pkImovel"),
				"Favor informar o campo [Imóvel].");

		/**
		 * Define o autor do documento
		 */
		facadeContext.getFields().put("autor.pkUser",
				facadeContext.getRequest().getLoginUser().getPkUser());

	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {
		/**
		 * Persiste os produtos associados ao documento de reposição
		 */
		DocumentoReposicao documento = (DocumentoReposicao) facadeContext
		.getAttribute(FacadeInsert.PERSISTED_MODEL);

		String[] produtos = facadeContext.getRequest().getParameterValues("documentoProduto");
		
		if (produtos != null) {
			for (int i = 0; i < produtos.length; i++) {
				Produto produto = Produto.findByPrimaryKey(new Integer(produtos[i]));

				DocumentoReposicaoProduto documentoProduto = new DocumentoReposicaoProduto();
				documentoProduto.setDocumentoReposicao(documento);
				documentoProduto.setProduto(produto);

				facadeContext.getEntityManager().persist(documentoProduto);
				facadeContext.getEntityManager().flush();

			}
		}
		
		facadeContext.getRequest().setXDestiny("ce/DocumentoReposicao/Confirmacao.jsp?status="+DocumentoReposicao.Status.Pendente);
		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
	}
}
