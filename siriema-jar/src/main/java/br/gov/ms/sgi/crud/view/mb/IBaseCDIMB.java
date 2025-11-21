package br.gov.ms.sgi.crud.view.mb;

import br.gov.ms.sgi.crud.entity.IBase;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.io.Serializable;

public interface IBaseCDIMB<E extends IBase> extends Serializable {

    public String viewNew();

    public void beginConversation();

    public void beginConversation(long timeout);

    public void endConversation();

    public String viewEdit() throws Exception;

    public String viewDelete();

    public String viewDefault();

    public String viewDetail();

    public String save() throws SGIException;

    public String cancel();

    public String delete();
}