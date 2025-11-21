
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IGrupoParametroBO;
import br.gov.ms.imasul.siriema.entity.GrupoParametro;
import br.gov.ms.imasul.siriema.entity.GrupoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class GrupoParametroMB extends BaseMB<GrupoParametro> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IGrupoParametroBO grupoParametroBO;

	/**
	 * Atributos para manipular a DualList de ParametroMonitoramento
	 */
	@EJB IBaseBO<ParametroMonitoramento> parametroMonitoramentoBO;
	private DualListModel<ParametroMonitoramento> parametroMonitoramentoDualList = new DualListModel<ParametroMonitoramento>();
	private List<ParametroMonitoramento> parametroMonitoramentoSourceList = new ArrayList<ParametroMonitoramento>();
	private List<ParametroMonitoramento> parametroMonitoramentoTargetList = new ArrayList<ParametroMonitoramento>();
	private List<GrupoParametroMonitoramento> parametroMonitoramentos = new ArrayList<GrupoParametroMonitoramento>();
	
	@Override
	public List<GrupoParametro> getList() {
		super.orderListBy = "nome";	
		return super.getList();
	}
	
	@Override
	public String viewDetail() {
		parametroMonitoramentos = grupoParametroBO.getGrupoParametroMonitoramentos(model);
		return super.viewDetail();
	}

	/**
	 * Método para popular a DualList de ParametroMonitoramento
	 */
	private void populateParametroMonitoramentoDualList() {
		try {
			parametroMonitoramentoSourceList = parametroMonitoramentoBO.findAll(ParametroMonitoramento.class, "nome");
			if(this.getModel() != null){
				parametroMonitoramentoTargetList = grupoParametroBO.getParametroMonitoramentos(this.getModel());
			}
			parametroMonitoramentoSourceList.removeAll(parametroMonitoramentoTargetList);
			parametroMonitoramentoDualList = new DualListModel<ParametroMonitoramento>(parametroMonitoramentoSourceList, parametroMonitoramentoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de ParametroMonitoramento em grupoParametroMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de ParametroMonitoramento em grupoParametroMB");
		}
	}
	
	/**
	 * 
	 */
	public DualListModel<ParametroMonitoramento> getParametroMonitoramentoDualList() {
		return parametroMonitoramentoDualList;
	}
	
	/**
	 * 
	 */
	public void setParametroMonitoramentoDualList(DualListModel<ParametroMonitoramento> parametroMonitoramentoDualList) {
		this.parametroMonitoramentoDualList = parametroMonitoramentoDualList;
	}

	@Override
	public String viewNew() {
		beginConversation();
		populateParametroMonitoramentoDualList();
		return super.viewNew();
	}

	@Override
	public String viewEdit() {
		beginConversation();
		populateParametroMonitoramentoDualList();
		return super.viewEdit();
	}
	
	@Override
	public String save() {
		try {
			handleUpload();
			grupoParametroBO.save(model,parametroMonitoramentoDualList.getTarget());
			return viewDefaultRedirect();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}

	}
	
	public List<GrupoParametroMonitoramento> getParametroMonitoramentos() {
		return parametroMonitoramentos;
	}

	public void setParametroMonitoramentos(
			List<GrupoParametroMonitoramento> parametroMonitoramentos) {
		this.parametroMonitoramentos = parametroMonitoramentos;
	}
	
	public String viewLocalizar() {
		beginConversation();
		return "localizar?faces-redirect=true";
	}
	

}
				