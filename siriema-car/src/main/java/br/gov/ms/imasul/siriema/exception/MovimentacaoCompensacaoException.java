package br.gov.ms.imasul.siriema.exception;

public class MovimentacaoCompensacaoException extends Exception {

    public MovimentacaoCompensacaoException(String message) {
        super(message);
    }

    public MovimentacaoCompensacaoException(String message, Exception e) {
        super(message, e);
    }
}