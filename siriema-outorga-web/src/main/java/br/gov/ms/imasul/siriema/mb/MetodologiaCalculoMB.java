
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

import br.gov.ms.imasul.siriema.bo.IMetodologiaCalculoBO;
import br.gov.ms.imasul.siriema.domain.SituacaoMetodologiaCalculo;
import br.gov.ms.imasul.siriema.entity.MetodologiaCalculo;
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
public class MetodologiaCalculoMB extends BaseMB<MetodologiaCalculo> {

	@EJB IMetodologiaCalculoBO MetodologiaCalculoBO;
	
	private DualListModel<SituacaoMetodologiaCalculo> situacaoMetodologiaCalculoDualList = new DualListModel<SituacaoMetodologiaCalculo>();
	private List<SituacaoMetodologiaCalculo> situacaoMetodologiaCalculoSourceList = new ArrayList<SituacaoMetodologiaCalculo>();
	private List<SituacaoMetodologiaCalculo> situacaoMetodologiaCalculoTargetList = new ArrayList<SituacaoMetodologiaCalculo>();
	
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
		if(!this.model.getSituacao().equals(SituacaoMetodologiaCalculo.ATIVA)){
			facesUtil.addErrorMessage(null, "Só é permitido editar Metodologias com situação Ativa.");
			return null;
		}
		
		return super.viewEdit();
	}

	@SuppressWarnings("unchecked")
	@Override
	public String viewFilter() {		
		situacaoMetodologiaCalculoDualList = new DualListModel<SituacaoMetodologiaCalculo>();
		situacaoMetodologiaCalculoSourceList = new ArrayList<SituacaoMetodologiaCalculo>();
		situacaoMetodologiaCalculoTargetList = new ArrayList<SituacaoMetodologiaCalculo>();	
		situacaoMetodologiaCalculoSourceList.addAll(EnumSet.allOf(SituacaoMetodologiaCalculo.class));
		
		if(this.filters.containsKey("situacoes")) {
			situacaoMetodologiaCalculoTargetList = (List<SituacaoMetodologiaCalculo>) this.filters.get("situacao");
			situacaoMetodologiaCalculoSourceList.removeAll(situacaoMetodologiaCalculoTargetList);
		}
		
		situacaoMetodologiaCalculoDualList.setSource(situacaoMetodologiaCalculoSourceList);
		situacaoMetodologiaCalculoDualList.setTarget(situacaoMetodologiaCalculoTargetList);
		
		return super.viewFilter();
	}

	public void desativarMetodologia() {
		if(!this.model.getSituacao().equals(SituacaoMetodologiaCalculo.ATIVA)){
			facesUtil.addErrorMessage(null, "Só é permitido desativar Metodologias com situação Ativa.");
			return;
		}
		
		this.model.setSituacao(SituacaoMetodologiaCalculo.INATIVA);
		super.save();
	}
	
	public void reativarMetodologia() {
		if(!this.model.getSituacao().equals(SituacaoMetodologiaCalculo.INATIVA)){
			facesUtil.addErrorMessage(null, "Só é permitido reativar Metodologias com situação Inativa.");
			return;
		}
		
		this.model.setSituacao(SituacaoMetodologiaCalculo.ATIVA);
		super.save();
	}

	@Override
	public String lazySearch() {
		
		if(!this.situacaoMetodologiaCalculoDualList.getTarget().isEmpty()){
			filters.put("situacao", this.situacaoMetodologiaCalculoDualList.getTarget());
		}
		
		return super.lazySearch();
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(MetodologiaCalculo.class, MetodologiaCalculoBO, filters);
		}
	}
	
	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<MetodologiaCalculo>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<MetodologiaCalculo> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filterss) {
				try {
					datasource = MetodologiaCalculoBO.findAllBySituacaoAtiva(new DefaultSorting(), new DefaultPaging(startingAt, maxPerPage));

					if (getRowCount() == 0) {
						setRowCount(MetodologiaCalculoBO.getRowCountFiltered(filters, MetodologiaCalculo.class).intValue());
					}
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}
				
				setPageSize(maxPerPage);
				
				return datasource;
			}
		};
	}
	
	public List<MetodologiaCalculo> getMetodologiasCalculoAtivas() {
		return MetodologiaCalculoBO.findAllBySituacao(SituacaoMetodologiaCalculo.ATIVA);
	}

	public DualListModel<SituacaoMetodologiaCalculo> getSituacaoMetodologiaCalculoDualList() {
		return situacaoMetodologiaCalculoDualList;
	}

	public void setSituacaoMetodologiaCalculoDualList(
			DualListModel<SituacaoMetodologiaCalculo> situacaoMetodologiaCalculoDualList) {
		this.situacaoMetodologiaCalculoDualList = situacaoMetodologiaCalculoDualList;
	}

	public List<SituacaoMetodologiaCalculo> getSituacaoMetodologiaCalculoSourceList() {
		return situacaoMetodologiaCalculoSourceList;
	}

	public void setSituacaoMetodologiaCalculoSourceList(
			List<SituacaoMetodologiaCalculo> situacaoMetodologiaCalculoSourceList) {
		this.situacaoMetodologiaCalculoSourceList = situacaoMetodologiaCalculoSourceList;
	}

	public List<SituacaoMetodologiaCalculo> getSituacaoMetodologiaCalculoTargetList() {
		return situacaoMetodologiaCalculoTargetList;
	}

	public void setSituacaoMetodologiaCalculoTargetList(
			List<SituacaoMetodologiaCalculo> situacaoMetodologiaCalculoTargetList) {
		this.situacaoMetodologiaCalculoTargetList = situacaoMetodologiaCalculoTargetList;
	}
}
				