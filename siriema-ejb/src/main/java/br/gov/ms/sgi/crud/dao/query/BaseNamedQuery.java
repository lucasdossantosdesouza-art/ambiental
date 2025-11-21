package br.gov.ms.sgi.crud.dao.query;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;

import org.apache.log4j.Logger;

import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

public class BaseNamedQuery<T> implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final Logger logger = Logger.getRootLogger();
	
	private EntityManager em;

	private String namedQuery;
	private Integer firstResult = 0;
	private Integer maxResults = Integer.MAX_VALUE;
	
	private Map<String, Object> parameters = new HashMap<String, Object>();

	public BaseNamedQuery(String namedQuery, EntityManager em) throws SGIException {
		this.namedQuery = namedQuery;
		this.em = em;
	}

	public BaseNamedQuery<T> setParam(String name, Object value) throws SGIException {
		parameters.put(name, value);
		return this;
	}

	@SuppressWarnings("unchecked")
	public List<T> getResultList() throws SGIException {
		try {
			return (List<T>) run().getResultList() ;
		} catch (IllegalStateException e) {
			logger.error("Uma query de Insert/Update/Delete foi executada como consulta.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na busca.");
		}
	}
	
	public BaseNamedQuery<T> setMaxResults(Integer maxResults) {
		this.maxResults = maxResults;
		return this;
	}
	
	public BaseNamedQuery<T> setFirstResult(Integer firstResult){
		this.firstResult = firstResult;
		return this;
	}

	@SuppressWarnings("unchecked")
	public T getSingleResult() throws SGIException {
		try {
			return (T) run().getSingleResult();
		} catch (NoResultException e) {
			return null;
		} catch (NonUniqueResultException e) {
			logger.info("Houve mais de um resultado para essa query [" + namedQuery + "]", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na busca.");
		} catch (IllegalStateException e) {
			logger.error("Uma query de Insert/Update/Delete foi executada como consulta.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na busca.");
		}
	}
	
	private Query run() {
		Query query = null;

		try {
			query = em.createNamedQuery(namedQuery)
							.setFirstResult(firstResult)
							.setMaxResults(maxResults);

		} catch (IllegalArgumentException e) {
			logger.error("A query [" + namedQuery + "] não existe.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado durante a realização da consulta.");
		}

		for (Entry<String, Object> parameter : parameters.entrySet()) {
			try {
				query.setParameter(parameter.getKey(), parameter.getValue());
			} catch (IllegalArgumentException e) {
				logger.error("Erro ao definir o parametro [" + parameter.getKey() + "] na query.", e);
				throw new SGIErrorException("Ocorreu um erro inesperado durante a realização da consulta.");
			}
		}

		return query;
	}
	
}
