package br.gov.ms.imasul.siriema.util.cdi;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

public class CDIServiceObjectLookup<E> {

	@SuppressWarnings("unchecked")
	public E getServiceObjectWithJNDI(String jndiPath) {
		Context ctx;
		try {
			ctx = new InitialContext();
			return (E) ctx.lookup(jndiPath);
		} catch (NamingException e) {
			e.printStackTrace();
			return null;
		}
	}
}
