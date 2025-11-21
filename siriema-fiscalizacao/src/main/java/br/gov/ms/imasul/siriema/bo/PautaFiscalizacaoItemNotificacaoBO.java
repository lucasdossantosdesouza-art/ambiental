package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemNotificacao;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;


@Default
@Stateless(name = "PautaFiscalizacaoItemNotificacaoBO")
@Local(IPautaFiscalizacaoItemNotificacaoBO.class)
public class PautaFiscalizacaoItemNotificacaoBO extends BaseBO<PautaFiscalizacaoItemNotificacao> implements IPautaFiscalizacaoItemNotificacaoBO {

    @Audited
    public PautaFiscalizacaoItemNotificacao save(PautaFiscalizacaoItemNotificacao itemNotificacao) throws SGIException {
        try {
            this.setupSave(itemNotificacao);
            itemNotificacao = super.save(itemNotificacao);
            return itemNotificacao;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    private void setupSave(PautaFiscalizacaoItemNotificacao itemNotificacao) {
        if(itemNotificacao == null)
            throw new SGIErrorException("Notificação Fiscal não pode ser vazia.");
    }
}