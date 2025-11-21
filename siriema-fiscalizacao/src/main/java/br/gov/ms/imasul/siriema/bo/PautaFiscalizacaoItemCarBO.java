package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemCAR;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;


@Default
@Stateless(name = "PautaFiscalizacaoItemCarBO")
@Local(IPautaFiscalizacaoItemCarBO.class)
public class PautaFiscalizacaoItemCarBO extends BaseBO<PautaFiscalizacaoItemCAR>
        implements IPautaFiscalizacaoItemCarBO {

    @Audited
    public PautaFiscalizacaoItemCAR save(PautaFiscalizacaoItemCAR itemCAR) throws SGIException {
        try {
            this.setupSave(itemCAR);
            itemCAR = super.save(itemCAR);
            return itemCAR;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    private void setupSave(PautaFiscalizacaoItemCAR itemCAR) {
        if(itemCAR == null)
            throw new SGIErrorException("CAR não pode ser vazio.");
    }
}