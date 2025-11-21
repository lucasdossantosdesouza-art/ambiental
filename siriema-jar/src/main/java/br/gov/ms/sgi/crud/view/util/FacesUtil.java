package br.gov.ms.sgi.crud.view.util;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.enterprise.inject.Default;
import javax.faces.application.ConfigurableNavigationHandler;
import javax.faces.application.FacesMessage;
import javax.faces.application.FacesMessage.Severity;
import javax.faces.component.UIComponent;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.context.Flash;
import javax.inject.Named;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import br.com.nexen.xfweb.util.XMessage;
import br.gov.ms.sgi.crud.exception.SGIException;

@Named
@Default
public class FacesUtil implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private static final String NEWLINE = System.getProperty("line.separator");
	private static Logger log = Logger.getRootLogger();
	
	public static FacesContext getFacesContext() {
		FacesContext facesContext = FacesContext.getCurrentInstance();
		return facesContext;
	}

	public static HttpSession getHttpSession() {
		FacesContext facesContext = getFacesContext();
		HttpSession session = (HttpSession) facesContext.getExternalContext().getSession(true);
		return session;
	}

	public static ServletContext getServletContext() {
		FacesContext facesContext = getFacesContext();
		ServletContext context = (ServletContext) facesContext.getExternalContext().getContext();
		return context;
	}

	public static HttpServletResponse getHttpServletResponse() {
		FacesContext facesContext = getFacesContext();
		HttpServletResponse response = (HttpServletResponse) facesContext.getExternalContext().getResponse();
		return response;
	}

	public static HttpServletRequest getHttpServletRequest() {
		FacesContext facesContext = getFacesContext();
		HttpServletRequest request = (HttpServletRequest) facesContext.getExternalContext().getRequest();
		return request;
	}
	
	public static Map<String, String> getRequestParameterMap() {
		FacesContext facesContext = getFacesContext();
		Map<String, String> request = facesContext.getExternalContext().getRequestParameterMap();
		return request;
	}

	public static String getContextPath() {
		String contextPath = getHttpSession().getServletContext().getContextPath();
		return contextPath;
	}

	public static ConfigurableNavigationHandler getNavigationHandler() {
		ConfigurableNavigationHandler handler = (ConfigurableNavigationHandler)
				getFacesContext().getApplication().getNavigationHandler();
		return handler;
	}
	
	public static String getInitParameter(String param) {
		return getServletContext().getInitParameter(param);
	}
	
	public void addMessage(String componentId, SGIException e, String separator) {
		
		String[] messages = new String[0];
		if(e != null && separator != null)
			messages = e.getMessage().split(separator);
		if(componentId == null)
			componentId = "";
		
		for (int i=0;i< messages.length;i++) {
			switch (e.getLevel()) {
			case INFO:
				addInfoMessage(componentId, messages[i]);
				break;
			case WARNING:
				addWarningMessage(componentId, messages[i]);
				break;
			case ERROR:
				addErrorMessage(componentId, messages[i]);
				break;
			case FATAL:
				addFatalMessage(componentId, messages[i]);
				break;
			default:
				addInfoMessage(componentId, messages[i]);
				break;
			}
		}
	}
	
	public void addMessage(SGIException e, String separator) {
		addMessage(null, e, separator);
	}
	
	public void addMessage(String componentId, SGIException e) {
		if(e == null || e.getMessage() == null || NEWLINE == null)
			return;
		if(componentId == null)
			componentId = "";
		if (e.getMessage().contains(NEWLINE)) {
			addMessage(componentId, e, NEWLINE);
		} else {
			switch (e.getLevel()) {
			case INFO:
				addInfoMessage(componentId, e.getMessage());
				break;
			case WARNING:
				addWarningMessage(componentId, e.getMessage());
				break;
			case ERROR:
				addErrorMessage(componentId, e.getMessage());
				break;
			case FATAL:
				addFatalMessage(componentId, e.getMessage());
				break;
			default:
				addInfoMessage(componentId, e.getMessage());
				break;
			}
		}
	}
	
	public void addMessage(SGIException e) {
		addMessage(null, e);
	}
	
	public void addClientMessage() {
		Map<?, ?> map = getFacesContext().getExternalContext().getRequestParameterMap();
	    String componentId = (String) map.get("componentId");
	    String message = (String) map.get("message");
	    String severity = (String) map.get("severity");

	    if (!message.isEmpty() && message != null) {
	    	if (!severity.isEmpty() && severity != null) {
				if (severity.toUpperCase().equals("INFO")) {
					addInfoMessage(componentId, message);
					return;
				}
			    
				if (severity.toUpperCase().equals("WARN")) {
					addWarningMessage(componentId, message);
					return;
				}
				
				if (severity.toUpperCase().equals("ERROR")) {
					addErrorMessage(componentId, message);
					return;
				}
				
				if (severity.toUpperCase().equals("FATAL")) {
					addFatalMessage(componentId, message);
					return;
				}	    		
	    	} else {
	    		addInfoMessage(componentId, message);
	    	}
	    }
	}

	public void addMessage(String componentId, Severity severity, String message) {
		FacesContext facesContext = getFacesContext();
		FacesMessage facesMsg = new FacesMessage(severity, message, message);
		facesContext.addMessage(componentId, facesMsg);

		PrimefacesUtil.addCallbackParam("scrollToTop", true);
	}

	public void addErrorMessage(String componentId, String message) {
		addMessage(componentId, FacesMessage.SEVERITY_ERROR, message);
		PrimefacesUtil.addCallbackParam("error", true);
	}

	public void addInfoMessage(String componentId, String message) {
		addMessage(componentId, FacesMessage.SEVERITY_INFO, message);
		PrimefacesUtil.addCallbackParam("info", true);
	}

	public void addWarningMessage(String componentId, String message) {
		addMessage(componentId, FacesMessage.SEVERITY_WARN, message);
		PrimefacesUtil.addCallbackParam("warning", true);
	}

	public void addFatalMessage(String componentId, String message) {
		addMessage(componentId, FacesMessage.SEVERITY_FATAL, message);
	}

	public void logException(Exception ex) {
		getServletContext().log(null, ex);
		addErrorMessage(null, ex.getMessage());
	}

	public List<FacesMessage> getMessages(String componentId) {
		FacesContext facesContext = getFacesContext();

		Iterator<FacesMessage> iter;
		List<FacesMessage> list = new ArrayList<FacesMessage>();

		if (componentId.isEmpty()) {
			iter = facesContext.getMessages();
		} else {
			iter = facesContext.getMessages(componentId);
		}

		while (iter.hasNext()) {
			FacesMessage message = iter.next();
			list.add(message);
			log.debug(message.getSummary());
		}

		return list;
	}
	
	public void addLegacyMessage(String message, SGIException.Level severity) {
		switch (severity) {
		case INFO:
			new XMessage(XMessage.INFO, message, getHttpSession());
			break;
		case WARNING:
			new XMessage(XMessage.WARNING, message, getHttpSession());
			break;
		case ERROR:
			new XMessage(XMessage.ERROR, message, getHttpSession());
			break;
		case FATAL:
			new XMessage(XMessage.ERROR, message, getHttpSession());
			break;
		default:
			new XMessage(XMessage.INFO, message, getHttpSession());
			break;
		}
	}

	public void redirectRootPage(String message, SGIException.Level severity) {
		addLegacyMessage(message, severity);
		try {
			getFacesContext().getExternalContext().redirect(
					FacesUtil.getInitParameter("SIRIEMA_ROOT_PAGE"));
		} catch (IOException e) {
			log.error("Ocorreu um erro de redirecionamento.", e);
			addErrorMessage(null,"Ocorreu um erro de redirecionamento. Por favor tente novamente.");
		}
	}

	public String redirectToPage(String page) {
		return page + "?faces-redirect=true";
	}

	public String redirectToPageWithMessage(String page, String message, SGIException.Level severity){
		getFacesContext().getExternalContext().getFlash().setKeepMessages(true);
		switch (severity){
			case ERROR:
				addErrorMessage(null, message);
				break;
			case INFO:
				addInfoMessage(null, message);
				break;
			case WARNING:
				addWarningMessage(null, message);
				break;
			case FATAL:
				addFatalMessage(null, message);
				break;
			default:
				addInfoMessage(null, message);
				break;
		}
		return page + "?faces-redirect=true";
	}

	public static Flash getFlash() {
		FacesContext facesContext = getFacesContext();
		return facesContext.getExternalContext().getFlash();
	}
	
	public static String getRemoteAddr() {
		HttpServletRequest request = getHttpServletRequest();
		String host = request.getHeader("X-Real-IP");
		return host != null ? host : request.getRemoteAddr();
	}
	
	public static String getViewId() {
		FacesContext facesContext = getFacesContext();
		return facesContext.getViewRoot().getViewId();
	}
	
	public static boolean isPostback() {
		FacesContext facesContext = getFacesContext();
		return facesContext.isPostback();
	}
	
	public static String getRealPath(String uri) {
		FacesContext facesContext = getFacesContext();
		return facesContext.getExternalContext().getRealPath(uri);
	}
	
	public static UIComponent findComponent(UIComponent root, String id) {
		if(root.getId().contains(id)){
	        return root;
	    }
	    if(root.getChildCount() > 0){
	        for(UIComponent subUiComponent : root.getChildren()){
	                UIComponent returnComponent = findComponent(subUiComponent, id);
	                if(returnComponent != null){
	                    return returnComponent;
	            }
	        }
	    }
	    return null;
	}

	public void downloadFile(byte[] content, String fileName, String contentType) {
		FacesContext facesContext = FacesContext.getCurrentInstance();
		ExternalContext externalContext = facesContext.getExternalContext();

		try {
			externalContext.responseReset();
			externalContext.setResponseContentType(contentType);
			externalContext.setResponseContentLength(content.length);
			externalContext.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

			OutputStream output = externalContext.getResponseOutputStream();
			output.write(content);
			output.flush();

			facesContext.responseComplete();
			return;
		} catch (IOException e) {
			addErrorMessage(null, "Erro ao fazer download: " + e.getMessage());
		}
	}

}