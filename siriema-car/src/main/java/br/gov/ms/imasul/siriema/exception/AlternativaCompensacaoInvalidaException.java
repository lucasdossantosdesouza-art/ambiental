package br.gov.ms.imasul.siriema.exception;

public class AlternativaCompensacaoInvalidaException extends Exception {

    public AlternativaCompensacaoInvalidaException(String message){
        super(message);
    }

    public AlternativaCompensacaoInvalidaException(String message, Exception e){
        super(message, e);
    }

}
