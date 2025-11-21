package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.DocumentoProducao;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DocumentoProducaoAprovar extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext

	) throws FacadeInfoException, FacadeException, FacadeWarnException {

		DocumentoProducao documentoProducao = DocumentoProducao
				.findByPrimaryKey(facadeContext.getRequest().getXOId());
		
		if (documentoProducao.getUsuario().getPkUser().equals(
				facadeContext.getRequest().getLoginUser().getPkUser())) {
			throw new FacadeWarnException(
					"O criador do documento de produção não poderá aprová-lo.");
		}
	}
}