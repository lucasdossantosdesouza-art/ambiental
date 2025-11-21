package br.gov.ms.imasul.siriema.mb;



import java.io.Serializable;

import javax.faces.application.FacesMessage.Severity;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.sgi.crud.view.util.FacesUtil;

@Named
public class SGIComponent implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Inject
	FacesUtil facesUtil;	
	
	
	public void addMessage(String message, Severity severity) {
		facesUtil.addMessage("componentMessages", severity, message);
	}
	
	

}
