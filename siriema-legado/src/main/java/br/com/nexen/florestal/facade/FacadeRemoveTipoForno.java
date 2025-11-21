package br.com.nexen.florestal.facade;

import java.util.Collection;

import br.com.nexen.florestal.model.detalhe.CarvoariaTipoForno;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeRemoveTipoForno extends EmptyFacade {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer fk = Integer.valueOf(facadeContext.getFields().get(
				"pkTipoForno").toString());

		Collection<CarvoariaTipoForno> col = (Collection<CarvoariaTipoForno>) facadeContext
				.getRequest().getSession().getAttribute("tipoFornos");

		
		if (col != null) {
			for (CarvoariaTipoForno item : col) {
				if(item.getTipoForno().getPkTipoForno().equals(fk)){
					col.remove(item);
					break;
				}
			}
		}
	}

}
