package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.TipoOrigem;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeUpdateTipoOrigem extends FacadeUpdate {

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
		Iterator<TipoOrigem> tipoOrigem = TipoOrigem.findTipoOrigemByNomeAndPrimaryKey(
				 facadeContext.getFields().get("nome").toString(), facadeContext.getRequest().getXOId()); 
		
		if (tipoOrigem != null && tipoOrigem.hasNext()) {
			throw new FacadeInfoException(
					"Já existe um Tipo de Origem com esse nome.");
		}
	}

}
