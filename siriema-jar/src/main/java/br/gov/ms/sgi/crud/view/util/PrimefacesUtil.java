package br.gov.ms.sgi.crud.view.util;

import org.primefaces.context.RequestContext;

public class PrimefacesUtil {

	public static RequestContext getRequestContext() {
		RequestContext context = RequestContext.getCurrentInstance();
		return context;
	}

	public static void addCallbackParam(String name, Object value) {
		RequestContext context = getRequestContext();
		context.addCallbackParam(name, value);
	}

	public static void execute(String script) {
		RequestContext context = getRequestContext();
		context.execute(script);
	}
}
