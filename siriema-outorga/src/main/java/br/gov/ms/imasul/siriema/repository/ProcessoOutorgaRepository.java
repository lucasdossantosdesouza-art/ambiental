package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.SituacaoPortariaOutorga;
import br.gov.ms.imasul.siriema.domain.TipoEtapa;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.repository.BaseRepository;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.List;

public class ProcessoOutorgaRepository extends BaseRepository {

    public ProcessoOutorgaRepository() {
    }

    public ProcessoOutorgaRepository(EntityManager em) {
        super(em);
        this.em = em;
    }

    public List<Outorga> findAllProcessosOutorgasPreRequisitoDeferidoComPortariaEmitida(TipoProcessoAdministrativo tipoProcessoOutorga, Pessoa pessoa,
                                                                                        CentroInformacao centroInformacao, Papel papel) {
        Query query = em.createNamedQuery(
                "Outorga.findAllProcessosOutorgasPreRequisitoDeferidoComPortariaEmitida")
                .setParameter("tipoProcessoOutorga", tipoProcessoOutorga)
                .setParameter("pessoa", pessoa)
                .setParameter("centroInformacao", centroInformacao)
                .setParameter("tipoEtapa", TipoEtapa.ARQUIVO_DEFERIDO)
                .setParameter("situacaoPortaria", SituacaoPortariaOutorga.EMITIDA)
                .setParameter("papel", papel);
        List<Outorga> outorgasPreRequisito =  query.getResultList();

        return outorgasPreRequisito;
    }

    public List<Outorga> findAllProcessosOutorgasByPreRequisito (Outorga preRequisito) {

        Query query = em.createNamedQuery(
                "Outorga.findAllProcessosOutorgasByPreRequisito")
                .setParameter("processoPreRequisito", preRequisito);
        List<Outorga> outorgasPreRequisito =  query.getResultList();

        return outorgasPreRequisito;

    }

    public List<Outorga> findAllProcessosOutorgasByProcessoTransferido (Outorga processoTransferido) {

        Query query = em.createNamedQuery(
                "Outorga.findAllProcessosOutorgasByProcessoTransferido")
                .setParameter("processoTransferido", processoTransferido);
        List<Outorga> outorgasTransferidas =  query.getResultList();

        return outorgasTransferidas;

    }



    public List<Outorga> findAllProcessosOutorgaComDurhsAnexadas(Outorga model, List<DeclaracaoUso> declaracaoUsos) {
        Query query = em.createNamedQuery(
                "ProcessoOutorgaDeclaracaoUso.findAllProcessosOutorgaComDurhsAnexadas")
                .setParameter("outorga", model)
                .setParameter("declaracaoUsos", declaracaoUsos);

        return query.getResultList();

    }

}