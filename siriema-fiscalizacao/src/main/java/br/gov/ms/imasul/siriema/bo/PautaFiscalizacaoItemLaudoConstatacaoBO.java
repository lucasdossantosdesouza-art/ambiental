package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemLaudoConstatacao;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;


@Default
@Stateless(name = "PautaFiscalizacaoItemLaudoConstatacaoBO")
@Local(IPautaFiscalizacaoItemLaudoConstatacaoBO.class)
public class PautaFiscalizacaoItemLaudoConstatacaoBO extends BaseBO<PautaFiscalizacaoItemLaudoConstatacao>
        implements IPautaFiscalizacaoItemLaudoConstatacaoBO {

    @Audited
    public PautaFiscalizacaoItemLaudoConstatacao save(PautaFiscalizacaoItemLaudoConstatacao itemLaudoConstatacao) throws SGIException {
        try {
            this.setupSave(itemLaudoConstatacao);
            itemLaudoConstatacao = super.save(itemLaudoConstatacao);
            return itemLaudoConstatacao;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    private void setupSave(PautaFiscalizacaoItemLaudoConstatacao itemLaudoConstatacao) {
        if(itemLaudoConstatacao == null)
            throw new SGIErrorException("Laudo de Constatação não pode ser vazio.");
    }
}