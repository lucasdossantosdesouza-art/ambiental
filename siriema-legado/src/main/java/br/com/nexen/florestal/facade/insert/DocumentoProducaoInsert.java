package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.facade.PreEditDocumentoProducao;
import br.com.nexen.florestal.model.DocumentoProducao;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DocumentoProducaoInsert extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {

		if (facadeContext.getFields().get("pessoa.pkPessoa") == null
				|| facadeContext.getFields().get("pessoa.pkPessoa").toString()
						.equals("")) {
			throw new FacadeInfoException(
					"Favor informar a Pessoa do documento de produção");
		}

		if (facadeContext.getFields().get("numero") == null
				|| facadeContext.getFields().get("numero").toString()
						.equals("")) {
			throw new FacadeInfoException(
					"Favor informar a Pessoa do documento de produção");
		}

		Pessoa entidade = Pessoa.findPessoaByPrimaryKey(Integer
				.valueOf(facadeContext.getFields().get("pessoa.pkPessoa")
						.toString()));
		DocumentoProducao documento = DocumentoProducao.findByNumeroEntidade(
				facadeContext.getFields().get("numero").toString(), entidade);

		if (documento != null) {
			throw new FacadeWarnException("O Documento de Produção ["
					+ facadeContext.getFields().get("numero")
					+ "] já está cadastrado no sistema.");
		}
		/**
		 * atribui o criador do documento
		 */
		facadeContext.getFields().put("usuario.pkUser",
				facadeContext.getRequest().getLoginUser().getPkUser());

	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {
		DocumentoProducao documentoProducao = (DocumentoProducao) facadeContext
				.getAttribute(FacadeInsert.PERSISTED_MODEL);

		/**
		 * Seta a pk do documento de producao no request para que seja preparada
		 * a tela de Edit
		 */
		facadeContext.setAttribute("documentoproducao"
				,documentoProducao);
		
		/**
		 * Executa o facade de preparo da tela de Edit.
		 */
		PreEditDocumentoProducao preEditDocumentoProducao = new PreEditDocumentoProducao();
		preEditDocumentoProducao.execute(facadeContext);
	}

}
