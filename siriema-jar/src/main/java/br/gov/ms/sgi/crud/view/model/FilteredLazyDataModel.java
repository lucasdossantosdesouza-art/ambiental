package br.gov.ms.sgi.crud.view.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.primefaces.model.SortOrder;

import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

public class FilteredLazyDataModel<E extends IBaseEntity> extends BaseLazyDataModel<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected Map<String, Object> filters = new HashMap<String, Object>();

	public FilteredLazyDataModel() {

	}

	public FilteredLazyDataModel(Class<E> clazz, IBaseBO<E> bo,	Map<String, Object> filters) {
		super(clazz, bo);
		this.filters = filters;
	}

	@Override
	public List<E> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filtersNaoUtilizar) {

		try {
			datasource = bo.findFiltered(clazz, startingAt, maxPerPage,	filters, getSortOrder(sortOrder), sortField);

			if (getRowCount() == 0) {
				setRowCount(bo.getRowCountFiltered(filters, clazz).intValue());
			}

			setPageSize(maxPerPage);

		} catch (ClassNotFoundException e) {
			throw new SGIErrorException("Erro ao executar a consulta. O tipo informado não foi encontrado.");
		}

		return datasource;
	}

}
