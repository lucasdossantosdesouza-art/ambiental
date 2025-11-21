
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IAcaoEducacaoBO;
import br.gov.ms.imasul.siriema.entity.AcaoEducacao;
import br.gov.ms.imasul.siriema.entity.MotivacaoAcao;
import br.gov.ms.imasul.siriema.entity.PublicoAcao;
import br.gov.ms.imasul.siriema.entity.TematicaAcao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 *
 */
@Named
@ConversationScoped
public class AcaoEducacaoLocalizarMB extends BaseMB<AcaoEducacao> {

	private static final long serialVersionUID = 1L;
	
	@Inject
	private AcaoEducacaoMB acaoEducacaoMB;
	
	@Inject
	private SearchPessoaMB searchPessoaMB;
	
	@Inject 
	private PessoaMB pessoaMB;
	
	@EJB
	private IAcaoEducacaoBO acaoEducacaoBO;

	@EJB
	private IBaseBO<MotivacaoAcao> motivacaoBO;

	@EJB
	private IBaseBO<PublicoAcao> publicoAcaoBO;

	@EJB
	private IBaseBO<TematicaAcao> tematicaAcaoBO;
	
	private boolean externo = false;
	
	//Listas de Motivação
	private DualListModel<MotivacaoAcao> motivacaoDualList = null;
	private List<MotivacaoAcao> motivacaoSourceList = new ArrayList<MotivacaoAcao>();
	private List<MotivacaoAcao> motivacaoTargetList = new ArrayList<MotivacaoAcao>();
	
	//Listas de Públic-Alvo
	private DualListModel<PublicoAcao> publicoDualList = null;
	private List<PublicoAcao> publicoSourceList = new ArrayList<PublicoAcao>();
	private List<PublicoAcao> publicoTargetList = new ArrayList<PublicoAcao>();

	//Listas de Temática
	private DualListModel<TematicaAcao> tematicaDualList = null;
	private List<TematicaAcao> tematicaSourceList = new ArrayList<TematicaAcao>();
	private List<TematicaAcao> tematicaTargetList = new ArrayList<TematicaAcao>();

	@SuppressWarnings("unchecked")
	public String viewFilter() {
		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				//Realiza a pesquisa
				if(motivacaoDualList != null && motivacaoDualList.getTarget().size() > 0){
					filters.put("motivacoes", motivacaoDualList.getTarget());
				}
				if(publicoDualList != null && publicoDualList.getTarget().size() > 0){
					filters.put("publicosAlvo", publicoDualList.getTarget());
				}
				if(tematicaDualList != null && tematicaDualList.getTarget().size() > 0){
					filters.put("tematicas", tematicaDualList.getTarget());
				}
				if(searchPessoaMB.getAutoCompleteSelected() != null){
					filters.put("envolvido", searchPessoaMB.getAutoCompleteSelected());
				}
				if(isExterno() == true){
					filters.put("proponente", pessoaMB.getSessionPessoa());
				}
				acaoEducacaoMB.setList(acaoEducacaoBO.findFiltered((Class<AcaoEducacao>)getModelInstance().getClass(), filters));				
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}

	public void clearFilters() {
		if(filters != null){
			filters.clear();
		}
		if(motivacaoDualList != null){
			motivacaoTargetList = new ArrayList<MotivacaoAcao>();
			motivacaoDualList = null;
		}
		if(publicoDualList != null){
			publicoTargetList = new ArrayList<PublicoAcao>();
			publicoDualList = null;
		}
		if(tematicaDualList != null){
			tematicaTargetList = new ArrayList<TematicaAcao>();
			tematicaDualList = null;
		}
		searchPessoaMB.setAutoCompleteSelected(null);
	}
	
	/**
	 * Método para popular a DualList de Motivação
	 */
	private void populateMotivacaoDualList() {
		try {
			motivacaoSourceList = motivacaoBO.findAll(MotivacaoAcao.class, "nome");
			if(this.getModel() != null){
				motivacaoTargetList = acaoEducacaoBO.getMotivacoesAcao(this.getModel());
			}
			motivacaoSourceList.removeAll(motivacaoTargetList);
			motivacaoDualList = new DualListModel<MotivacaoAcao>(motivacaoSourceList, motivacaoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de MotivacaoAcao em AcaoEducacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de MotivacaoAcao em AcaoEducacaoMB");
		}
	}
	
	/**
	 * Método para popular a DualList de Público-Alvo
	 */
	private void populatePublicoDualList() {
		try {
			publicoSourceList = publicoAcaoBO.findAll(PublicoAcao.class, "nome");
			if(this.getModel() != null){
				publicoTargetList = acaoEducacaoBO.getPublicosAcao(this.getModel());
			}
			publicoSourceList.removeAll(publicoTargetList);
			publicoDualList = new DualListModel<PublicoAcao>(publicoSourceList, publicoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de PublicoAcao em AcaoEducacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de PublicoAcao em AcaoEducacaoMB");
		}
	}
	
	/**
	 * Método para popular a DualList de Temática
	 */
	private void populateTematicaDualList() {
		try {
			tematicaSourceList = tematicaAcaoBO.findAll(TematicaAcao.class, "nome");
			if(this.getModel() != null){
				tematicaTargetList = acaoEducacaoBO.getTematicasAcao(this.getModel());
			}
			tematicaSourceList.removeAll(tematicaTargetList);
			tematicaDualList = new DualListModel<TematicaAcao>(tematicaSourceList, tematicaTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de TematicaAcao em AcaoEducacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de TematicaAcao em AcaoEducacaoMB");
		}
	}
	
	/**
	 * @return the motivacaoDualList
	 */
	public DualListModel<MotivacaoAcao> getMotivacaoDualList() {
		if(motivacaoDualList == null){
			this.populateMotivacaoDualList();
		}
		return motivacaoDualList;
	}

	/**
	 * @param motivacaoDualList the motivacaoDualList to set
	 */
	public void setMotivacaoDualList(DualListModel<MotivacaoAcao> motivacaoDualList) {
		this.motivacaoDualList = motivacaoDualList;
	}
	
	/**
	 * @return the publicoDualList
	 */
	public DualListModel<PublicoAcao> getPublicoDualList() {
		if(publicoDualList == null){
			this.populatePublicoDualList();
		}
		return publicoDualList;
	}

	/**
	 * @param publicoDualList the publicoDualList to set
	 */
	public void setPublicoDualList(DualListModel<PublicoAcao> publicoDualList) {
		this.publicoDualList = publicoDualList;
	}

	/**
	 * @return the tematicaDualList
	 */
	public DualListModel<TematicaAcao> getTematicaDualList() {
		if(tematicaDualList == null){
			this.populateTematicaDualList();
		}
		return tematicaDualList;
	}

	/**
	 * @param tematicaDualList the tematicaDualList to set
	 */
	public void setTematicaDualList(DualListModel<TematicaAcao> tematicaDualList) {
		this.tematicaDualList = tematicaDualList;
	}

	public boolean isExterno() {
		return externo;
	}

	public void setExterno(boolean externo) {
		this.externo = externo;
	}
}