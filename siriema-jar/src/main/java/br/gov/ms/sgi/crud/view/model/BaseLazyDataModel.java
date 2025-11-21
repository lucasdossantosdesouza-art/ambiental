package br.gov.ms.sgi.crud.view.model;

import java.util.List;
import java.util.Map;

import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

public class BaseLazyDataModel<E extends IBaseEntity> extends LazyDataModel<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected Class<E> clazz;
	protected IBaseBO<E> bo;
	protected List<E> datasource;

	public BaseLazyDataModel() {
	}

	public BaseLazyDataModel(Class<E> clazz, IBaseBO<E> bo) {
		this.bo = bo;
		this.clazz = clazz;
	}

	@Override
	public E getRowData(String rowKey) {
		try {
			Integer key = Integer.valueOf(rowKey);
			if (datasource != null) {
				for (E entity : datasource) {
					if (entity.getId().equals(key))
						return entity;
				}
			}
		} catch (NumberFormatException e) {
			return null;
		}
		return null;
	}

	@Override
	public Object getRowKey(E entity) {
		return entity.getId();
	}

	@Override
	public List<E> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
		datasource = bo.findAll(clazz, startingAt, maxPerPage, sortOrder.toString(), sortField);

		if (getRowCount() == 0) {
			setRowCount(bo.getRowCount(clazz).intValue());
		}

		setPageSize(maxPerPage);

		return datasource;
	}

	@Override
	public void setRowIndex(int rowIndex) {
		if (rowIndex == -1 || getPageSize() == 0) {
			super.setRowIndex(-1);
		} else {
			super.setRowIndex(rowIndex % getPageSize());
		}
	}

	public String getSortOrder(SortOrder sortOrder) {
		switch (sortOrder) {
		case DESCENDING:
			return "DESC";

		case ASCENDING:
			return "ASC";

		default:
			return "ASC";

		}
	}
	
	public boolean isFiltered() {
		return (this instanceof FilteredLazyDataModel);
	}

}