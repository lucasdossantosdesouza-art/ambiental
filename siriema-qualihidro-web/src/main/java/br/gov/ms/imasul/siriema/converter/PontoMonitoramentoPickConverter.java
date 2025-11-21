package br.gov.ms.imasul.siriema.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;
import javax.inject.Inject;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import br.com.common.util.StringUtil;
import br.gov.ms.imasul.siriema.bo.IPontoMonitoramentoBO;
import br.gov.ms.imasul.siriema.bo.PontoMonitoramentoBO;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

@FacesConverter(value = "pontoMonitoramentoPickConverter")
public class PontoMonitoramentoPickConverter extends BaseConverter<PontoMonitoramento> {

	public static final String BASEBO_JNDI_PATH = "java:app/siriema-qualihidro/PontoMonitoramentoBO!br.gov.ms.imasul.siriema.bo.IPontoMonitoramentoBO";

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;



	public PontoMonitoramentoPickConverter(){
		try {
			baseBO = (IPontoMonitoramentoBO) new InitialContext().lookup(BASEBO_JNDI_PATH);
			model = new PontoMonitoramento();
		} catch (NamingException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.converter.BaseConverter#getAsObject(javax.faces.context.FacesContext, javax.faces.component.UIComponent, java.lang.String)
	 */
	@Override
	public Object getAsObject(FacesContext cont, UIComponent arg1, String value) {
		try {
			if(!StringUtil.ehBrancoOuNulo(value)){
				model = ((IPontoMonitoramentoBO)baseBO).findByIdCustom(Integer.parseInt(value));
			}else{
				model = null;
			}
		} catch (NumberFormatException e) {
			e.printStackTrace();
		} catch (SGIException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.converter.BaseConverter#getAsString(javax.faces.context.FacesContext, javax.faces.component.UIComponent, java.lang.Object)
	 */
	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object value) {
		return super.getAsString(arg0, arg1, value);
	}

	

}
