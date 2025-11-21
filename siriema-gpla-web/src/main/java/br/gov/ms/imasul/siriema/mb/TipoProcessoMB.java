package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.ITipoProcessoBO;
import br.gov.ms.imasul.siriema.entity.BlocoDetalhamento;
import br.gov.ms.imasul.siriema.entity.CondicionanteGeral;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.ProcessoEmpreendimentoDetalhamento;
import br.gov.ms.imasul.siriema.entity.ReferenciaLegal;
import br.gov.ms.imasul.siriema.entity.Relatorio;
import br.gov.ms.imasul.siriema.entity.TipoEmpreendimento;
import br.gov.ms.imasul.siriema.entity.TipoProcesso;
import br.gov.ms.imasul.siriema.entity.TipoProcessoDocumento;
import br.gov.ms.imasul.siriema.entity.TipoProcessoReferenciaLegal;
import br.gov.ms.imasul.siriema.entity.TipoProcessoReport;
import br.gov.ms.imasul.siriema.entity.TipoProcessoTipoEmpreendimento;
import br.gov.ms.imasul.siriema.entity.TipoProcessoTipoEmpreendimentoCondicionanteGeral;
import br.gov.ms.imasul.siriema.entity.TipoProcessoTipoEmpreendimentoDocumento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author dmota
 *
 */
@Named
@ConversationScoped
public class TipoProcessoMB extends BaseMB<TipoProcesso> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB ITipoProcessoBO tipoProcessoBO;
	
	private TipoEmpreendimento tipoEmpreendimento;
	private TipoProcessoTipoEmpreendimento selectedTipoProcessoTipoEmpreendimento;
	private List<TipoProcessoTipoEmpreendimento> listTipoProcessoTipoEmpreendimento =  new ArrayList<TipoProcessoTipoEmpreendimento>();
	
	private CondicionanteGeral condicionanteGeral;
	private BlocoDetalhamento blocoDetalhamento;
	private Integer prazoValidadeLicenca;
	private Relatorio relatorio; 
		
	/**
	 * Atributos para manipular a DualList de Documento
	 */
	@EJB IBaseBO<Documento> documentoBO;
	private DualListModel<Documento> documentoDualList = new DualListModel<Documento>();
	private List<Documento> documentoSourceList = new ArrayList<Documento>();
	private List<Documento> documentoTargetList = new ArrayList<Documento>();
	
	/**
	 * Atributos para manipular a DualList de Report
	 */
	@EJB IBaseBO<Relatorio> reportBO;
	private DualListModel<Relatorio> reportDualList = new DualListModel<Relatorio>();
	private List<Relatorio> reportSourceList = new ArrayList<Relatorio>();
	private List<Relatorio> reportTargetList = new ArrayList<Relatorio>();
			
	/**
	 * Atributos para manipular a DualList de ReferenciaLegal
	 */
	@EJB IBaseBO<ReferenciaLegal> referenciaLegalBO;
	private DualListModel<ReferenciaLegal> referenciaLegalDualList = new DualListModel<ReferenciaLegal>();
	private List<ReferenciaLegal> referenciaLegalSourceList = new ArrayList<ReferenciaLegal>();
	private List<ReferenciaLegal> referenciaLegalTargetList = new ArrayList<ReferenciaLegal>();
	
	/**
	 * Atributos para manipular a DualList de Documentos do Tipo de Empreendimento
	 */
	private DualListModel<Documento> documentoTipoEmpreendimentoDualList = new DualListModel<Documento>();
	private List<Documento> documentoTipoEmpreendimentoSourceList = new ArrayList<Documento>();
	private List<Documento> documentoTipoEmpreendimentoTargetList = new ArrayList<Documento>();
	
	public TipoProcessoMB() {
		this.orderListBy = "nome";
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		String retorno = super.viewNew();
		populateReferenciaLegalDualList();
		populateReportDualList();
		populateDocumentoDualList();
		
		return retorno;
	}
	
	@Override
	public String viewEdit() {
		setupModel();
		return super.viewEdit();
	}
	

	@Override
	public String viewDetail(){
		setupModel();
		return super.viewDetail();
	}
	
	public List<Documento> getDocumentoTargetList() {
		return documentoTargetList;
	}

	public void setDocumentoTargetList(List<Documento> documentoTargetList) {
		this.documentoTargetList = documentoTargetList;
	}

	public List<Relatorio> getReportTargetList() {
		return reportTargetList;
	}

	public void setReportTargetList(List<Relatorio> reportTargetList) {
		this.reportTargetList = reportTargetList;
	}

	private void setupModel() {
		populateDocumentoDualList();
		populateReferenciaLegalDualList();
		populateReportDualList();
		listTipoProcessoTipoEmpreendimento = model.getTipoProcessoTipoEmpreendimentos();
	}

	/**
	 * Método para popular a DualList de Documento
	 */
	private void populateDocumentoDualList() {
		try {
			documentoSourceList = documentoBO.findAll(Documento.class, "nome");
			if(this.getModel() != null){
				documentoTargetList = tipoProcessoBO.getDocumentos(this.getModel());
			}
			documentoSourceList.removeAll(documentoTargetList);
			documentoDualList = new DualListModel<Documento>(documentoSourceList, documentoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Documento em tipoProcessoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Documento em tipoProcessoMB");
		}
	}
	
	/**
	 * Método para extrair List de TipoProcessoDocumento da DualList de Documento
	 */	
	private List<TipoProcessoDocumento> extractDocumentoDualList(DualListModel<Documento> dualList) {
		List<TipoProcessoDocumento> list = new ArrayList<TipoProcessoDocumento>();
		for (Documento reference : dualList.getTarget()) {
			TipoProcessoDocumento item = new TipoProcessoDocumento();
			item.setDocumento(reference);
			item.setTipoProcesso(model);
			list.add(item);
		}
		return list;
	}
	
	/**
	 * 
	 */
	public DualListModel<Documento> getDocumentoDualList() {
		return documentoDualList;
	}
	
	/**
	 * 
	 */
	public void setDocumentoDualList(DualListModel<Documento> documentoDualList) {
		this.documentoDualList = documentoDualList;
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#save()
	 */
	@Override
	public String save() {
		
		try {
			tipoProcessoBO.save(model, 
								extractReportDualList(reportDualList), 
								extractReferenciaLegalDualList(referenciaLegalDualList),
								extractDocumentoDualList(documentoDualList),
								listTipoProcessoTipoEmpreendimento);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	/**
	 * Método para popular a DualList de Report
	 */
	private void populateReportDualList() {
		try {
			reportSourceList = reportBO.findAll(Relatorio.class, "name");
			if(this.getModel() != null){
				reportTargetList = tipoProcessoBO.getReports(this.getModel());
			}
			reportSourceList.removeAll(reportTargetList);
			reportDualList = new DualListModel<Relatorio>(reportSourceList, reportTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Report em tipoProcessoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Report em tipoProcessoMB");
		}
	}
	
	/**
	 * Método para extrair List de TipoProcessoReport da DualList de Report
	 */	
	private List<TipoProcessoReport> extractReportDualList(DualListModel<Relatorio> dualList) {
		List<TipoProcessoReport> list = new ArrayList<TipoProcessoReport>();
		for (Relatorio reference : dualList.getTarget()) {
			TipoProcessoReport item = new TipoProcessoReport();
			item.setReport(reference);
			item.setTipoProcesso(model);
			list.add(item);
		}
		return list;
	}
	
	/**
	 * 
	 */
	public DualListModel<Relatorio> getReportDualList() {
		return reportDualList;
	}
	
	/**
	 * 
	 */
	public void setReportDualList(DualListModel<Relatorio> reportDualList) {
		this.reportDualList = reportDualList;
	}
			
	/**
	 * Método para popular a DualList de ReferenciaLegal
	 */
	private void populateReferenciaLegalDualList() {
		try {
			referenciaLegalSourceList = referenciaLegalBO.findAll(ReferenciaLegal.class, "nome");
			if(this.getModel() != null){
				referenciaLegalTargetList = tipoProcessoBO.getReferenciaLegais(this.getModel());
			}
			referenciaLegalSourceList.removeAll(referenciaLegalTargetList);
			referenciaLegalDualList = new DualListModel<ReferenciaLegal>(referenciaLegalSourceList, referenciaLegalTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de ReferenciaLegal em tipoProcessoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de ReferenciaLegal em tipoProcessoMB");
		}
	}
	
	/**
	 * Método para extrair List de TipoProcessoReferenciaLegal da DualList de ReferenciaLegal
	 */	
	private List<TipoProcessoReferenciaLegal> extractReferenciaLegalDualList(DualListModel<ReferenciaLegal> dualList) {
		List<TipoProcessoReferenciaLegal> list = new ArrayList<TipoProcessoReferenciaLegal>();
		for (ReferenciaLegal reference : dualList.getTarget()) {
			TipoProcessoReferenciaLegal item = new TipoProcessoReferenciaLegal();
			item.setReferenciaLegal(reference);
			item.setTipoProcesso(model);
			list.add(item);
		}
		return list;
	}
	
	/**
	 * 
	 */
	public DualListModel<ReferenciaLegal> getReferenciaLegalDualList() {
		return referenciaLegalDualList;
	}
	
	/**
	 * 
	 */
	public void setReferenciaLegalDualList(DualListModel<ReferenciaLegal> referenciaLegalDualList) {
		this.referenciaLegalDualList = referenciaLegalDualList;
	}
	
	/**
	 * 
	 */
	public void addTipoEmpreendimento() {
		validacaoUtil.assertRequired(tipoEmpreendimento, "Tipo de Empreendimento - Preenchimento obrigatório");
		if (!validacaoUtil.isValid()) return;
		
		TipoProcessoTipoEmpreendimento tpte = new TipoProcessoTipoEmpreendimento();
		tpte.setTipoEmpreendimento(tipoEmpreendimento);
		tpte.setTipoProcesso(model);
		if(prazoValidadeLicenca != null)
			tpte.setPrazoValidadeLicenca(prazoValidadeLicenca);
		if(relatorio != null)
			tpte.setReport(relatorio);
		if (!listTipoProcessoTipoEmpreendimento.contains(tpte)) {
			listTipoProcessoTipoEmpreendimento.add(tpte);
		} else {
			facesUtil.addErrorMessage(null, "Este tipo de empreendimento já está associado ao tipo de processo.");
		}
		tipoEmpreendimento = null;
		prazoValidadeLicenca = null;
		relatorio = null;
	}
	
	/**
	 * 
	 */
	public void delTipoEmpreendimento(TipoProcessoTipoEmpreendimento tpte) {
		if (listTipoProcessoTipoEmpreendimento.contains(tpte)) {
			listTipoProcessoTipoEmpreendimento.remove(tpte);
		} else {
			facesUtil.addErrorMessage(null, "Não foi possível remover o item solicitado.");
		}
	}

	public TipoEmpreendimento getTipoEmpreendimento() {
		return tipoEmpreendimento;
	}

	public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	public TipoProcessoTipoEmpreendimento getSelectedTipoProcessoTipoEmpreendimento() {
		return selectedTipoProcessoTipoEmpreendimento;
	}

	public void setSelectedTipoProcessoTipoEmpreendimento(
			TipoProcessoTipoEmpreendimento selectedTipoProcessoTipoEmpreendimento) {
		this.selectedTipoProcessoTipoEmpreendimento = selectedTipoProcessoTipoEmpreendimento;
	}

	public List<TipoProcessoTipoEmpreendimento> getListTipoProcessoTipoEmpreendimento() {
		return listTipoProcessoTipoEmpreendimento;
	}

	public void setListTipoProcessoTipoEmpreendimento(
			List<TipoProcessoTipoEmpreendimento> listTipoProcessoTipoEmpreendimento) {
		this.listTipoProcessoTipoEmpreendimento = listTipoProcessoTipoEmpreendimento;
	}

	/**
	 * 
	 */
	public DualListModel<Documento> getDocumentoTipoEmpreendimentoDualList() {
		try {
			documentoTipoEmpreendimentoSourceList = documentoBO.findAll(Documento.class, "nome");
			if (selectedTipoProcessoTipoEmpreendimento != null) {
				documentoTipoEmpreendimentoTargetList = new ArrayList<Documento>();
				for (TipoProcessoTipoEmpreendimentoDocumento tpted : selectedTipoProcessoTipoEmpreendimento.getTipoProcessoTipoEmpreendimentoDocumentos()){
					documentoTipoEmpreendimentoTargetList.add(tpted.getDocumento());
				}
			}
			documentoTipoEmpreendimentoSourceList.removeAll(documentoTipoEmpreendimentoTargetList);
			documentoTipoEmpreendimentoDualList = new DualListModel<Documento>(
					documentoTipoEmpreendimentoSourceList, documentoTipoEmpreendimentoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Documento em tipoProcessoMB");
		} catch (Exception e) {
			log.error("Erro ao carregar DualList de Documento em tipoProcessoMB");
		}
		return documentoTipoEmpreendimentoDualList;
	}
	
	/**
	 * 
	 */
	public void setDocumentoTipoEmpreendimentoDualList(DualListModel<Documento> documentoTipoEmpreendimentoDualList) {
		this.documentoTipoEmpreendimentoDualList = documentoTipoEmpreendimentoDualList;
	}
	
	public void addDocumentos() {
		if(selectedTipoProcessoTipoEmpreendimento != null){
			selectedTipoProcessoTipoEmpreendimento.getTipoProcessoTipoEmpreendimentoDocumentos().clear();
			for(Documento doc : documentoTipoEmpreendimentoDualList.getTarget()){
				TipoProcessoTipoEmpreendimentoDocumento tpted = new TipoProcessoTipoEmpreendimentoDocumento();
				tpted.setDocumento(doc);
				tpted.setTipoProcessoTipoEmpreendimento(selectedTipoProcessoTipoEmpreendimento);
				selectedTipoProcessoTipoEmpreendimento.getTipoProcessoTipoEmpreendimentoDocumentos().add(tpted);
			}
		}
	}
	
	public void delDocumentos(TipoProcessoTipoEmpreendimentoDocumento tpted){
		if (tpted != null) {
			tpted.getTipoProcessoTipoEmpreendimento().getTipoProcessoTipoEmpreendimentoDocumentos().remove(tpted);
		} else {
			log.error("O objecto TipoProcessoTipoEmpreendimentoDocumento não é válido.");
			facesUtil.addErrorMessage(null, "Não foi possível remover o item solicitado.");
		}
	}
	
	public void addCondicionanteGeral() {
		if(selectedTipoProcessoTipoEmpreendimento != null){
			validacaoUtil.assertRequired(condicionanteGeral, "Condicionante Geral - Preenchimento obrigatório", "tabView:attr_tipoFinalidadeUso");
			if (!validacaoUtil.isValid()) return;
			
			TipoProcessoTipoEmpreendimentoCondicionanteGeral tpteCondicionante = new TipoProcessoTipoEmpreendimentoCondicionanteGeral();
			tpteCondicionante.setCondicionanteGeral(condicionanteGeral);
			tpteCondicionante.setTipoProcessoTipoEmpreendimento(selectedTipoProcessoTipoEmpreendimento);
			List<TipoProcessoTipoEmpreendimentoCondicionanteGeral> listTPTECondicionante = selectedTipoProcessoTipoEmpreendimento.getTipoProcessoTipoEmpreendimentoCondicionanteGerais();
			if (!listTPTECondicionante.contains(tpteCondicionante)) {
				listTPTECondicionante.add(tpteCondicionante);
			} else {
				facesUtil.addErrorMessage("tabView:attr_condicionanteGeral", "Este condicionante geral já está associado ao tipo de empreendimento.");
			}
			condicionanteGeral = null;
		} else {
			facesUtil.addErrorMessage("tabView:attr_condicionanteGeral", "Erro ao associar a condicionante geral ao tipo de empreendimento.");
		}
	}
	
	public void delTipoFinalidadeUso(TipoProcessoTipoEmpreendimentoCondicionanteGeral tptecg) {
		if (tptecg != null) {
			tptecg.getTipoProcessoTipoEmpreendimento().getTipoProcessoTipoEmpreendimentoCondicionanteGerais().remove(tptecg);
		} else {
			log.error("O objecto TipoProcessoTipoEmpreendimentoCondicionanteGeral não é válido.");
			facesUtil.addErrorMessage(null, "Não foi possível remover o item solicitado.");
		}
	}
	
	public void addBlocoDetalhamento() {
		if(selectedTipoProcessoTipoEmpreendimento != null){
			validacaoUtil.assertRequired(blocoDetalhamento, "Bloco Detalhamento - Preenchimento obrigatório", "tabView:attr_blocoDetalhamento");
			if (!validacaoUtil.isValid()) return;
			
			ProcessoEmpreendimentoDetalhamento ped = new ProcessoEmpreendimentoDetalhamento(selectedTipoProcessoTipoEmpreendimento, blocoDetalhamento);
			List<ProcessoEmpreendimentoDetalhamento> listPEDetalhamento = selectedTipoProcessoTipoEmpreendimento.getProcessoEmpreendimentoDetalhamentos();
			if (!listPEDetalhamento.contains(ped)) {
				listPEDetalhamento.add(ped);
			} else {
				facesUtil.addErrorMessage("tabView:attr_blocoDetalhamento", "Este bloco de detalhamento já está associado ao tipo de empreendimento.");
			}
			blocoDetalhamento = null;
		} else {
			facesUtil.addErrorMessage("tabView:attr_blocoDetalhamento", "Erro ao associar o bloco de detalhamento ao tipo de empreendimento.");
		}
	}
	
	public void delBlocoDetalhamento(ProcessoEmpreendimentoDetalhamento ped) {
		if (ped != null) {
			ped.getTipoProcessoTipoEmpreendimento().getProcessoEmpreendimentoDetalhamentos().remove(ped);
		} else {
			log.error("O objecto ProcessoEmpreendimentoDetalhamento não é válido.");
			facesUtil.addErrorMessage(null, "Não foi possível remover o item solicitado.");
		}
	}

	public CondicionanteGeral getCondicionanteGeral() {
		return condicionanteGeral;
	}

	public void setCondicionanteGeral(CondicionanteGeral condicionanteGeral) {
		this.condicionanteGeral = condicionanteGeral;
	}

	public BlocoDetalhamento getBlocoDetalhamento() {
		return blocoDetalhamento;
	}

	public void setBlocoDetalhamento(BlocoDetalhamento blocoDetalhamento) {
		this.blocoDetalhamento = blocoDetalhamento;
	}

	public Integer getPrazoValidadeLicenca() {
		return prazoValidadeLicenca;
	}

	public void setPrazoValidadeLicenca(Integer prazoValidadeLicenca) {
		this.prazoValidadeLicenca = prazoValidadeLicenca;
	}

	public Relatorio getRelatorio() {
		return relatorio;
	}

	public void setRelatorio(Relatorio relatorio) {
		this.relatorio = relatorio;
	}
}
