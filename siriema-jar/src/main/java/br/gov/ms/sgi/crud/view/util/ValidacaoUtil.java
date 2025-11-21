package br.gov.ms.sgi.crud.view.util;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;

import javax.faces.component.UIComponent;
import javax.inject.Inject;
import javax.inject.Named;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;

import org.apache.log4j.Logger;

import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author lcmaia
 *
 */
@Named
public class ValidacaoUtil implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getRootLogger();

	@Inject
	FacesUtil facesUtil;


	/** valida se o valor está vazio e adiciona a mensagem no facescontext
	 * @param object
	 * @param errorMessage
	 */
	@SuppressWarnings("rawtypes")
	public ValidacaoUtil assertRequired(Object value, String errorMessage, String componentId) {
		if (value == null || "".equals(value)) {
			facesUtil.addErrorMessage(componentId, errorMessage);
			addErrorStyle(componentId);
		}else if (value instanceof List) {
			if (((List) value).size() == 0) {
				facesUtil.addErrorMessage(componentId, errorMessage);
				addErrorStyle(componentId);
			}
		} 
		if (value != null && !"".equals(value)) {
			removeErrorStyle(componentId);
		}

		return this;
	}

	public ValidacaoUtil assertRequired(Object value, String errorMessage) {
		return assertRequired(value, errorMessage , null);
	}


	/** verifica se há mensagens de erro no facescontext
	 * @return
	 */
	public Boolean isValid() {
		return (FacesUtil.getFacesContext().getMessageList().size() == 0);
	}


	/** Processa a validação de constraints JSR303
	 * @return constraintViolations.size()
	 */
	public <E> int validateConstraints(E object) {
		ValidatorFactory vf = Validation.buildDefaultValidatorFactory();
		Validator validator = vf.getValidator();
		Set<ConstraintViolation<E>> constraintViolations = validator.validate(object);

		for ( ConstraintViolation<E> cv : constraintViolations) {
			facesUtil.addErrorMessage(null, cv.getMessage());
		}

		return constraintViolations.size();
	}

	public void addErrorStyle(String componentId) {
		String id = ":principal:" + ((componentId != null)?(componentId):(""));
		UIComponent component = FacesUtil.getFacesContext().getViewRoot().findComponent(id);
		if (component != null) {
			String style = "";
			if (component.getAttributes().get("styleClass") != null) {
				style = (String) component.getAttributes().get("styleClass");
				style = style.replaceAll("ui-state-error", "");
				style = style.replaceAll("  ", " ");
				style = style.trim();
			}
			style = style + " ui-state-error";
			style = style.trim();
			component.getAttributes().put("styleClass", style);
		} else {
			log.error("Não foi possível encontrar o componnet com id ["+id+"].");
		}
	}
	
	public void removeErrorStyle(String componentId) {
		String id = ":principal:" + ((componentId != null)?(componentId):(""));
		UIComponent component = FacesUtil.getFacesContext().getViewRoot().findComponent(id);
		String style = "";
		if (component != null) {
			if (component.getAttributes().get("styleClass") != null) {
				style = (String) component.getAttributes().get("styleClass");
				style = style.replaceAll("ui-state-error", "");
				style = style.replaceAll("  ", " ");
				style = style.trim();
			}
			component.getAttributes().put("styleClass", style);
		} else {
			log.error("Não foi possível encontrar o componnet com id ["+id+"].");
		}
	}

	public String getComponentRequiredMessage(String errorMessage, String componentId) {
		if (errorMessage == null) {
			UIComponent component = FacesUtil.getFacesContext().getViewRoot().findComponent(":principal:" + ((componentId != null)?(componentId):("")));
			return (String) component.getAttributes().get("requiredMessage");
		} else {
			return errorMessage;
		}
	}
	
	/**
	 * Método para validação de Data e Hora
	 * @param data
	 * @param hora
	 * @return Data e hora 
	 */
	public Date validateDataHora(Date data, String hora) throws SGIException {
		String[] timeRealizacao = hora.split(":");

		if (Integer.parseInt(timeRealizacao[0]) > 23 || Integer.parseInt(timeRealizacao[1]) > 59 ) {
			throw new SGIErrorException("Hora inválida.");
		}
		
		if (data != null) {
			Calendar calDataRealizacao = Calendar.getInstance();  
			calDataRealizacao.setTime(data) ;  				  
			calDataRealizacao.set(Calendar.HOUR_OF_DAY, Integer.parseInt(timeRealizacao[0]));  
			calDataRealizacao.set(Calendar.MINUTE, Integer.parseInt(timeRealizacao[1]));  
			calDataRealizacao.set(Calendar.SECOND, 0);  
			calDataRealizacao.set(Calendar.MILLISECOND, 0);
			
			return calDataRealizacao.getTime();
		} else {
			throw new SGIErrorException("Data inválida.");
		}
	}

}
