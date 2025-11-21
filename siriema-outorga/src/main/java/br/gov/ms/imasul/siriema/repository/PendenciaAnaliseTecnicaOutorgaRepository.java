package br.gov.ms.imasul.siriema.repository;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.entity.PendenciaAnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;

public class PendenciaAnaliseTecnicaOutorgaRepository {
	
	protected EntityManager em;
	
	public PendenciaAnaliseTecnicaOutorgaRepository() {}
	
	public PendenciaAnaliseTecnicaOutorgaRepository(EntityManager em){
		this.em = em;
	}
	
	public PendenciaAnaliseTecnicaOutorga findByPendencia(ProcessoAdministrativoPendencia pendencia){
		Query query = em.createNamedQuery(
				"PendenciaAnaliseTecnicaOutorga.findByPendencia").setParameter(
				"pendencia", pendencia);
		try {
			return (PendenciaAnaliseTecnicaOutorga) query.getSingleResult();
		}catch(NoResultException o){
			return null;
		}
		catch (Exception e) {
			throw e;
		}
		
		
	}

}
