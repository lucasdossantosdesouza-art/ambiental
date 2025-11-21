package br.gov.ms.imasul.siriema.exception;

import javax.ejb.EJBException;

public class ProcessoTransferidoEJBException extends EJBException {

    public ProcessoTransferidoEJBException(String message) {
        super(message);
    }


    public ProcessoTransferidoEJBException(String message, Exception e) {
        super(message, e);
    }
}
