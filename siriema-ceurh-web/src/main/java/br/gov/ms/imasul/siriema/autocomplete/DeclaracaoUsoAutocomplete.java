package br.gov.ms.imasul.siriema.autocomplete;

import java.util.List;

import javax.faces.application.FacesMessage;

import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.sgi.crud.view.mb.BaseAutocomplete;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

public class DeclaracaoUsoAutocomplete extends BaseAutocomplete<DeclaracaoUso> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@Override
	public List<DeclaracaoUso> complete(String value) {
		String paramName = getParamName();
		if (bo == null) {
			System.out.println("##### BO não pode ser nulo!!!");
		} else {
			if (paramName != null && !paramName.isEmpty()) {
				return bo.autocomplete(DeclaracaoUso.class, paramName, value);
			} else {
				String message = "O nome do parâmetro não foi definido para o autocomplete.";
				FacesUtil.getFacesContext().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, message, message));
				return null;
			}
		}
		return null;
	}

}
