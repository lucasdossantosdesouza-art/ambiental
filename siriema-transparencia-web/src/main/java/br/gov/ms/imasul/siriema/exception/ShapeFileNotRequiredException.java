package br.gov.ms.imasul.siriema.exception;

public class ShapeFileNotRequiredException extends Exception{

    public ShapeFileNotRequiredException(String message) {
        super(message);
    }

    public ShapeFileNotRequiredException() {
        super();
    }
}
