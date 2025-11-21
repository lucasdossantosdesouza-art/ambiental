package br.gov.ms.imasul.siriema.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ListaVerficacoesZonaAmortecimento;
import br.gov.ms.imasul.siriema.entity.ListaVerificacoes;
import br.gov.ms.imasul.siriema.entity.ListaVerificacoesBioma;
import br.gov.ms.imasul.siriema.entity.ListaVerificacoesUnidadeConservacao;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

public class ListaVerificacoesRepository {
	private static final Logger logger = Logger.getRootLogger();

	protected EntityManager em;

	public ListaVerificacoesRepository() {
	}

	public ListaVerificacoesRepository(EntityManager em) {
		super();
		this.em = em;
	}

	public EntityManager getEm() {
		return em;
	}

	public void setEm(EntityManager em) {
		this.em = em;
	}

	public ListaVerificacoes save(ListaVerificacoes listaVerificacoes, List<ListaVerficacoesZonaAmortecimento> listaVerficacoesZonaAmortecimentos, 
			List<ListaVerificacoesUnidadeConservacao> listaVerificacoesUnidadeConservacao, List<ListaVerificacoesBioma> listaVerificacoesBiomas) {
		try {
			if (listaVerificacoes.isPersistent()) {
				listaVerificacoes = em.merge(listaVerificacoes);
			} else {
				em.persist(listaVerificacoes);
			}
			
			insertListaVerificacoesZonaAmortecimento(listaVerificacoes, listaVerficacoesZonaAmortecimentos);
			insertListaVerificacoesUnidadeConservacao(listaVerificacoes, listaVerificacoesUnidadeConservacao);
			insertListaVerificacoesBioma(listaVerificacoes, listaVerificacoesBiomas);
			
			return listaVerificacoes;
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}
	
	private void insertListaVerificacoesUnidadeConservacao(
			ListaVerificacoes listaVerificacoes,
			List<ListaVerificacoesUnidadeConservacao> list) {
		
		deleteListaVerificacoesUnidadeConservacao(listaVerificacoes);
		
		if(listaVerificacoes.getInseridoUC() != null && listaVerificacoes.getInseridoUC()) {
			for (ListaVerificacoesUnidadeConservacao item : list) {
				item.setListaVerificacoes(listaVerificacoes);
				if (!listaVerificacoes.getListaVerificacoesUnidadeConservacoes().contains(item)) {
					listaVerificacoes.getListaVerificacoesUnidadeConservacoes().add(item);
				}
			}
		}
	}

	private void deleteListaVerificacoesUnidadeConservacao(ListaVerificacoes model) {
		try {
			Query query = em.createQuery("Delete From ListaVerificacoesUnidadeConservacao lvza Where lvza.listaVerificacoes = :listaVerificacoes")
					.setParameter("listaVerificacoes", model);
			
			
			query.executeUpdate();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getListaVerificacoesUnidadeConservacoes().clear();	
	}

	/**
	 * 
	 */
	private void insertListaVerificacoesZonaAmortecimento(ListaVerificacoes listaVerificacoes, List<ListaVerficacoesZonaAmortecimento> list) throws SGIException {
		deleteListaVerificacoesZonaAmortecimento(listaVerificacoes);
		
		if(listaVerificacoes.getInseridoZA() != null && listaVerificacoes.getInseridoZA()) {
			for (ListaVerficacoesZonaAmortecimento item : list) {
				item.setListaVerificacoes(listaVerificacoes);
				if (!listaVerificacoes.getListaVerficacoesZonaAmortecimentos().contains(item)) {
					listaVerificacoes.getListaVerficacoesZonaAmortecimentos().add(item);
				}
			}
		}
	}
	
	/**
	 * 
	 */
	private void insertListaVerificacoesBioma(ListaVerificacoes listaVerificacoes, List<ListaVerificacoesBioma> list) throws SGIException {
		deleteListaVerificacoesBioma(listaVerificacoes);
		
		for (ListaVerificacoesBioma item : list) {
			item.setListaVerificacoes(listaVerificacoes);
			if (!listaVerificacoes.getListaVerificacoesBiomas().contains(item)) {
				listaVerificacoes.getListaVerificacoesBiomas().add(item);
			}
		}
	}
	
	/**
	 * 
	 */
	private void deleteListaVerificacoesZonaAmortecimento(ListaVerificacoes model) throws SGIException {
		try {
			Query query = em.createQuery("Delete From ListaVerficacoesZonaAmortecimento lvza Where lvza.listaVerificacoes = :listaVerificacoes")
					.setParameter("listaVerificacoes", model);
			
			
			query.executeUpdate();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getListaVerficacoesZonaAmortecimentos().clear();
	}
	
	/**
	 * 
	 */
	private void deleteListaVerificacoesBioma(ListaVerificacoes model) throws SGIException {
		try {
			Query query = em.createQuery("Delete From ListaVerificacoesBioma lvb Where lvb.listaVerificacoes = :listaVerificacoes")
					.setParameter("listaVerificacoes", model);
			
			
			query.executeUpdate();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getListaVerificacoesBiomas().clear();
	}

	public ListaVerificacoes getListaVerificacoesByCar(CAR car) {
		ListaVerificacoes listaVerificacoes = null;
		
		Query query = em.createNamedQuery("ListaVerificacoes.findAllByCar")
				.setParameter("car", car);
		
		try {
			listaVerificacoes = (ListaVerificacoes) query.getSingleResult();
		} catch (NonUniqueResultException e) {
			listaVerificacoes = (ListaVerificacoes) query.getResultList().get(0);
		} catch (NoResultException e) {
			listaVerificacoes = new ListaVerificacoes();
		} catch (Exception e) {
			throw e;
		}
		
		return listaVerificacoes;
	}

	//salva a lista de verificações ao avançar ou retroceder, na tela "Lista de verificações"
	public void save(ListaVerificacoes listaVerificacoes) {
		em.merge(listaVerificacoes);
	}
}
