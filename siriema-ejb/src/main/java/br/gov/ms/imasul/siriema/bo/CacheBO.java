package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;

import javax.ejb.EJB;
import javax.persistence.Persistence;

import br.gov.ms.sgi.crud.dao.IBaseDAO;

public class CacheBO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB protected IBaseDAO dao;
	
	public CacheBO() {

	}
	
	public void clearCache() {
		dao.getEntityManager().getEntityManagerFactory().getCache().evictAll();
		Persistence.createEntityManagerFactory("xfweb").getCache().evictAll();
		Persistence.createEntityManagerFactory("siriema").getCache().evictAll();
	}

}
