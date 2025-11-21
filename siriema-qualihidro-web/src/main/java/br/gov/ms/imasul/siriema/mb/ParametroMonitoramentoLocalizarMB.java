package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IParametroMonitoramentoBO;
import br.gov.ms.imasul.siriema.bo.IRecipienteAmostraBO;
import br.gov.ms.imasul.siriema.bo.ITipoPreservacaoAmostraBO;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 *
 */
@Named
@ConversationScoped
public class ParametroMonitoramentoLocalizarMB extends BaseMB<ParametroMonitoramento> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Inject
	private ParametroMonitoramentoMB parametroMonitoramentoMB;

	@EJB
	private IParametroMonitoramentoBO parametroMonitoramentoBO;
	@EJB
	private IRecipienteAmostraBO recipienteAmostraBO;
	@EJB
	private ITipoPreservacaoAmostraBO tipoPreservacaoAmostraBO;

	private DualListModel<TipoPreservacaoAmostra> tipoPreservacaoAmostrasDualList = new DualListModel<TipoPreservacaoAmostra>();
	private List<TipoPreservacaoAmostra> tipoPreservacaoAmostraSourceList = new ArrayList<TipoPreservacaoAmostra>();
	private List<TipoPreservacaoAmostra> tipoPreservacaoAmostraTargetList = new ArrayList<TipoPreservacaoAmostra>();

	@SuppressWarnings("unchecked")
	public String viewFilter() {
		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				//Realiza a pesquisa
				if(tipoPreservacaoAmostrasDualList != null && tipoPreservacaoAmostrasDualList.getTarget().size() > 0){
					filters.put("tipoPreservacaoAmostra", tipoPreservacaoAmostrasDualList.getTarget());
				} else {
					filters.remove("tipoPreservacaoAmostra");
				}
				parametroMonitoramentoMB.setList(parametroMonitoramentoBO.findFiltered((Class<ParametroMonitoramento>)getModelInstance().getClass(), filters));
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

	public DualListModel<TipoPreservacaoAmostra> getTipoPreservacaoAmostrasDualList() {
		try {

			tipoPreservacaoAmostraSourceList = tipoPreservacaoAmostraBO.findAll(TipoPreservacaoAmostra.class, "nome");

			tipoPreservacaoAmostraSourceList.removeAll(tipoPreservacaoAmostraTargetList);

			tipoPreservacaoAmostrasDualList.setSource(tipoPreservacaoAmostraSourceList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}

		return tipoPreservacaoAmostrasDualList;
	}

	/**
	 * @param tipoPreservacaoAmostrasDualList the tipoPreservacaoAmostras to set
	 */
	public void setTipoPreservacaoAmostrasDualList(DualListModel<TipoPreservacaoAmostra> tipoPreservacaoAmostrasDualList) {
		this.tipoPreservacaoAmostrasDualList = tipoPreservacaoAmostrasDualList;
	}

	public void onTransferTipoPreservacaoAmostra(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!tipoPreservacaoAmostraTargetList.contains(item)) {
				tipoPreservacaoAmostraTargetList.add((TipoPreservacaoAmostra) item);
			} else {
				tipoPreservacaoAmostraTargetList.remove((TipoPreservacaoAmostra) item);
			}
        }

		tipoPreservacaoAmostrasDualList.setTarget(tipoPreservacaoAmostraTargetList);
    }

	public void clearFilters() {
		filters.clear();
		tipoPreservacaoAmostraTargetList.clear();
		tipoPreservacaoAmostrasDualList.setTarget(tipoPreservacaoAmostraTargetList);
		getTipoPreservacaoAmostrasDualList();
	}
}