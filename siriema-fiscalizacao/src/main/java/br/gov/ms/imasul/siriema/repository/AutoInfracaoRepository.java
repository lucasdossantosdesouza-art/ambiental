package br.gov.ms.imasul.siriema.repository;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.AutoInfracaoBoleto;

public class AutoInfracaoRepository {
	
	private EntityManager em;
	
	public AutoInfracaoRepository(EntityManager em){
		this.em = em;
	}
	
	@SuppressWarnings("unchecked")
	public List<AutoInfracao> findAllDiferentePagoAndNaoSeAplicaComBoletos() {
		Query query = null;
		List<AutoInfracao> autos = new ArrayList<AutoInfracao>();
		try {
			query  = em.createNamedQuery(
					"AutoInfracao.findAllDiferentePagoAndNaoSeAplicaComBoletos");
			autos = query.getResultList();
		} catch (NoResultException e) {
			e.printStackTrace();
		}
		return autos;
	}
	
	@SuppressWarnings("unchecked")
	public List<AutoInfracaoBoleto> findAllAutoInfracaoBoletoDiferenteCancelado(
			AutoInfracao model) {
		Query query = null;
		List<AutoInfracaoBoleto> boletos = new ArrayList<AutoInfracaoBoleto>();
		try {
			query = em.createNamedQuery(
							"AutoInfracaoBoleto.findAllByNotSituacaoBoleto")
					.setParameter("autoInfracao", model)
					.setParameter("situacoes", EnumSet.of(SituacaoBoleto.CANCELADO));
			boletos = query.getResultList();
		} catch (NoResultException e) {
			e.printStackTrace();
		}
		return boletos;
	}

	public void delete(AutoInfracaoBoleto autoInfracaoBoleto){
		AutoInfracaoBoleto autoInfracaoBoletoRemove = em.merge( autoInfracaoBoleto );
		em.remove( autoInfracaoBoletoRemove);
	}
}
