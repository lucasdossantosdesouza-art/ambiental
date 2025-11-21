package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.TipoOrigem;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeInsertTipoOrigem extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		/**
		 * Verifica se existe um Tipo de Origem com mesmo nome
		 */
		String qry = "select obj from TipoOrigem obj where obj.nome = "+ facadeContext.getFields().get("nome");
		TipoOrigem tipoOrigem = (TipoOrigem) QueryUtil.getSingleResultFromNamedQuery(qry);
		if (tipoOrigem != null) {
			throw new FacadeInfoException(
					"Já existe um Tipo de Origem com esse nome.");
		}
	}

}
