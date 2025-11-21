package br.com.nexen.florestal.util.agendamento;

import java.io.Serializable;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.persistence.EntityManager;

import org.apache.log4j.Logger;

/**
 * @author dmota
 *
 */
public abstract class Job implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected static final Logger log = Logger.getRootLogger();
	protected EntityManager em = null;
	
	private String rootPath;
	
	/**
	 * 
	 */
	public Job() {
		Context ctx;
		try {
			ctx = new InitialContext();
			rootPath = (String) ctx.lookup("java:app/data/root");
		} catch (NamingException e) {
			log.error("Failed to find the resource [java:app/data/root]", e);
		}
	}
	
	public String getRootPath() {
		return rootPath;
	}

	public void execute() {
	}
	
}
