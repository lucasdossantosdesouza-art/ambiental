package br.com.nexen.florestal.facade;

import java.util.Calendar;
import java.util.Date;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class FacadeAtualizaDataExpedicaoLicenca extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		Validator.assertRequired(facadeContext.getFields().get("dataExpedicao"), "A data de expedição é obrigatória para impressão de uma licença.");
		
	}

	@Override
	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		Licenca licenca = (Licenca)facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);
		if(licenca.getDataValidade()==null){
			Date dataValidade = licenca.getDataExpedicao();
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(dataValidade);
			calendar.add(Calendar.YEAR, licenca.getAnoValidade());
			dataValidade = calendar.getTime();
			licenca.setDataValidade(dataValidade);
		}
		
		/**
		 * Manda imprimir a licenca
		 */
		FacadeImprimirLicenca facade = new FacadeImprimirLicenca();
		facade.execute(facadeContext);
	}

}
