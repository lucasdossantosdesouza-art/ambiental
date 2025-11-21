package br.gov.ms.imasul.siriema.listener;

import javax.faces.component.UISelectOne;
import javax.faces.event.AbortProcessingException;
import javax.faces.event.SystemEvent;
import javax.faces.event.SystemEventListener;

/**
 * @author lcmaia
 */
public class PostValidationListener implements SystemEventListener {

    public boolean isListenerForSource(Object source) {
        return true;
    }

    public void processEvent(SystemEvent event) throws AbortProcessingException {
    	UISelectOne source = (UISelectOne) event.getSource();
    	
    	String style = "";
		if(source.getAttributes().get("styleClass") != null){
			style = (String) source.getAttributes().get("styleClass");
			style = style.replaceAll("ui-state-error", "");
			style = style.replaceAll("  ", " ");
			style = style.trim();
		}
        if(!source.isValid()) {
        	style = style + " ui-state-error";
        	style = style.trim();
        }

        source.getAttributes().put("styleClass", style);

    }
}