package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import org.primefaces.event.TabChangeEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IAmostraBO;
import br.gov.ms.imasul.siriema.bo.IColetaBO;
import br.gov.ms.imasul.siriema.bo.IColetaParametroMonitoramentoBO;
import br.gov.ms.imasul.siriema.bo.IPlanoMonitoramentoBO;
import br.gov.ms.imasul.siriema.entity.Amostra;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Matriz;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class AmostraMB extends BaseMB<Amostra> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String TAB_DADOS = "dadosAmostraTab";
	private static final String TAB_PARAMETROS = "parametrosAmostraTab";
	
	@EJB IAmostraBO amostraBO;
	
	@EJB IPlanoMonitoramentoBO planoMonitoramentoBO;

	@EJB IColetaBO coletaBO;
	
	private Coleta coleta = new Coleta();

	private Boolean possuiReplicas = false;
	
	/**
	 * Atributos para manipular a DualList de ColetaParametroMonitoramento
	 */
	@EJB IColetaParametroMonitoramentoBO coletaParametroMonitoramentoBO;
	
	private DualListModel<ColetaParametroMonitoramento> coletaParametroMonitoramentoDualList = new DualListModel<ColetaParametroMonitoramento>();
	
	private List<ColetaParametroMonitoramento> coletaParametroMonitoramentoSourceList = new ArrayList<ColetaParametroMonitoramento>();
	
	private List<ColetaParametroMonitoramento> coletaParametroMonitoramentoTargetList = new ArrayList<ColetaParametroMonitoramento>();
	
	/**
	 * @return the coleta
	 */
	public Coleta getColeta() {
		return coleta;
	}

	/**
	 * @param coleta the coleta to set
	 */
	public void setColeta(Coleta coleta) {
		this.coleta = coleta;
	}

	public Boolean getPossuiReplicas() {
		return possuiReplicas;
	}

	public void setPossuiReplicas(Boolean possuiReplicas) {
		this.possuiReplicas = possuiReplicas;
	}
	
	/**
	 * @return the parametroMonitoramentoDualList
	 */
	public DualListModel<ColetaParametroMonitoramento> getColetaParametroMonitoramentoDualList() {
		return coletaParametroMonitoramentoDualList;
	}

	/**
	 * @param coletaParametroMonitoramentoDualList the coletaParametroMonitoramentoDualList to set
	 */
	public void setColetaParametroMonitoramentoDualList(
			DualListModel<ColetaParametroMonitoramento> coletaParametroMonitoramentoDualList) {
		this.coletaParametroMonitoramentoDualList = coletaParametroMonitoramentoDualList;
	}

	/**
	 * @return the coletaParametroMonitoramentoSourceList
	 */
	public List<ColetaParametroMonitoramento> getColetaParametroMonitoramentoSourceList() {
		return coletaParametroMonitoramentoSourceList;
	}

	/**
	 * @param coletaParametroMonitoramentoSourceList the coletaParametroMonitoramentoSourceList to set
	 */
	public void setColetaParametroMonitoramentoSourceList(
			List<ColetaParametroMonitoramento> coletaParametroMonitoramentoSourceList) {
		this.coletaParametroMonitoramentoSourceList = coletaParametroMonitoramentoSourceList;
	}

	/**
	 * @return the coletaParametroMonitoramentoTargetList
	 */
	public List<ColetaParametroMonitoramento> getColetaParametroMonitoramentoTargetList() {
		return coletaParametroMonitoramentoTargetList;
	}

	/**
	 * @param coletaParametroMonitoramentoTargetList the coletaParametroMonitoramentoTargetList to set
	 */
	public void setColetaParametroMonitoramentoTargetList(
			List<ColetaParametroMonitoramento> coletaParametroMonitoramentoTargetList) {
		this.coletaParametroMonitoramentoTargetList = coletaParametroMonitoramentoTargetList;
	}
	
	/**
	 * Método para popular a DualList de ColetaParametroMonitoramento
	 */
	private void populateColetaParametroMonitoramentoDualList() {
		try {
			if (this.getModel() != null) {
				coletaParametroMonitoramentoSourceList = coletaParametroMonitoramentoBO
						.findFilteredColetaParametroMonitoramento(
								this.coleta,
								this.model.getMatriz(),
								this.model.getRecipiente(),
								this.model.getTipoPreservacao());
				coletaParametroMonitoramentoTargetList = planoMonitoramentoBO.getAllColetasParametroMonitoramentoByAmostra(model);
				removeColetaParametroMonitoramentoAmostras(coletaParametroMonitoramentoSourceList, coletaParametroMonitoramentoTargetList);
			}
			coletaParametroMonitoramentoDualList = new DualListModel<ColetaParametroMonitoramento>(coletaParametroMonitoramentoSourceList, coletaParametroMonitoramentoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de ColetaParametroMonitoramento em amostraMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de ColetaParametroMonitoramento em amostraMB");
		}
	}

	/**
	 * Remove da seleção apenas os parametros atualmente associados a uma amostra
	 */
	private void removeColetaParametroMonitoramentoAmostras(List<ColetaParametroMonitoramento> source, List<ColetaParametroMonitoramento> target) {
		List<Amostra> amostrasColeta = coletaBO.getAmostras(coleta);
		for (Amostra a : amostrasColeta) {
			List<ColetaParametroMonitoramento> list = coletaParametroMonitoramentoBO.findAllByAmostra(a);
			if (a.equals(model)) {
				list.retainAll(target);
			}
			source.removeAll(list);
		}
		source.removeAll(target);
	}
	
	/**
	 * Método para filtrar a SourceList de ColetaParametroMonitoramento
	 */
	private void filterColetaParametroMonitoramentoSourceList() {
		try {
			if (coleta != null && coleta.isPersistent()) {
				coletaParametroMonitoramentoSourceList = coletaParametroMonitoramentoBO
						.findFilteredColetaParametroMonitoramento(
								this.coleta,
								this.model.getMatriz(),
								this.model.getRecipiente(),
								this.model.getTipoPreservacao());
				coletaParametroMonitoramentoTargetList = coletaParametroMonitoramentoDualList.getTarget();
				removeColetaParametroMonitoramentoAmostras(coletaParametroMonitoramentoSourceList, coletaParametroMonitoramentoTargetList);
				coletaParametroMonitoramentoDualList.setSource(coletaParametroMonitoramentoSourceList);
			} else {
				this.facesUtil.addWarningMessage("dialogAmostraMessages", "Não foi possível definir a coleta esta amostra.");
				return;
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de ColetaParametroMonitoramento em amostraMB");
		}
	}
	
	public void viewEditDialog(Amostra amostra) {
		if (amostra != null) {
			this.model = amostra;
			populateColetaParametroMonitoramentoDualList();
			if (this.model.getQuantidadeReplicas() != null) {
				this.possuiReplicas = true;
			}
		} else {
			this.facesUtil.addWarningMessage("dialogAmostraMessages", "Não foi possível definir a amostra para edição.");
			return;
		}
	}
	
	public void viewNewDialog() {
		if (coleta != null && coleta.isPersistent()) {
			this.possuiReplicas = false;
			this.model = new Amostra(coleta);
			populateColetaParametroMonitoramentoDualList();
			if (coletaParametroMonitoramentoDualList.getSource().isEmpty()) {
				this.facesUtil.addWarningMessage("dialogAmostraMessages", "Não existe Parâmetro de Monitoramento disponível para criação desta Amostra.");
				return;
			}
		} else {
			this.facesUtil.addWarningMessage("dialogAmostraMessages", "Não foi possível definir a coleta para esta amostra.");
			return;
		}
	}
	
	@Override
	public String save() {
		try {
			validacaoUtil
				.assertRequired(model.getMatriz(), "Matriz - Preenchimento obrigatório.", "dialogAmostraMessages")
				.assertRequired(model.getRecipiente(), "Recipiente - Preenchimento obrigatório.", "dialogAmostraMessages")
				.assertRequired(model.getTipoPreservacao(), "Tipo de Preservação - Preenchimento obrigatório.", "dialogAmostraMessages")
				.assertRequired(model.getCapacidadeTotal(), "Capacidade Total - Preenchimento obrigatório.", "dialogAmostraMessages")
				.assertRequired(model.getUnidade(), "Unidade de Medida - Preenchimento obrigatório.", "dialogAmostraMessages")
				.assertRequired(model.getTipoAmostra(), "Tipo de Amostra - Preenchimento obrigatório.", "dialogAmostraMessages")
				.assertRequired(model.getLaboratorioDestino(), "Laboratório de Destino - Preenchimento obrigatório.", "dialogAmostraMessages")
				.assertRequired(coletaParametroMonitoramentoDualList.getTarget(), "Parâmetros Monitoramento - Preenchimento obrigatório.", "dialogAmostraMessages");
			
			if (!validacaoUtil.isValid()){ return null; }
			
			amostraBO.validateListColetaParametroMonitoramentoSelected(model, coletaParametroMonitoramentoDualList.getTarget());
			
			if (!this.possuiReplicas) {
				model.setQuantidadeReplicas(null);
			}
			
			this.model = amostraBO.save(this.model);
			amostraBO.linkAmostraColetaParametroMonitoramento(model, coletaParametroMonitoramentoDualList.getTarget());
			amostraBO.removeLinkAmostraColetaParametroMonitoramento(coletaParametroMonitoramentoDualList.getSource());
			
		} catch (SGIException e) {
			facesUtil.addMessage("dialogAmostraMessages", e, System.getProperty("line.separator"));
			return null;
		}
		return null;
	}
	
	public String savePontosNaoDefinidos() {
		try {

			List<Coleta> coletas = planoMonitoramentoBO.getColetas(this.coleta.getPlanoMonitoramento());
			// A partir da coleta setada pela ação do botão salvar de amostras, é feita uma busca de todas as coletas do plano de monitoramento.
			for (Coleta coleta : coletas) {
				// A cada coleta do Plano, é persistido o model com o Id = null para ser criada uma amostra. 
				this.model.setId(null);
				amostraBO.save(this.model);
				
				List<ParametroMonitoramento> parametros = new ArrayList<ParametroMonitoramento>();
				Matriz matriz = coletaParametroMonitoramentoDualList.getTarget().get(0).getMatriz();
				for (ColetaParametroMonitoramento coletasParametros : coletaParametroMonitoramentoDualList.getTarget()) {
					parametros.add(coletasParametros.getParametroMonitoramento());
				}
				
				List<ColetaParametroMonitoramento> coletaParametroTargetListPontosNaoDefinidos = 
						amostraBO.getAllColetasParamentroMonitoramentoByParametrosMatriz(coleta, parametros, matriz);
				
				List<ParametroMonitoramento> parametrosRemove = new ArrayList<ParametroMonitoramento>();
				for (ColetaParametroMonitoramento coletasParametros : coletaParametroMonitoramentoDualList.getSource()) {
					parametrosRemove.add(coletasParametros.getParametroMonitoramento());
				}
				
				List<ColetaParametroMonitoramento> coletaParametroSourceListPontosNaoDefinidos = 
						amostraBO.getAllColetasParamentroMonitoramentoByParametrosMatriz(coleta, parametrosRemove, matriz);
				
				saveColetaParametroMonitoramentoAmostraPontosNaoDefinidos(this.model, coletaParametroTargetListPontosNaoDefinidos, coletaParametroSourceListPontosNaoDefinidos);
			}
			
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return null;
	}
	
	public void saveColetaParametroMonitoramentoAmostraPontosNaoDefinidos(Amostra amostra, 
			List<ColetaParametroMonitoramento> coletaParametroTargetListPontosNaoDefinidos,
			List<ColetaParametroMonitoramento> coletaParametroSourceListPontosNaoDefinidos) {
		try {
			amostraBO.linkAmostraColetaParametroMonitoramento(amostra, coletaParametroTargetListPontosNaoDefinidos);
			amostraBO.removeLinkAmostraColetaParametroMonitoramento(coletaParametroSourceListPontosNaoDefinidos);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}
	
	public void onTabChange(TabChangeEvent event) {
		if (event.getTab().getId().equals(TAB_PARAMETROS)) {
			filterColetaParametroMonitoramentoSourceList();
		}
	}
	
	public void deleteAmostra() {
		model = amostraBO.findById(Amostra.class,  model.getId());
		
		List<ColetaParametroMonitoramento> coletasParametroMonitoramento = planoMonitoramentoBO.getAllColetasParametroMonitoramentoByAmostra(model);
		amostraBO.removeLinkAmostraColetaParametroMonitoramento(coletasParametroMonitoramento);
		amostraBO.delete(model);
	}

	public String getTabDados() {
		return TAB_DADOS;
	}

	public String getTabParametros() {
		return TAB_PARAMETROS;
	}
}
				