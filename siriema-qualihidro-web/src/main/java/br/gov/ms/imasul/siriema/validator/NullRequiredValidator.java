package br.gov.ms.imasul.siriema.validator;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.validator.FacesValidator;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;

import br.gov.ms.sgi.crud.view.util.PrimefacesUtil;

/**
 * 
 */
@FacesValidator("nullRequiredValidator")
public class NullRequiredValidator implements Validator {
//  null requered validator
	@Override
	public void validate(FacesContext arg0, UIComponent arg1, Object value) throws ValidatorException {
		if (value == null) {  
			PrimefacesUtil.addCallbackParam("error", true);
            throw new ValidatorException(new FacesMessage("")) ;  
        }  
	}
}
				