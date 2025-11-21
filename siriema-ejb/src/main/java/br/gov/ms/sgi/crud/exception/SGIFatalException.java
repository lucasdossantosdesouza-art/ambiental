package br.gov.ms.sgi.crud.exception;


public class SGIFatalException extends SGIException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SGIFatalException(String message){
		super(message, Level.FATAL);
	}

}
