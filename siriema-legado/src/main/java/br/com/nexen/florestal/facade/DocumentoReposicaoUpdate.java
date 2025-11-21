package br.com.nexen.florestal.facade;

import javax.persistence.Query;

import br.com.nexen.florestal.model.DocumentoReposicao;
import br.com.nexen.florestal.model.DocumentoReposicaoProduto;
import br.com.nexen.florestal.model.Produto;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class DocumentoReposicaoUpdate extends FacadeUpdate {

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

		if (!documento.getPkDocumentoReposicao().equals(facadeContext.getRequest().getXOId())) {
			throw new FacadeWarnException("O documento de reposição [" + numero
					+ "] já está cadastrado.");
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

	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {
		/**
		 * Persiste os produtos associados ao documento de reposição
		 */
		DocumentoReposicao documento = (DocumentoReposicao) facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);

		String[] produtos = facadeContext.getRequest().getParameterValues("documentoProduto");
		
		if (produtos != null) {
			String sql = "Delete From DocumentoReposicaoProduto Where documentoReposicao.pkDocumentoReposicao = :pkDocumentoReposicao";
			Query qry = facadeContext.getEntityManager().createQuery(sql);
			qry.setParameter("pkDocumentoReposicao", documento.getPkDocumentoReposicao());
			qry.executeUpdate();
			
			for (int i = 0; i < produtos.length; i++) {
				Produto produto = Produto.findByPrimaryKey(new Integer(produtos[i]));

				DocumentoReposicaoProduto documentoProduto = new DocumentoReposicaoProduto();
				documentoProduto.setDocumentoReposicao(documento);
				documentoProduto.setProduto(produto);

				facadeContext.getEntityManager().persist(documentoProduto);
				facadeContext.getEntityManager().flush();

			}
		}
	}
}
