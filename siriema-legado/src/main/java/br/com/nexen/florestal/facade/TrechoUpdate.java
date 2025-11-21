package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Municipio;
import br.com.nexen.florestal.model.Trecho;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class TrechoUpdate extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException,
			FacadeErrorException {

		Validator.assertRequired(facadeContext.getFields().get(
				"municipioOrigem.pkMunicipio"),
				"O campo [Município Origem] deve ser preenchido.");
		Integer fkMunicipioOrigem = new Integer(facadeContext.getFields().get(
				"municipioOrigem.pkMunicipio").toString());

		Validator.assertRequired(facadeContext.getFields().get(
				"municipioDestino.pkMunicipio"),
				"O campo [Município Destino] deve ser preenchido.");
		Integer fkMunicipioDestino = new Integer(facadeContext.getFields().get(
				"municipioDestino.pkMunicipio").toString());

		if (fkMunicipioOrigem.equals(fkMunicipioDestino)) {
			throw new FacadeWarnException("A origem e o destino são iguais.");
		}

		Trecho trecho = Trecho.findByOrigemDestino(Municipio
				.findByPrimaryKey(fkMunicipioOrigem), Municipio
				.findByPrimaryKey(fkMunicipioDestino));

		if ((trecho != null)
				&& (!trecho.getPkTrecho().equals(
						facadeContext.getRequest().getXOId()))) {
			throw new FacadeWarnException("O trecho com origem ["
					+ trecho.getMunicipioOrigem().getNome() + "] e destino ["
					+ trecho.getMunicipioDestino().getNome() + "] já existe.");
		}
	}
}
