package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemProcessoLicenca;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;


@Default
@Stateless(name = "PautaFiscalizacaoItemLicencaBO")
@Local(IPautaFiscalizacaoItemLicencaBO.class)
public class PautaFiscalizacaoItemLicencaBO extends BaseBO<PautaFiscalizacaoItemProcessoLicenca>
        implements IPautaFiscalizacaoItemLicencaBO {

    @Audited
    public PautaFiscalizacaoItemProcessoLicenca save(PautaFiscalizacaoItemProcessoLicenca itemLicenca) throws SGIException {
        try {
            this.setupSave(itemLicenca);
            itemLicenca = super.save(itemLicenca);
            return itemLicenca;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    private void setupSave(PautaFiscalizacaoItemProcessoLicenca itemLicenca) {
        if(itemLicenca == null)
            throw new SGIErrorException("Licenca não pode ser vazio.");
    }
}