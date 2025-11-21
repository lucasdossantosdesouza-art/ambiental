package br.gov.ms.sgi.crud.exception;

public class SGIInfoException extends SGIException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SGIInfoException(String message){
		super(message, Level.INFO);
	}
}
