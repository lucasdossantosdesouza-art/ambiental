package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoConflito;
import br.gov.ms.imasul.siriema.entity.AreaImovel;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConflitoPerimetroCar;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;
import java.util.EnumSet;
import java.util.List;

public class ConflitoPerimetroCarRepository {

	protected EntityManager em;

	public ConflitoPerimetroCarRepository() {
	}

	public ConflitoPerimetroCarRepository(EntityManager em) {
		this.em = em;
	}

	@SuppressWarnings("unchecked")
	public List<ConflitoPerimetroCar> getConflitosPerimetroByCARConflitante(
			CAR model) throws Exception {
		EnumSet<SituacaoCar> situacoes = EnumSet.allOf(SituacaoCar.class);

		situacoes.remove(SituacaoCar.CANCELADO);
		situacoes.remove(SituacaoCar.INCOMPLETO);
		situacoes.remove(SituacaoCar.RETIFICADO);

		Query query = em
				.createNamedQuery(
						"ConflitoPerimetroCar.findAllByCarConflitosFindSituacao")
				.setParameter("carConflitante", model)
				.setParameter("situacoes", situacoes);

		try {
			return (List<ConflitoPerimetroCar>) query.getResultList();
		} catch (Exception e) {
			throw e;
		}
	}

	@SuppressWarnings("unchecked")
	public List<ConflitoPerimetroCar> getConflitosPerimetroByCAR(CAR model)
			throws Exception {

		Query query = em.createNamedQuery("ConflitoPerimetroCar.findAllByCAR")
				.setParameter("cAR", model);

		try {
			return (List<ConflitoPerimetroCar>) query.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	public ConflitoPerimetroCar getConflitoPerimetroByCARAndCARConflitante(
			CAR car, CAR carConflitante) throws Exception {

		ConflitoPerimetroCar conflito;

		Query query = em
				.createNamedQuery(
						"ConflitoPerimetroCar.findConflitoByCarAndCarConflito")
				.setParameter("cAR", car)
				.setParameter("carConflitante", carConflitante);
		try {
			conflito = (ConflitoPerimetroCar) query.getSingleResult();
		} catch (NoResultException e) {
			conflito = null;
		} catch (NonUniqueResultException e) {
			conflito = (ConflitoPerimetroCar) query.getResultList().get(0);
		} catch (Exception e) {
			throw e;
		}

		return conflito;
	}

	public void removeConflito(CAR carConflitado, CAR carConflitante)
			throws Exception {
		ConflitoPerimetroCar conflito = getConflitoPerimetroByCARAndCARConflitante(
				carConflitado, carConflitante);

		em.remove(conflito);
	}

	@SuppressWarnings("unchecked")
	public List<ConflitoPerimetroCar> getListConflitoPerimetroByCarAndTipoConflito(
			CAR car, TipoConflito tipoConflito) throws Exception {
		
		List<ConflitoPerimetroCar> conflito;
		
		Query query = em
				.createNamedQuery("ConflitoPerimetroCar.findAllByCarAndTipo")
				.setParameter("car", car)
				.setParameter("tipoConflito", tipoConflito);

		try {
			return conflito = (List<ConflitoPerimetroCar>) query.getResultList();
		}catch (NoResultException e) {
			conflito = null;
		}catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return conflito;
	}

	@SuppressWarnings("unchecked")
	public List<ConflitoPerimetroCar> getListConflitoPerimetroByTipoConflitoAndCarOrCarConflito(
			CAR car, TipoConflito tipoConflito) throws Exception {
		
		List<ConflitoPerimetroCar> conflito;
		
		Query query = em
				.createNamedQuery("ConflitoPerimetroCar.findConflitoByTipoConflitoAndCarOrCarConflito")
				.setParameter("cAR", car)
				.setParameter("carConflitante", car)
				.setParameter("tipoConflito", tipoConflito);
		
		try {
			return conflito = (List<ConflitoPerimetroCar>) query.getResultList();
		}catch (NoResultException e) {
			conflito = null;
		}catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return conflito;
	}

	public double getAreaTotalImovel(CAR car) {
		AreaImovel areaImovel = getAreaImovel(car, ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);
		if (areaImovel == null || areaImovel.getArea() == null) {
			return 0;
		}
		return areaImovel.getArea();
	}
	
	public BaseEntity save(BaseEntity entity) {
		if(entity.isPersistent()){
			entity = em.merge(entity);
		}else{
			em.persist(entity);
		}
		
		return entity;
	}

	public void flush(){
		em.flush();
	}
	
	public AreaImovel getAreaImovel(CAR car, ClasseAreaImovel classe) {
		AreaImovel area;
		Query query = em
				.createQuery("Select ai From AreaImovel ai Where ai.cAR = :car And ai.classe = :classe")
				.setParameter("car", car)
				.setParameter("classe", classe);
		try {
			area = (AreaImovel) query.getSingleResult();
		} catch (NoResultException e) {
			area = null;
		} catch (NonUniqueResultException e) {
			area = (AreaImovel) query.getResultList().get(0);
		} catch (Exception e) {
			throw e;
		}
		return area;
	}
}
