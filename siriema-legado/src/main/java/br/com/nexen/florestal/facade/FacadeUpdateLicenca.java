/**
 * 
 */
package br.com.nexen.florestal.facade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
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

/**
 * @author Helton M. Leite
 * @since  16/03/2011
 *
 */
public class FacadeUpdateLicenca extends FacadeUpdate {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb.facade.
	 * XFacadeContext)
	 */
	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException,	FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
		
		Validator.assertRequired(facadeContext.getFields().get("numero"), "Número licença deve ser informado!");
		 
		try {
			Integer pkProcesso = Integer.parseInt(facadeContext.getFields().get("processo.pkProcesso").toString());
			Integer numero = Integer.valueOf(facadeContext.getFields().get("numero").toString());
			Integer pkLicenca = facadeContext.getRequest().getXOId();
			Licenca licenca = Licenca.findLicencaByNumeroProcesso(pkProcesso, numero, pkLicenca);
			if (licenca != null) {
				throw new FacadeErrorException("Já existe uma licença com este número para este processo");
			}
		} catch (NumberFormatException e) {
			throw new FacadeErrorException("Código do processo invalido!");
		}
		
		Validator.assertRequiredOneOf("Os campos Ano de Validade, Data de Validade ou Sem Data de Validade não podem ser preenchidos simultaneamente! Informe apenas um deles", 
				facadeContext.getFields().get("anoValidade"), facadeContext.getFields().get("dataValidade"), facadeContext.getFields().get("perpetuo"));
		
		try {
			if (facadeContext.getFields().get("dataValidade") != null && !facadeContext.getFields().get("dataValidade").equals("")) {
				Date dataValidade = simpleDateFormat.parse(facadeContext.getFields().get("dataValidade").toString());
				if (dataValidade.before(new Date())) {
					throw new FacadeInfoException("A data de validade não pode ser menor que a data atual!");
				}
			}
		} catch (ParseException e) {
			throw new FacadeErrorException("Data de validade invalida!");
		}
		
		if (facadeContext.getFields().get("anoValidade") != null && !facadeContext.getFields().get("anoValidade").equals("") && 
			facadeContext.getFields().get("dataExpedicao") != null && !facadeContext.getFields().get("dataExpedicao").equals("")) {
			
			try {
				Integer anoValidade = Integer.parseInt(facadeContext.getFields().get("anoValidade").toString());
				Date dataExpedicao = simpleDateFormat.parse(facadeContext.getFields().get("dataExpedicao").toString());
				Calendar calendar = Calendar.getInstance();
				calendar.setTime(dataExpedicao);
				calendar.add(Calendar.YEAR, anoValidade);
				Date dataValidade = calendar.getTime();
				facadeContext.getFields().put("dataValidade", simpleDateFormat.format(dataValidade));
			} catch (ParseException e) {
				throw new FacadeErrorException("Data expedição invalida!");
			}
		}
		if (facadeContext.getFields().get("perpetuo") != null && !facadeContext.getFields().get("perpetuo").equals("")) {
			facadeContext.getFields().put("dataValidade", null);
		}
	facadeContext.getFields().remove("perpetuo");
	}
}
