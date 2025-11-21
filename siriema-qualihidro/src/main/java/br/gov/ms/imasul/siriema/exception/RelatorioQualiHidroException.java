package br.gov.ms.imasul.siriema.exception;

public class RelatorioQualiHidroException extends RuntimeException {

    public RelatorioQualiHidroException(String message){
        super(message);
    }

    public RelatorioQualiHidroException(String message, Exception e){
        super(message, e);
    }
}
