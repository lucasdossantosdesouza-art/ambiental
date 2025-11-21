package br.gov.ms.sgi.crud.exception;

import javax.ejb.EJBException;

public class SGIException extends EJBException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Level level;
	
	public enum Level{
		INFO, WARNING, ERROR, FATAL;
	}
	
	public SGIException (String message, Level level){
		super(message);
		this.level = level;
	}

	public SGIException(String message){
		super(message);
	}

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}
}
