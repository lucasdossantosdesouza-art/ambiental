package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;

public class PendenciaTransacaoRepository extends BaseNonEjbBO<ProcessoAdministrativoPendencia> {

    public ProcessoAdministrativoPendencia findAllByProcessoAdministrativoAndTipoAndSituacaoAberta
            (CAR carPendente, TipoPendenciaProcessoAdministrativo tipoPendencia) {

        ProcessoAdministrativoPendencia pendencia;

        Query query = dao
                .createNamedQuery(
                        "ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndTipoAndSituacao")
                .setParameter("processoAdministrativo", carPendente)
                .setParameter("tipo",
                        tipoPendencia)
                .setParameter("situacao", SituacaoPendencia.ABERTA);

        try {
            pendencia = (ProcessoAdministrativoPendencia) query.getSingleResult();
        } catch (NoResultException e) {
            pendencia = null;
        } catch (NonUniqueResultException e) {
            pendencia = (ProcessoAdministrativoPendencia) query.getResultList()
                    .get(0);
        } catch (Exception e) {
            throw e;
        }

        return pendencia;
    }
}
