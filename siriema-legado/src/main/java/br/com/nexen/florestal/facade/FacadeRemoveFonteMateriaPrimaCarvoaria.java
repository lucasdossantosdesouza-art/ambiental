package br.com.nexen.florestal.facade;

import java.util.Collection;

import br.com.nexen.florestal.model.detalhe.CarvoariaFonteMateriaPrimaCarvoaria;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeRemoveFonteMateriaPrimaCarvoaria extends EmptyFacade {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer fk = Integer.valueOf(facadeContext.getFields().get(
				"pkFonteMateriaPrima").toString());
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<CarvoariaFonteMateriaPrimaCarvoaria> col = (Collection<CarvoariaFonteMateriaPrimaCarvoaria>) session
				.get("fontesMateriaPrima");

		if (col != null) {
			for (CarvoariaFonteMateriaPrimaCarvoaria item : col) {
				if (item.getFonteMateriaPrimaCarvoaria()
						.getPkFonteMateriaPrimaCarvoaria().equals(fk)) {
					col.remove(item);
					break;
				}
			}
		}
	}

}
