package br.gov.ms.sgi.crud.exception;


public class SGIWarnException extends SGIException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SGIWarnException(String message){
		super(message, Level.WARNING);
	}

}
