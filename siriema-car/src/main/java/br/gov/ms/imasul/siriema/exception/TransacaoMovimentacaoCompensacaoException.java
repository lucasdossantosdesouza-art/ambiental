package br.gov.ms.imasul.siriema.exception;

import br.gov.ms.sgi.crud.exception.SGIException;

public class TransacaoMovimentacaoCompensacaoException extends SGIException {


    public TransacaoMovimentacaoCompensacaoException(String message, Level level) {
        super(message, level);
    }
}
