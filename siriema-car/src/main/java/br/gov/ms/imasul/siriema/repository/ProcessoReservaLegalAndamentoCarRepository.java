package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoReservaLegalAndamentoCAR;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.repository.BaseRepository;

import javax.persistence.EntityManager;
import java.util.List;

public class ProcessoReservaLegalAndamentoCarRepository extends BaseRepository {

    public ProcessoReservaLegalAndamentoCarRepository(EntityManager em) {
        this.em = em;
    }

    public ProcessoReservaLegalAndamentoCarRepository(){}

    public List<ProcessoReservaLegalAndamentoCAR> getProcessosReservaLegalAndamentoCAR(
            CAR model) throws SGIException {
        try {
            return this.<ProcessoReservaLegalAndamentoCAR> runNamedQuery(
                            "ProcessoReservaLegalAndamentoCAR.findAllByCAR")
                    .setParam("cAR", model).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

}
