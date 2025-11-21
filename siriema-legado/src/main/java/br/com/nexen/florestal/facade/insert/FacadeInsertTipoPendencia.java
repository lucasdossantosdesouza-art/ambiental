package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.TipoPendencia;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertTipoPendencia extends FacadeInsert {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		if (facadeContext.getFields().get("nome") == null || facadeContext.getFields().get("nome").toString().equals("")) {
			throw new FacadeWarnException("Nome tipo de pendência obrigatório!");
		}
		
		String nome = facadeContext.getFields().get("nome").toString();
		
		TipoPendencia tipoPendencia = TipoPendencia.findByNome(nome);
		
		if (tipoPendencia != null) {
			throw new FacadeErrorException("Já existe um tipo de pendência com esse nome. Favor informar um novo nome.");
		}
	}
	
}
