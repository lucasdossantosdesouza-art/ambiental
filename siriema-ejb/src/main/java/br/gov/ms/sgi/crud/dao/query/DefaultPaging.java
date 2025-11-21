package br.gov.ms.sgi.crud.dao.query;

public class DefaultPaging implements QueryPaging {

	private Integer firstResult = 0;
	private Integer maxResults = Integer.MAX_VALUE;

	public DefaultPaging() {
	}

	public DefaultPaging(Integer firstResult, Integer maxResults) {
		super();
		this.setFirstResult(firstResult);
		this.setMaxResults(maxResults);
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QueryPaging#getFirstResult()
	 */
	@Override
	public Integer getFirstResult() {
		return firstResult;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QueryPaging#setFirstResult(java.lang.Integer)
	 */
	@Override
	public void setFirstResult(Integer firstResult) {
		this.firstResult = firstResult;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QueryPaging#getMaxResults()
	 */
	@Override
	public Integer getMaxResults() {
		return maxResults;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QueryPaging#setMaxResults(java.lang.Integer)
	 */
	@Override
	public void setMaxResults(Integer maxResults) {
		this.maxResults = maxResults;
	}

}
