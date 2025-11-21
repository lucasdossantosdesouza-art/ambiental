package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.EJB;
import java.util.List;

public class LicencaDadosCartoraisBO extends BaseNonEjbBO<LicencaDadosCartorais> {

    private static final long serialVersionUID = 1L;

    @EJB
    IDocumentoPropriedadeImovelBO documentoPropriedadeImovelBO;

    public LicencaDadosCartoraisBO() {

    }

    public void removeAllByLicencaCAR(Integer licencaCARId){
        dao.deleteFromList(findAllByLicencaCARId(licencaCARId));
    }

    public void saveAllByLicenca(Licenca licenca, LicencaCAR licencaCAR){
        List<DocumentoPropriedadeImovel> documentoPropriedadeImovelList = documentoPropriedadeImovelBO.findAllByCAR(licenca.getProcesso().getEmpreendimento().getCar());

        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : documentoPropriedadeImovelList) {
            dao.insert(new LicencaDadosCartorais(documentoPropriedadeImovel, licencaCAR));
        }
    }

    public List<LicencaDadosCartorais> findAllByLicencaCARId(Integer licencaCARId) {
        try {
            return dao.<LicencaDadosCartorais> runNamedQuery("LicencaDadosCartorais.findByLicencaCAR")
                    .setParam("licencaCARId", licencaCARId).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }
}
