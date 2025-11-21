package br.gov.ms.sgi.crud.view.model;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.util.cdi.CDIServiceLocator;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.entity.IBase;
import br.gov.ms.sgi.crud.view.util.Pagination;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

import javax.naming.NamingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LazyDataModelServices<E extends IBase> extends LazyDataModel<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	//@Autowired
	private SecurityMB security;
	
	protected BaseConsumer<E> bo;
	protected List<E> datasource;
	protected Map<String, Object> filters = new HashMap<String, Object>();

	public LazyDataModelServices(BaseConsumer<E> bo, Map<String, Object> filters) {
		this.bo = bo;
		this.filters = filters;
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
	public List<E> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder,
			Map<String, String> filtersNaoUsar) {

		try {
			this.security = CDIServiceLocator.getFacadeWithJNDI(SecurityMB.class);
			Pessoa userLogged = security.getLoggedIn();

			Pagination pagination = new Pagination(calculatorIndexPage(startingAt, maxPerPage), maxPerPage,
					sortOrder.toString(), sortFieldDefault(sortField), filters, userLogged);

			datasource = bo.findAll(pagination);

			if (getRowCount() == 0) {
				setRowCount(bo.getRowCount(pagination).intValue());
			}

			setPageSize(maxPerPage);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return datasource;
	}
	
	private String sortFieldDefault(String sortField) {
		return sortField == null ? "id" : sortField;
	}

	public Integer calculatorIndexPage(int startPage, int maxPerPage) {
		return (startPage / maxPerPage) < 0 ? 0 : (startPage / maxPerPage);
	}

	@Override
	public void setRowIndex(int rowIndex) {
		if (rowIndex == -1 || getPageSize() == 0) {
			super.setRowIndex(-1);
		} else {
			super.setRowIndex(rowIndex % getPageSize());
		}
	}

	public boolean isFiltered() {
		return (this instanceof FilteredLazyDataModelMicroServices);
	}

}