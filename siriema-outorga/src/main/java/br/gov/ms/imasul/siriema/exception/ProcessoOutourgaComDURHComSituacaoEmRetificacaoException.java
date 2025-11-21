package br.gov.ms.imasul.siriema.exception;

import javax.ejb.EJBException;

/**
 * Created by japsantos on 17/10/17.
 */
public class ProcessoOutourgaComDURHComSituacaoEmRetificacaoException extends EJBException {

    public ProcessoOutourgaComDURHComSituacaoEmRetificacaoException(String message) {
        super(message);
    }


    public ProcessoOutourgaComDURHComSituacaoEmRetificacaoException(String message, Exception e) {
        super(message, e);
    }
}
