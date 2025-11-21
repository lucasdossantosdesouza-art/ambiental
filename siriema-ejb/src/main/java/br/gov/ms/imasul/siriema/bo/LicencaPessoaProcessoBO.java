package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.imasul.siriema.entity.LicencaPessoaProcesso;
import br.gov.ms.imasul.siriema.entity.PessoaProcesso;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.List;

public class LicencaPessoaProcessoBO extends BaseNonEjbBO<LicencaPessoaProcesso> {

    private static final long serialVersionUID = 1L;

    public LicencaPessoaProcessoBO() {

    }

    public void versiona(Licenca licenca){
        removeAllByLicenca(licenca.getId());
        saveAllByLicenca(licenca);
    }

    private void removeAllByLicenca(Integer licencaId){
        dao.deleteFromList(findAllByLicencaId(licencaId));
    }

    private void saveAllByLicenca(Licenca licenca){
        for (PessoaProcesso pessoaProcesso : licenca.getProcesso().getProcessoAdministrativoParticipes()) {
            dao.insert(new LicencaPessoaProcesso(pessoaProcesso, licenca));
        }
    }

    public List<LicencaPessoaProcesso> findAllByLicencaId(Integer licencaId) {
        try {
            return dao.<LicencaPessoaProcesso> runNamedQuery("LicencaPessoaProcesso.findByLicenca")
                    .setParam("licencaId", licencaId).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }


}
