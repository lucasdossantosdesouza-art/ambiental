
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import org.primefaces.model.DualListModel;
import org.primefaces.model.SortOrder;

import br.gov.ms.imasul.siriema.bo.ICondicionanteGeralOutorgaBO;
import br.gov.ms.imasul.siriema.domain.SituacaoCondicionanteGeralOutorga;
import br.gov.ms.imasul.siriema.entity.CondicionanteGeralOutorga;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;

/**
 * 
 */
@Named
@ConversationScoped
public class CondicionanteGeralOutorgaMB extends BaseMB<CondicionanteGeralOutorga> {

	@EJB ICondicionanteGeralOutorgaBO condicionanteGeralOutorgaBO;
	
	private DualListModel<SituacaoCondicionanteGeralOutorga> situacaoCondicionanteGeralOutorgaDualList = new DualListModel<SituacaoCondicionanteGeralOutorga>();
	private List<SituacaoCondicionanteGeralOutorga> situacaoCondicionanteGeralOutorgaSourceList = new ArrayList<SituacaoCondicionanteGeralOutorga>();
	private List<SituacaoCondicionanteGeralOutorga> situacaoCondicionanteGeralOutorgaTargetList = new ArrayList<SituacaoCondicionanteGeralOutorga>();
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public String viewNew() {
		beginConversation();
		return super.viewNew();
	}

	@Override
	public String viewEdit() {
		if(!this.model.getSituacao().equals(SituacaoCondicionanteGeralOutorga.ATIVA)){
			facesUtil.addErrorMessage(null, "Só é permitido editar Condicionantes com situação Ativa.");
			return null;
		}
		
		return super.viewEdit();
	}

	@SuppressWarnings("unchecked")
	@Override
	public String viewFilter() {		
		situacaoCondicionanteGeralOutorgaDualList = new DualListModel<SituacaoCondicionanteGeralOutorga>();
		situacaoCondicionanteGeralOutorgaSourceList = new ArrayList<SituacaoCondicionanteGeralOutorga>();
		situacaoCondicionanteGeralOutorgaTargetList = new ArrayList<SituacaoCondicionanteGeralOutorga>();	
		situacaoCondicionanteGeralOutorgaSourceList.addAll(EnumSet.allOf(SituacaoCondicionanteGeralOutorga.class));
		
		if(this.filters.containsKey("situacoes")) {
			situacaoCondicionanteGeralOutorgaTargetList = (List<SituacaoCondicionanteGeralOutorga>) this.filters.get("situacao");
			situacaoCondicionanteGeralOutorgaSourceList.removeAll(situacaoCondicionanteGeralOutorgaTargetList);
		}
		
		situacaoCondicionanteGeralOutorgaDualList.setSource(situacaoCondicionanteGeralOutorgaSourceList);
		situacaoCondicionanteGeralOutorgaDualList.setTarget(situacaoCondicionanteGeralOutorgaTargetList);
		
		return super.viewFilter();
	}

	public void desativarCondicionanteGeral() {
		if(!this.model.getSituacao().equals(SituacaoCondicionanteGeralOutorga.ATIVA)){
			facesUtil.addErrorMessage(null, "Só é permitido desativar Condicionantes com situação Ativa.");
			return;
		}
		
		this.model.setSituacao(SituacaoCondicionanteGeralOutorga.INATIVA);
		super.save();
	}
	
	public void reativarCondicionanteGeral() {
		if(!this.model.getSituacao().equals(SituacaoCondicionanteGeralOutorga.INATIVA)){
			facesUtil.addErrorMessage(null, "Só é permitido reativar Condicionantes com situação Inativa.");
			return;
		}
		
		this.model.setSituacao(SituacaoCondicionanteGeralOutorga.ATIVA);
		super.save();
	}

	@Override
	public String lazySearch() {
		
		if(!this.situacaoCondicionanteGeralOutorgaDualList.getTarget().isEmpty()){
			filters.put("situacao", this.situacaoCondicionanteGeralOutorgaDualList.getTarget());
		}
		
		return super.lazySearch();
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(CondicionanteGeralOutorga.class, condicionanteGeralOutorgaBO, filters);
		}
	}
	
	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<CondicionanteGeralOutorga>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<CondicionanteGeralOutorga> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filterss) {
				try {
					datasource = condicionanteGeralOutorgaBO.findAllBySituacaoAtiva(new DefaultSorting(), new DefaultPaging(startingAt, maxPerPage));

					if (getRowCount() == 0) {
						setRowCount(condicionanteGeralOutorgaBO.getRowCountFiltered(filters, CondicionanteGeralOutorga.class).intValue());
					}
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}
				
				setPageSize(maxPerPage);
				
				return datasource;
			}
		};
	}

	public DualListModel<SituacaoCondicionanteGeralOutorga> getSituacaoCondicionanteGeralOutorgaDualList() {
		return situacaoCondicionanteGeralOutorgaDualList;
	}

	public void setSituacaoCondicionanteGeralOutorgaDualList(
			DualListModel<SituacaoCondicionanteGeralOutorga> situacaoCondicionanteGeralOutorgaDualList) {
		this.situacaoCondicionanteGeralOutorgaDualList = situacaoCondicionanteGeralOutorgaDualList;
	}

	public List<SituacaoCondicionanteGeralOutorga> getSituacaoCondicionanteGeralOutorgaSourceList() {
		return situacaoCondicionanteGeralOutorgaSourceList;
	}

	public void setSituacaoCondicionanteGeralOutorgaSourceList(
			List<SituacaoCondicionanteGeralOutorga> situacaoCondicionanteGeralOutorgaSourceList) {
		this.situacaoCondicionanteGeralOutorgaSourceList = situacaoCondicionanteGeralOutorgaSourceList;
	}

	public List<SituacaoCondicionanteGeralOutorga> getSituacaoCondicionanteGeralOutorgaTargetList() {
		return situacaoCondicionanteGeralOutorgaTargetList;
	}

	public void setSituacaoCondicionanteGeralOutorgaTargetList(
			List<SituacaoCondicionanteGeralOutorga> situacaoCondicionanteGeralOutorgaTargetList) {
		this.situacaoCondicionanteGeralOutorgaTargetList = situacaoCondicionanteGeralOutorgaTargetList;
	}
}
				