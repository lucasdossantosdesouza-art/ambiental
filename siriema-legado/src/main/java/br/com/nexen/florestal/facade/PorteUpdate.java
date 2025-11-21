package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Porte;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class PorteUpdate extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext

	) throws FacadeInfoException, FacadeException, FacadeWarnException {

		Validator.assertRequired(facadeContext.getFields().get("nome"),
				"O campo [nome] deve ser preenchido.");

		Validator.assertRequired(facadeContext.getFields().get("codigo"),
				"O campo [codigo] deve ser preenchido.");

		Validator.assertRequired(
				facadeContext.getFields().get("limiteConsumo"),
				"O campo [Limite de Consumo] deve ser preenchido.");

		Porte porte = Porte.findByCodigo(facadeContext.getFields()
				.get("codigo").toString());

		if (!porte.getPkPorte().equals(facadeContext.getRequest().getXOId())) {
			throw new FacadeWarnException("O Porte ["
					+ facadeContext.getFields().get("nome")
					+ "] já está cadastrado no sistema.");
		}

	}

}
