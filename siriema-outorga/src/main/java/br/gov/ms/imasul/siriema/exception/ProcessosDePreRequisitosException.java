package br.gov.ms.imasul.siriema.exception;

public class ProcessosDePreRequisitosException extends Exception {

    public ProcessosDePreRequisitosException(String message) {
        super(message);
    }


    public ProcessosDePreRequisitosException(String message, Exception e) {
        super(message, e);
    }
}
