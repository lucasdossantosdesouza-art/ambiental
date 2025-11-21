package br.gov.ms.imasul.siriema.exception;

public class FalhaEnvioEmailException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public FalhaEnvioEmailException(Exception e) {
		super(e);
	}
	
	public FalhaEnvioEmailException(String msg) {
		super(msg);
	}

}
