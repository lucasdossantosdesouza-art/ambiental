package br.com.nexen.florestal.facade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 25/10/2010
 *
 */
public class FacadeUpdateCoeficienteTMF extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/mm/yyyy");
		Date dataCadastro = null;
		try {
			dataCadastro = simpleDateFormat.parse(facadeContext.getFields().get("dataCadastro").toString());
		} catch (ParseException e) {
			throw new FacadeErrorException("Formato da data de cadastro inválido!");
		}
		String precoPautaInicial = facadeContext.getFields().get("precoPautaInicial").toString();
		String precoPautaFinal = facadeContext.getFields().get("precoPautaFinal").toString();
		
		if(facadeContext.getFields().get("active") == null) {
			facadeContext.getFields().put("active", "0");
		} 
		
		String percentualTMF = facadeContext.getFields().get("percentualTMF").toString();
		
		Validator.assertRequired(dataCadastro, "Data de cadastro obrigatória!");	
		Validator.assertRequired(precoPautaInicial, "Preço da pauta inicial obrigatória!");	
		Validator.assertRequired(precoPautaFinal, "Preço da pauta final obrigatória!");	
		Validator.assertRequired(percentualTMF, "Percentual da TMF obrigatório!");	
	}
}
