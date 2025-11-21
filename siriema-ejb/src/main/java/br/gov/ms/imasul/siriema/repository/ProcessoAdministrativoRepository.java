package br.gov.ms.imasul.siriema.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;

public class ProcessoAdministrativoRepository {

	protected EntityManager em;

	public ProcessoAdministrativoRepository() {
	}

	public ProcessoAdministrativoRepository(EntityManager em) {
		this.em = em;
	}

	@SuppressWarnings("unchecked")
	public List<ProcessoAdministrativoParticipe> getParticipesByProcessoAdministrativo(ProcessoAdministrativo processo) {

		Query query = em
				.createNamedQuery("ProcessoAdministrativoParticipe.findAllByProcessoAdministrativo")
				.setParameter("processoAdministrativo", processo);
		try {
			return (List<ProcessoAdministrativoParticipe>) query.getResultList();
		} catch (Exception e) {
			throw e;
		}
	}
}
