package br.gov.ms.sgi.crud.exception;


public class SGIErrorException extends SGIException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SGIErrorException(String message){
		super(message, Level.ERROR);
	}

}
