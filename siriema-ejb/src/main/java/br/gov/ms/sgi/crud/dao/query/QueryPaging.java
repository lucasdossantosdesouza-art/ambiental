package br.gov.ms.sgi.crud.dao.query;

public interface QueryPaging {

	/**
	 * @return the firstResult
	 */
	public abstract Integer getFirstResult();

	/**
	 * @param firstResult
	 *            the firstResult to set
	 */
	public abstract void setFirstResult(Integer firstResult);

	/**
	 * @return the maxResults
	 */
	public abstract Integer getMaxResults();

	/**
	 * @param maxResults 
	 *            the maxResults to set
	 */
	public abstract void setMaxResults(Integer maxResults);

}