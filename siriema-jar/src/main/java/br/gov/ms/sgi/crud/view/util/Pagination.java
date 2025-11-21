package br.gov.ms.sgi.crud.view.util;

import java.util.HashMap;
import java.util.Map;

import br.gov.ms.imasul.siriema.entity.Pessoa;

public class Pagination {

	private Integer index;
	private Integer maxPerPage;
	private String sort;
	private String field;
	private Map<String, Object> filters = new HashMap<>();
	private Pessoa userLogged;

	public Pagination() {
	}

	/**
	 *
	 * @param index indice da pagina
	 * @param maxPerPage quantidade maxima por pagina 
	 * @param sort ASCENDING ou DESCENDING
	 * @param order campo que será ordenado
	 * @param filters filtro da pagina de localizar
	 * @param userLogged usado para o participe
	 */
	public Pagination(Integer index, Integer maxPerPage, String sort, String order, Map<String, Object> filters, Pessoa userLogged) {
		this.index = index;
		this.maxPerPage = maxPerPage;
		this.sort = sort;
		this.field = order;
		this.filters = filters;
		this.userLogged = userLogged;
	}

	public Pagination(Integer index, Integer maxPerPage, String sort, String order, Map<String, Object> filters) {
		this.index = index;
		this.maxPerPage = maxPerPage;
		this.sort = sort;
		this.field = order;
		this.filters = filters;
		this.userLogged = userLogged;
	}

	/**
	 *  Retorna o indice da pagina
	 * @return
	 */
	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	/**
	 * Retorna a quantidade maxima de registros por pagina
	 * @return
	 */
	public Integer getMaxPerPage() {
		return maxPerPage;
	}

	public void setMaxPerPage(Integer maxPerPage) {
		this.maxPerPage = maxPerPage;
	}

	/**
	 * Retorna o campo que será ordenado
	 * @return
	 */
	public void setField(String field) {
		this.field = field;
	}

	public void setSort(String sort) {
		this.sort = sort;
	}

	/**
	 * Retorna a ordem da ordenação "ASCENDING" ou "DESCENDING"
	 * @return
	 */
	public String getSort() {
		return sort;
	}

	public String getField() {
		return field;
	}

	/**
	 * Retorna o filtro com os valores que devem ser adicionados na tela
	 * @return
	 */
	public Map<String, Object> getFilters() {
		return filters;
	}

	public void setFilters(Map<String, Object> filters) {
		this.filters = filters;
	}

	public Pessoa getUserLogged() {
		return userLogged;
	}

	public void setUserLogged(Pessoa userLogged) {
		this.userLogged = userLogged;
	}

}