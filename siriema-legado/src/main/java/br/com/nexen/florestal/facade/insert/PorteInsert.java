package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.Porte;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class PorteInsert extends FacadeInsert {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {

		Validator.assertRequired(facadeContext.getFields().get("nome"),
				"O campo [nome] deve ser preenchido.");

		Validator.assertRequired(facadeContext.getFields().get("codigo"),
				"O campo [codigo] deve ser preenchido.");

		Validator.assertRequired(facadeContext.getFields().get(
				"unidade.pkUnidade"), "O campo [unidade] deve ser preenchido.");

		Validator.assertRequired(
				facadeContext.getFields().get("limiteConsumo"),
				"O campo [Limite de Consumo] deve ser preenchido.");

		Porte porte = Porte.findByCodigo(facadeContext.getFields()
				.get("codigo").toString());

		if (porte != null) {
			throw new FacadeWarnException("O porte ["
					+ facadeContext.getFields().get("nome")
					+ "] já está cadastrado no sistema.");
		}

	}
}