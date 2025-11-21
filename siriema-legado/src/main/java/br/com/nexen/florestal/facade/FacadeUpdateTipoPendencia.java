package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.TipoPendencia;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeUpdateTipoPendencia extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException, FacadeWarnException, FacadeErrorException, FacadeInfoException {

		if (facadeContext.getFields().get("nome") == null || facadeContext.getFields().get("nome").toString().equals("")) {
			throw new FacadeWarnException("Nome tipo de pendência obrigatório!");
		}
		
		String nome = facadeContext.getFields().get("nome").toString();
		Integer pkTipoPendencia = facadeContext.getRequest().getXOId();
		
		TipoPendencia tipoPendencia = TipoPendencia.findByNomeUpdate(nome, pkTipoPendencia);
		
		if (tipoPendencia != null) {
			throw new FacadeErrorException("Já existe um tipo de pendência com esse nome. Favor informar um novo nome.");
		}
	}
}
