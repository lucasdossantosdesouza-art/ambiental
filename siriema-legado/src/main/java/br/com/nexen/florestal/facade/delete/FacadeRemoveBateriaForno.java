package br.com.nexen.florestal.facade.delete;

import java.util.Map;

import br.com.nexen.florestal.model.detalhe.BateriaForno;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeRemoveBateriaForno  extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		String nome = facadeContext.getFields().get(
				"nome").toString();

		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		
		Map<String, BateriaForno> map = (Map<String, BateriaForno>) session.get("baterias");
		
		if(map!=null){
			map.remove(nome);
		}
	}

}
