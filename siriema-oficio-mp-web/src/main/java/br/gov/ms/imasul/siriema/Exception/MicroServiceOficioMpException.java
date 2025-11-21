package br.gov.ms.imasul.siriema.Exception;

public class MicroServiceOficioMpException extends Exception {

    public MicroServiceOficioMpException(Exception e){
        super(e);
    }

    public MicroServiceOficioMpException(String message, Exception e){
        super(message, e);
    }
}
