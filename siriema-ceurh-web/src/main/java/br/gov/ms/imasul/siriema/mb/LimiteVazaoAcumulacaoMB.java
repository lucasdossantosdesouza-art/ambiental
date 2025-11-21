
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

import br.gov.ms.imasul.siriema.bo.ILimiteVazaoAcumulacaoBO;
import br.gov.ms.imasul.siriema.domain.FormaCaptacao;
import br.gov.ms.imasul.siriema.entity.LimiteVazaoAcumulacao;
import br.gov.ms.imasul.siriema.entity.LimiteVazaoAcumulacaoFormaCaptacao;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;

/**
 * 
 */
@Named
@ConversationScoped
public class LimiteVazaoAcumulacaoMB extends BaseMB<LimiteVazaoAcumulacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB ILimiteVazaoAcumulacaoBO limiteVazaoAcumulacaoBO;
	
	/**
	 * Atributos para manipular a DualList de FormaCaptacao
	 */
	private DualListModel<FormaCaptacao> formaCaptacaoDualList = new DualListModel<FormaCaptacao>();
	private List<FormaCaptacao> formaCaptacaoSourceList = new ArrayList<FormaCaptacao>();
	private List<FormaCaptacao> formaCaptacaoTargetList = new ArrayList<FormaCaptacao>();

	@Override
	public String save(Boolean endConversation) {
		// Validações baseadas no tipo de ponto de interferência
		try {
			List<LimiteVazaoAcumulacaoFormaCaptacao> listParaSalvar = new ArrayList<>();
			switch (model.getTipoPontoInterferencia()) {
				case CAPTACAOSUBTERRANEA:
					listParaSalvar = extractFormaCaptacaoDualList(formaCaptacaoDualList);
					limiteVazaoAcumulacaoBO.validacaoTipoCaptacaoSubterranea(model);
				break;	
	
				case CAPTACAOSUPERFICIAL:
					listParaSalvar = extractFormaCaptacaoDualList(formaCaptacaoDualList);
					limiteVazaoAcumulacaoBO.validacaoTipoCaptacaoSuperficial(model);
				break;

				case LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES:
					limiteVazaoAcumulacaoBO.validacaoTipoLancamento(model);
				break;
					
				case BARRAMENTO:
					limiteVazaoAcumulacaoBO.validacaoTipoBarramento(model);
				break;
					
				default:
					break;
			}
			
			limiteVazaoAcumulacaoBO.save(model, listParaSalvar);
//			model = limiteVazaoAcumulacaoBO.save(model);
			if (!getConversation().isTransient() && endConversation) {
				getConversation().end();
			}
			
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		} catch (NullPointerException e) {
			facesUtil.addErrorMessage(null, "Objeto nulo."+e.getMessage());
			return null;
		}
		return viewDefaultRedirect();
	}

	@Override
	public String viewNew() {
		super.viewNew();
		beginConversation();
		populateFormaCaptacaoDualList();
		return "new?faces-redirect=true";
	}
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			populateFormaCaptacaoDualList();
			return super.viewEdit();
		}
	}
			
	/**
	 * Método para popular a DualList de FormaCaptacao
	 */
	private void populateFormaCaptacaoDualList() {
		try {
			formaCaptacaoSourceList.addAll(EnumSet.allOf(FormaCaptacao.class));
			formaCaptacaoTargetList = limiteVazaoAcumulacaoBO.getFormaCaptacoes(this.model);
			formaCaptacaoSourceList.removeAll(formaCaptacaoTargetList);
			formaCaptacaoDualList = new DualListModel<FormaCaptacao>(formaCaptacaoSourceList, formaCaptacaoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(LimiteVazaoAcumulacao.class, limiteVazaoAcumulacaoBO, filters);
		}
	}
	
	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<LimiteVazaoAcumulacao>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<LimiteVazaoAcumulacao> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filterss) {
				try {
					datasource = limiteVazaoAcumulacaoBO.findFiltered(LimiteVazaoAcumulacao.class, startingAt, maxPerPage, filters, getSortOrder(sortOrder), sortField);
					
					if (getRowCount() == 0) {
						setRowCount(limiteVazaoAcumulacaoBO.getRowCountFiltered(filters, LimiteVazaoAcumulacao.class).intValue());
					}
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}
				
				setPageSize(maxPerPage);
				
				return datasource;
			}
		};
	}
	
	/**
	 * Método para extrair List de LimiteVazaoAcumulacaoFormaCaptacao da DualList de FormaCaptacao
	 */	
	private List<LimiteVazaoAcumulacaoFormaCaptacao> extractFormaCaptacaoDualList(DualListModel<FormaCaptacao> dualList) {
		List<LimiteVazaoAcumulacaoFormaCaptacao> list = new ArrayList<LimiteVazaoAcumulacaoFormaCaptacao>();
		for (FormaCaptacao reference : dualList.getTarget()) {
			LimiteVazaoAcumulacaoFormaCaptacao item = new LimiteVazaoAcumulacaoFormaCaptacao();
			item.setFormaCaptacao(reference);
			item.setLimiteVazaoAcumulacao(model);
			list.add(item);
		}
		return list;
	}
	
	public DualListModel<FormaCaptacao> getFormaCaptacaoDualList() {
		return formaCaptacaoDualList;
	}
	
	public void setFormaCaptacaoDualList(DualListModel<FormaCaptacao> formaCaptacaoDualList) {
		this.formaCaptacaoDualList = formaCaptacaoDualList;
	}

	public List<FormaCaptacao> getFormaCaptacaoSourceList() {
		return formaCaptacaoSourceList;
	}

	public void setFormaCaptacaoSourceList(
			List<FormaCaptacao> formaCaptacaoSourceList) {
		this.formaCaptacaoSourceList = formaCaptacaoSourceList;
	}

	public List<FormaCaptacao> getFormaCaptacaoTargetList() {
		return formaCaptacaoTargetList;
	}

	public void setFormaCaptacaoTargetList(
			List<FormaCaptacao> formaCaptacaoTargetList) {
		this.formaCaptacaoTargetList = formaCaptacaoTargetList;
	}
}
				