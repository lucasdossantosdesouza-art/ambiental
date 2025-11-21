package br.gov.ms.sgi.crud.view.model;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.sgi.crud.entity.IBase;
import br.gov.ms.sgi.crud.view.util.Pagination;
import org.primefaces.model.SortOrder;

import java.util.List;
import java.util.Map;

public class LazyDataModelServicesIgnoreUser<E extends IBase> extends LazyDataModelServices<E> {

    private static final long serialVersionUID = 1L;


    public LazyDataModelServicesIgnoreUser(BaseConsumer<E> bo, Map<String, Object> filters) {
        super(bo, filters);
        this.bo = bo;
        this.filters = filters;
    }

    @Override
    public List<E> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder,
                        Map<String, String> filtersNaoUsar) {
        Pagination pagination = new Pagination(calculatorIndexPage(startingAt, maxPerPage), maxPerPage,
                sortOrder.toString(), sortFieldDefault(sortField), filters);

        datasource = bo.findAll(pagination);

        if (getRowCount() == 0) {
            int valueTest = bo.getRowCount(pagination);
            setRowCount(valueTest);
        }

        setPageSize(maxPerPage);
        return datasource;
    }

    private String sortFieldDefault(String sortField) {
        return sortField == null ? "id" : sortField;
    }


}
