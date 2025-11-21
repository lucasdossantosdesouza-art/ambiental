package br.com.nexen.florestal.util;

import java.util.Vector;

import javax.servlet.http.HttpSession;

import br.com.nexen.xfweb.facade.XFacadeContext;

public class SessionCollectionUtil {

	private HttpSession session = null;
	private Vector<String> collections = null;
	private SessionCollectionUtil sessionCollections = null;

	private static final String VECTOR_NAME = "SESSION_VECTOR";
	private static final String SESSIONCOLLECTION_NAME = "SESSION_COLLECTIONS";

	public SessionCollectionUtil(XFacadeContext facadeContext) {
		this(facadeContext.getRequest().getSession());
	}

	@SuppressWarnings("unchecked")
	public SessionCollectionUtil(HttpSession session) {
		this.session = session;

		this.sessionCollections = (SessionCollectionUtil) this.session
				.getAttribute(SESSIONCOLLECTION_NAME);
		if (this.sessionCollections == null) {
			this.sessionCollections = this;
			this.session.setAttribute(SESSIONCOLLECTION_NAME, this);
		}
		this.sessionCollections.session = session;
		this.sessionCollections.collections = (Vector<String>) this.session
				.getAttribute(VECTOR_NAME);
		if (this.sessionCollections.collections == null) {
			this.sessionCollections.collections = new Vector<String>(5);
			this.sessionCollections.session.setAttribute(VECTOR_NAME, this.collections);
		}
	}

	public void put(String name, Object obj) {
		this.sessionCollections.session.setAttribute(name, obj);
		this.sessionCollections.collections.add(name);
	}

	public Object get(String name) {
		return this.sessionCollections.session.getAttribute(name);
	}

	public void clean(String name) {
		this.sessionCollections.session.removeAttribute(name);
		this.sessionCollections.collections.remove(name);
	}

	public void cleanAll() {
		for (String item : this.sessionCollections.collections) {
			this.session.removeAttribute(item);
		}
		this.sessionCollections.collections = null;
	}
}
