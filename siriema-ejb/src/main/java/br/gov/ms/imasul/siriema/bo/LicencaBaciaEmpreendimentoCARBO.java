package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.List;

public class LicencaBaciaEmpreendimentoCARBO extends BaseNonEjbBO<LicencaBaciaEmpreendimentoCAR> {

    private static final long serialVersionUID = 1L;

    public LicencaBaciaEmpreendimentoCARBO() {

    }

    public void versiona(Licenca licenca){
        removeAllByLicenca(licenca.getId());
        saveAllByLicenca(licenca);
    }

    private void removeAllByLicenca(Integer licencaId){
        dao.deleteFromList(findAllByLicencaId(licencaId));
    }

    private void saveAllByLicenca(Licenca licenca){
        for (EmpreendimentoBacia empreendimentoBacia : licenca.getProcesso().getEmpreendimento().getEmpreendimentoBacias()) {
            dao.insert(new LicencaBaciaEmpreendimentoCAR(empreendimentoBacia.getBacia(), licenca));
        }
    }

    public List<LicencaBaciaEmpreendimentoCAR> findAllByLicencaId(Integer licencaId) {
        try {
            return dao.<LicencaBaciaEmpreendimentoCAR> runNamedQuery("LicencaBaciaEmpreendimentoCAR.findByLicenca")
                    .setParam("licencaId", licencaId).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }


}
