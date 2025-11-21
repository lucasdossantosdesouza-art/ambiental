package br.gov.ms.imasul.siriema.exception;

import br.gov.ms.sgi.crud.exception.SGIErrorException;

public class ProcessoAdministrativoDocumentoException extends SGIErrorException {

    public ProcessoAdministrativoDocumentoException(String message) {
        super(message);
    }
}
