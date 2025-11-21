package br.gov.ms.sgi.crud.dao.query;

public interface QuerySorting {

	/**
	 * @param field
	 * 			Define nome do campo para ordenação ascendente 
	 */
	public abstract QuerySorting asc(String field);

	/**
	 * @param field
	 * 			Define nome do campo para ordenação descendente 
	 */
	public abstract QuerySorting desc(String field);

	/**
	 * @param prefix
	 * 			Define o prefixo identificador do objeto da query 
	 */
	public abstract String orderBy(String prefix);

	/**
	 * Recupera os campos definidos para ordenação ascendente 
	 */
	public String[] getAscending();
	
	/**
	 * Recupera os campos definidos para ordenação descendente 
	 */
	public String[] getDescending();

	/**
	 * Utilizado quando o tipo de ordenação é variável
	 * @param field Define nome do campo para ordenação escolhida
	 * @param type Valores possíveis: ASC, DESC
	 */
	public QuerySorting sort(String field, String type);

	public Boolean isEmpty();

}