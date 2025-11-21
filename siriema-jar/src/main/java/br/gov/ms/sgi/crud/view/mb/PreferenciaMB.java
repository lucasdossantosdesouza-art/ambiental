package br.gov.ms.sgi.crud.view.mb;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import javax.enterprise.context.SessionScoped;
import javax.inject.Named;

import org.primefaces.component.datatable.DataTable;
import org.primefaces.event.data.PageEvent;
import org.primefaces.event.data.SortEvent;

import br.gov.ms.sgi.crud.view.util.FacesUtil;

@Named
@SessionScoped
public class PreferenciaMB implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final int FIRST_PAGE = 0;
	private static final int ROWS_PERPAGE = 10;
	private static final String SORT_FIELD = "";
	private static final String SORT_ORDER = "";
	private static final String INITIAL_PATH = "/";

	private int first = FIRST_PAGE;
	private String sortBy = SORT_FIELD;
	private String sortOrder = SORT_ORDER;
	private int numRows = ROWS_PERPAGE;
	private String bean = "";
	private String path = INITIAL_PATH;
	private Map<String, Object> params = new HashMap<String, Object>();
	private Map<String, Object> filters = new HashMap<String, Object>();

	public int getFirst() {
		verify();
		return first;
	}

	public void setFirst(int first) {
		this.first = first;
	}

	public String getSortBy() {
		verify();
		return sortBy;
	}

	public void setSortBy(String sortBy) {
		this.sortBy = sortBy;
	}
	
	public String getSortOrder() {
		return sortOrder;
	}
	
	public void setSortOrder(String sortOrder) {
		this.sortOrder = sortOrder;
	}

	public int getNumRows() {
		verify();
		return numRows;
	}

	public void setNumRows(int numRows) {
		this.numRows = numRows;
	}

	public String getBean() {
		return bean;
	}

	public void setBean(String bean) {
		this.bean = bean;
	}

	public Map<String, Object> getParams() {
		verify();
		return params;
	}

	public void setParams(String bean, Map<String, Object> params) {
		verify();
		this.bean = bean;
		this.params = params;
	}
	
	public Map<String, Object> getFilters() {
		verify();
		return filters;
	}

	public void setFilters(String bean, Map<String, Object> filters) {
		verify();
		this.bean = bean;
		this.filters = filters;
	}

	public void onPageEvent(PageEvent event) {
		verify();
		DataTable dataTable = (DataTable) event.getSource();
		this.setFirst(dataTable.getFirst());
		this.setNumRows(dataTable.getRows());
	}
	
	public void onSortEvent(SortEvent event) {
		verify();
		DataTable dataTable = (DataTable) event.getSource();
		this.setSortBy((String) dataTable.getSortBy());
		this.setSortOrder(dataTable.getSortOrder());
	}
	
	private void verify() {
		String uri = FacesUtil.getViewId();
		String newPath = uri.substring(0, uri.lastIndexOf("/"));
		if (newPath != null && !path.equals(newPath)) {
			reload(newPath);
		}
	}
	
	private void reload(String newPath) {
		this.path = newPath;
		this.first = FIRST_PAGE;
		this.numRows = ROWS_PERPAGE;
		this.sortBy = SORT_FIELD;
		this.sortOrder = SORT_ORDER;
		this.params.clear();
		this.filters.clear();
	}
	
	public Object get(String param) {
		verify();
		return params.get(param);
	}
	
	public void put(String param, Object value) {
		verify();
		params.put(param, value);
	}
	
	public boolean contains(String param) {
		verify();
		return params.containsKey(param);
	}
	
}
