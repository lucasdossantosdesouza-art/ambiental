package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IGrupoParametroBO;
import br.gov.ms.imasul.siriema.bo.IParametroMonitoramentoBO;
import br.gov.ms.imasul.siriema.entity.GrupoParametro;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class GrupoParametroLocalizarMB extends BaseMB<GrupoParametro> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private GrupoParametroMB grupoParametroMB;
	
	@EJB
	private IParametroMonitoramentoBO parametroMonitoramentoBO;
	
	@EJB
	private IGrupoParametroBO grupoParametroBO;
	
	private DualListModel<ParametroMonitoramento> parametroMonitoramentosDualList = new DualListModel<ParametroMonitoramento>();
	
	private List<ParametroMonitoramento> parametroMonitoramentoSourceList = new ArrayList<ParametroMonitoramento>();
	private List<ParametroMonitoramento> parametroMonitoramentoTargetList = new ArrayList<ParametroMonitoramento>();


	@SuppressWarnings("unchecked")
	public String viewFilter() {
		if (!filters.isEmpty()) {
			try {
				if(parametroMonitoramentosDualList != null && parametroMonitoramentosDualList.getTarget().size() > 0){
					filters.put("parametroMonitoramento", parametroMonitoramentosDualList.getTarget());
				} else {
					filters.remove("parametroMonitoramento");
				}
				grupoParametroMB.setList(grupoParametroBO.findFiltered((Class<GrupoParametro>)getModelInstance().getClass(), filters));
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}

	public DualListModel<ParametroMonitoramento> getParametroMonitoramentosDualList() {
		try {
			
			parametroMonitoramentoSourceList = parametroMonitoramentoBO.findAll(ParametroMonitoramento.class);
			
			parametroMonitoramentoSourceList.removeAll(parametroMonitoramentoTargetList);
			
			parametroMonitoramentosDualList.setSource(parametroMonitoramentoSourceList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		
		return parametroMonitoramentosDualList;
	}

	public void setParametroMonitoramentosDualList(
			DualListModel<ParametroMonitoramento> parametroMonitoramentos) {
		this.parametroMonitoramentosDualList = parametroMonitoramentos;
	}
	
	public void onTransfer(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!parametroMonitoramentoTargetList.contains(item)) {
				parametroMonitoramentoTargetList.add((ParametroMonitoramento) item);
			} else {
				parametroMonitoramentoTargetList.remove((ParametroMonitoramento) item);
			}
        }

		parametroMonitoramentosDualList.setTarget(parametroMonitoramentoTargetList);
    }
	
	public void clearFilters() {
		filters.clear();
		parametroMonitoramentoTargetList.clear();
		parametroMonitoramentosDualList.setTarget(parametroMonitoramentoTargetList);
		getParametroMonitoramentosDualList();
	}
	
}  
