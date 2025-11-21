package br.gov.ms.imasul.siriema.listener;

import java.io.Serializable;

import javax.faces.application.ConfigurableNavigationHandler;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseEvent;
import javax.faces.event.PhaseId;
import javax.faces.event.PhaseListener;
import javax.servlet.http.HttpSession;

import br.com.nexen.xfweb.security.Login;

public class LoginPhaseListener implements PhaseListener, Serializable {

	private static final long serialVersionUID = 1L;

	@Override
	public PhaseId getPhaseId() {
		return PhaseId.RESTORE_VIEW;
	}
	
	@Override
	public void beforePhase(PhaseEvent event) {
		// Auto-generated method stub
	}
	
	@Override
	public void afterPhase(PhaseEvent event) {
		FacesContext context = event.getFacesContext();

		if (context != null) {
			if (context.getViewRoot() != null) {
				String viewId = context.getViewRoot().getViewId();

				HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
				Login login = (Login)session.getAttribute("XFWEB_LOGIN");
				

				ConfigurableNavigationHandler handler = (ConfigurableNavigationHandler) context.getApplication().getNavigationHandler();

				/* Security check */
				if (!viewId.startsWith("/public")) {
					if (login == null) {
						handler.performNavigation("root_page");
					} else {
						if (!login.isAllowed()) {
							handler.performNavigation("changepassword_page");
						}
						boolean temRepresentanteLegal = (boolean)session.getAttribute("TEM.REPRESENTANTE.LEGAL");
						if(!temRepresentanteLegal){
							handler.performNavigation("adicionarRepresentanteLegal_page");
					    }
					}
				}
			} else {
				context.responseComplete();
			}
		}
	}

}
