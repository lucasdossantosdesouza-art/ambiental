package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.DocumentoReposicao;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.User;

public class DocumentoReposicaoAprovar extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {

		/**
		 * Valida o usuário que realiza a operação
		 */
		DocumentoReposicao documento = DocumentoReposicao
				.findByPrimaryKey(facadeContext.getRequest().getXOId());

		User autor = documento.getAutor();

		if (autor.getPkUser().equals(
				facadeContext.getRequest().getLoginUser().getPkUser())) {
			throw new FacadeWarnException("O usuário que inseriu o documento ["
					+ documento.getNumero()
					+ "] não pode ser o mesmo a aprová-lo.");
		}

		facadeContext.getFields().put("status",
				DocumentoReposicao.Status.Aprovado.ordinal());

		facadeContext.getRequest().setXDestiny("core/CloseWindow.jsp");
	}
}