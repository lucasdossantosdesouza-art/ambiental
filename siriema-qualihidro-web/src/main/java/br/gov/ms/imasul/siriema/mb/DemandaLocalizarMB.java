
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IDemandaBO;
import br.gov.ms.imasul.siriema.bo.IGrupoParametroBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IPontoMonitoramentoBO;
import br.gov.ms.imasul.siriema.entity.Demanda;
import br.gov.ms.imasul.siriema.entity.GrupoParametro;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.FiltersUtil;

/**
 *
 */
@Named
@ConversationScoped
public class DemandaLocalizarMB extends BaseMB<Demanda> {

	private static final long serialVersionUID = 1L;
	
	@Inject
	private DemandaMB demandaMB;

	@EJB
	private IPessoaBO pessoaBO;
	@EJB
	private IGrupoParametroBO grupoParametroBO;
	@EJB
	private IDemandaBO demandaBO;
	@EJB
	private IPontoMonitoramentoBO pontoMonitoramentoBO;

	private DualListModel<PontoMonitoramento> pontoMonitoramentosDualList = new DualListModel<PontoMonitoramento>();
	
	private DualListModel<GrupoParametro> grupoParametrosDualList = new DualListModel<GrupoParametro>();
	
	private List<PontoMonitoramento> pontoMonitoramentoSourceList = new ArrayList<PontoMonitoramento>();

	private List<PontoMonitoramento> pontoMonitoramentoTargetList = new ArrayList<PontoMonitoramento>();

	private List<GrupoParametro> grupoParametroSourceList = new ArrayList<GrupoParametro>();
	
	private List<GrupoParametro> grupoParametroTargetList = new ArrayList<GrupoParametro>();
	
	private String tipoPessoa;
	
	protected Map<String, Object> filtersPontoMonitoramento = new HashMap<String, Object>();
	
	public Map<String, Object> getFiltersPontoMonitoramento() {
		return filtersPontoMonitoramento;
	}

	public void setFiltersPontoMonitoramento(Map<String, Object> filtersPontoMonitoramento) {
		this.filtersPontoMonitoramento = filtersPontoMonitoramento;
	}

	public String getTipoPessoa() {
		return tipoPessoa;
	}

	public void setTipoPessoa(String tipoPessoa) {
		this.tipoPessoa = tipoPessoa;
	}

	@PostConstruct
	private void init() {
		try {
			pontoMonitoramentosDualList.setSource(pontoMonitoramentoBO.findAllCustom());
			pontoMonitoramentosDualList.setTarget(new ArrayList<PontoMonitoramento>());
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	@SuppressWarnings("unchecked")
	public String viewFilter() {

		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				//Realiza a pesquisa
				if(grupoParametrosDualList != null && grupoParametrosDualList.getTarget().size() > 0){
					filters.put("grupoParametros", grupoParametrosDualList.getTarget());
				} else {
					filters.remove("grupoParametros");
				}
				if(pontoMonitoramentosDualList != null && pontoMonitoramentosDualList.getTarget().size() > 0){
					filters.put("pontoMonitoramento", pontoMonitoramentosDualList.getTarget());
				} else {
					filters.remove("pontoMonitoramento");
				}
				if(tipoPessoa != null){
					filters.put("tipoPessoa", tipoPessoa);
				}
				demandaMB.setList(demandaBO.findFiltered((Class<Demanda>)getModelInstance().getClass(), filters));
				if(FacesUtil.getFacesContext().getMessageList().size() != 0)
					return null;
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}

	public DualListModel<GrupoParametro> getGrupoParametrosDualList() {
		try {
			grupoParametroSourceList = grupoParametroBO.findAll(GrupoParametro.class, "nome");

			grupoParametroSourceList.removeAll(grupoParametroTargetList);

			grupoParametrosDualList.setSource(grupoParametroSourceList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}

		return grupoParametrosDualList;
	}

	public void setGrupoParametrosDualList(DualListModel<GrupoParametro> grupoParametrosDualList) {
		this.grupoParametrosDualList = grupoParametrosDualList;
	}
	
	public void onTransferGrupoParametro(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!grupoParametroTargetList.contains(item)) {
				grupoParametroTargetList.add((GrupoParametro) item);
			} else {
				grupoParametroTargetList.remove((GrupoParametro) item);
			}
        }

		grupoParametrosDualList.setTarget(grupoParametroTargetList);
    }

	/**
	 * @return the pontoMonitoramentos
	 */
	public DualListModel<PontoMonitoramento> getPontoMonitoramentosDualList() {
		return pontoMonitoramentosDualList;
	}

	public void setPontoMonitoramentosDualList(
			DualListModel<PontoMonitoramento> pontoMonitoramentosDualList) {
		this.pontoMonitoramentosDualList = pontoMonitoramentosDualList;
	}
	
	public void onTransferPontoMonitoramento(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!pontoMonitoramentoTargetList.contains(item)) {
				pontoMonitoramentoTargetList.add((PontoMonitoramento) item);
			} else {
				pontoMonitoramentoTargetList.remove((PontoMonitoramento) item);
			}
        }

		pontoMonitoramentosDualList.setTarget(pontoMonitoramentoTargetList);
    }

	public void clearFilters() {
		filters.clear();
		filtersPontoMonitoramento.clear();
		grupoParametroTargetList.clear();
		grupoParametrosDualList.setTarget(grupoParametroTargetList);
		getGrupoParametrosDualList();
		pontoMonitoramentoTargetList.clear();
		pontoMonitoramentosDualList.setTarget(pontoMonitoramentoTargetList);
		getPontoMonitoramentosDualList();
	}

	public void clearPontoMonitoramentos() {
		filtersPontoMonitoramento.clear();
		getPontoMonitoramentosDualList();
	}


	public List<PontoMonitoramento> getPontoMonitoramentoSourceList() {
		return pontoMonitoramentoSourceList;
	}


	public void setPontoMonitoramentoSourceList(
			List<PontoMonitoramento> pontoMonitoramentoSourceList) {
		this.pontoMonitoramentoSourceList = pontoMonitoramentoSourceList;
	}


	public List<PontoMonitoramento> getPontoMonitoramentoTargetList() {
		return pontoMonitoramentoTargetList;
	}


	public void setPontoMonitoramentoTargetList(
			List<PontoMonitoramento> pontoMonitoramentoTargetList) {
		this.pontoMonitoramentoTargetList = pontoMonitoramentoTargetList;
	}
}