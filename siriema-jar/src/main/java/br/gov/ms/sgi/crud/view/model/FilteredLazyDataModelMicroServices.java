package br.gov.ms.sgi.crud.view.model;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.util.cdi.CDIServiceLocator;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.entity.IBase;
import br.gov.ms.sgi.crud.view.util.Pagination;
import org.primefaces.model.SortOrder;

import javax.naming.NamingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FilteredLazyDataModelMicroServices<E extends IBase> extends LazyDataModelServices<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

//	@Autowired
	private SecurityMB security;
	private Map<String, Object> filters = new HashMap<>();

	public FilteredLazyDataModelMicroServices(BaseConsumer<E> bo, Map<String, Object> filters) {
		super(bo, filters);
		this.filters = filters;
	}

	@Override
	public List<E> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder,
			Map<String, String> filtersNaoUtilizar) {

		try {
			this.security = CDIServiceLocator.getFacadeWithJNDI(SecurityMB.class);
			Pessoa userLogged = security.getLoggedIn();

			Pagination pagination = new Pagination(calculatorIndexPage(startingAt, maxPerPage), maxPerPage, sortOrder.toString(), sortFieldDefault(sortField), filters, userLogged);

			datasource = bo.findFiltered(pagination);

			if (getRowCount() == 0) {
				setRowCount(bo.getRowCountFiltered(pagination));
			}

			setPageSize(maxPerPage);

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}

		return datasource;
	}

	private String sortFieldDefault(String sortField) {
		return sortField == null ? "id" : sortField;
	}
	
	public Integer calculatorIndexPage(int startPage, int maxPerPage){
		return (startPage/maxPerPage) < 0 ? 0 : (startPage/maxPerPage) ; 
	}

}
