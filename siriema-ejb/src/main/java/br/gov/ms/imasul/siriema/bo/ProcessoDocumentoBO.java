package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.imasul.siriema.entity.ProcessoDocumento;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.EnumSet;
import java.util.List;

public class ProcessoDocumentoBO extends BaseNonEjbBO<ProcessoDocumento> {

    public ProcessoDocumentoBO() {

    }

    public List<ProcessoDocumento> findAllByProcesso(Integer pkProcesso) {
        try {
            return dao.<ProcessoDocumento> runNamedQuery("ProcessoDocumento.findAllByIdProcesso")
                    .setParam("pkProcesso", pkProcesso)
                    .getResultList();

        }catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public List<ProcessoDocumento> findAllByProcessoAdministrativoAndExistsDocumentos(
            Processo processo,
            Integer pkPessoaGRF) {
        try {
            return dao.<ProcessoDocumento> runNamedQuery(
                    "ProcessoDocumento.findAllByProcessoAdministrativoAndExistsDocumentos")
                    .setParam("processo", processo)
                    .setParam("idPessoaGRF", pkPessoaGRF)
                    .setParam("documentoReferente", DocumentoReferente.PESSOA_GRF )
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public ProcessoDocumento save(ProcessoDocumento model) throws SGIException {
        if (model.getId() == null) {
            model = dao.insert(model);
            dao.flush();
        } else {
            model = dao.update(model);
            dao.flush();
        }
        return model;
    }

}
