package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class FacadeCancelarLicenca extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		Validator.assertRequired(facadeContext.getFields().get("motivoCancelamento"), "Motivo do cancelamento da licença obrigatório!");

		Integer pkLicenca = facadeContext.getRequest().getXOId();

		Licenca licenca = Licenca.findByPrimaryKey(pkLicenca);

		if (!licenca.getSituacao().equals(Licenca.Situacao.Emitida)) {
			throw new FacadeInfoException("Apenas licenças emitidas podem ser canceladas.");
		}

		facadeContext.getFields().put("situacao", Licenca.Situacao.Cancelada.ordinal());
	}

}
