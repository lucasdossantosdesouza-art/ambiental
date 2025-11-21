
package br.gov.ms.imasul.siriema.mb;

import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import org.primefaces.model.SortOrder;

import br.gov.ms.imasul.siriema.bo.IModeloPendenciaBO;
import br.gov.ms.imasul.siriema.entity.ModeloPendencia;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;

/**
 * 
 */
@Named
@ConversationScoped
public class ModeloPendenciaMB extends BaseMB<ModeloPendencia> {

	@EJB IModeloPendenciaBO modeloPendenciaBO;
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(ModeloPendencia.class, modeloPendenciaBO, filters);
		}
	}
	
	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<ModeloPendencia>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<ModeloPendencia> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filterss) {
				try {
					datasource = modeloPendenciaBO.findFiltered(ModeloPendencia.class, startingAt, maxPerPage, filters, getSortOrder(sortOrder), sortField);
					if (getRowCount() == 0) {
						setRowCount(modeloPendenciaBO.getRowCountFiltered(filters, ModeloPendencia.class).intValue());
					}
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}
				
				setPageSize(maxPerPage);
				
				return datasource;
			}
		};
	}
}
				