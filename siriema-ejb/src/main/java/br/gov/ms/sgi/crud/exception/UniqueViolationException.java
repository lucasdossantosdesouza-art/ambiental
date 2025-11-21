package br.gov.ms.sgi.crud.exception;

import javax.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class UniqueViolationException extends SGIErrorException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UniqueViolationException(String message) {
        super(message);
    }
	
}
