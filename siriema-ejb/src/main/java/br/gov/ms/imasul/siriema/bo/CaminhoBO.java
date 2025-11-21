/**
 *
 */
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Caminho;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.EnumSet;
import java.util.List;

public class CaminhoBO extends BaseNonEjbBO<Caminho>{

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    public CaminhoBO() {
    }


    public List<Caminho> findCaminhoAtualByProcessoEStatusEncaminhamentoList(Processo processo, EnumSet<Caminho.StatusEncaminhamento> statusList){
        try {
            if (statusList == null || statusList.isEmpty()) {
                statusList = EnumSet.of(Caminho.StatusEncaminhamento.PENDENTE);
            }
            return dao.<Caminho> runNamedQuery("Caminho.findCaminhoAtualByProcessoEStatusEncaminhamentoList")
                    .setParam("processo", processo)
                    .setParam("statusList", statusList)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }

    }

    public Caminho save(Caminho model) {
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