package br.gov.ms.imasul.siriema.exception;

import javax.ejb.EJBException;

public class ProcessoPreRequisitoEJBException extends EJBException {

    public ProcessoPreRequisitoEJBException(String message) {
        super(message);
    }


    public ProcessoPreRequisitoEJBException(String message, Exception e) {
        super(message, e);
    }
}
