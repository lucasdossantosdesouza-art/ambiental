package br.com.nexen.florestal.facade.insert;

import java.util.ArrayList;
import java.util.Collection;

import br.com.nexen.florestal.model.detalhe.CarvoariaFonteMateriaPrimaCarvoaria;
import br.com.nexen.florestal.model.detalhe.FonteMateriaPrimaCarvoaria;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.Validator;

public class FacadeAdicionaFonteMateriaPrimaCarvoaria extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		if (Validator
				.isEmpty(facadeContext
						.getFields()
						.get(
								"CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria"))) {
			FacadeUtil.sendAjaxMessage(facadeContext,
					"Favor informar a fonte de materia prima.");
		}

		
		Integer fk = Integer
				.valueOf(facadeContext
						.getFields()
						.get(
								"CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria")
						.toString());
		FonteMateriaPrimaCarvoaria fonteMateriaPrimaCarvoaria = FonteMateriaPrimaCarvoaria
				.findByPrimaryKey(fk);
		fonteMateriaPrimaCarvoaria = facadeContext.getEntityManager().merge(
				fonteMateriaPrimaCarvoaria);

		Collection<CarvoariaFonteMateriaPrimaCarvoaria> col = (Collection<CarvoariaFonteMateriaPrimaCarvoaria>) session
				.get("fontesMateriaPrima");

		if (col == null) {
			col = new ArrayList<CarvoariaFonteMateriaPrimaCarvoaria>(10);
			session.put(
					"fontesMateriaPrima", col);
		}

		if (col != null) {
			boolean existe = false;
			for (CarvoariaFonteMateriaPrimaCarvoaria item : col) {
				if (item.getFonteMateriaPrimaCarvoaria()
						.getPkFonteMateriaPrimaCarvoaria().equals(fk)) {
					FacadeUtil.sendAjaxMessage(facadeContext,
							"Essa fonte de materia prima já foi adicionada.");
					existe = true;

					break;
				}
			}
			if (!existe) {
				CarvoariaFonteMateriaPrimaCarvoaria obj = new CarvoariaFonteMateriaPrimaCarvoaria();
				obj.setFonteMateriaPrimaCarvoaria(fonteMateriaPrimaCarvoaria);
				col.add(obj);
			}
		}

	}

}
