package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import org.apache.commons.lang.StringUtils;
import org.primefaces.model.DualListModel;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.bo.IAproximacaoBO;
import br.gov.ms.imasul.siriema.bo.IArcoExpansaoBO;
import br.gov.ms.imasul.siriema.bo.IPotencialCorredorBiodiversidadeBO;
import br.gov.ms.imasul.siriema.bo.IZonaEcologicaEconomicaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ArcoAcaoGovernamental;
import br.gov.ms.imasul.siriema.entity.ArcoExpansao;
import br.gov.ms.imasul.siriema.entity.ArcoRamoAtividade;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;

/**
 * 
 */
@Named
@ConversationScoped
public class ArcoExpansaoMB extends BaseMB<ArcoExpansao> {

	private static final long serialVersionUID = 1L;
	
	private UploadedFile shapeFileSHP;
	private UploadedFile shapeFileDBF;
	private UploadedFile shapeFileSHX;
	
	/*
	 * EJBs
	 */
	@EJB
	private IAproximacaoBO aproximacaoBO;
	@EJB
	private IArcoExpansaoBO arcoExpansaoBO;
	
	@Inject MunicipioBO municipioBO;
	
	@EJB
	private IPotencialCorredorBiodiversidadeBO potencialCorredorBiodiversidadeBO;
	@EJB
	private IZonaEcologicaEconomicaBO zonaEcologicaEconomicaBO;
	
	/*
	 * Injects
	 */
	@Inject
	private RamoAtividadeMB ramoAtividadeMB;
	@Inject
	private UploadMB uploadMB;
	@Inject
	private GeoUtil geoUtil;
	
	/*
	 * Atributos para manipular a Lista de Ramo de Atividade
	 */
	private ArcoRamoAtividade arcoRamoAtividade = new ArcoRamoAtividade();
	private List<ArcoRamoAtividade> arcoRamoAtividades = new ArrayList<ArcoRamoAtividade>();
	
	
	/*
	 * Atributos para manipular a Lista de Ações Governamentais
	 */
	private ArcoAcaoGovernamental selectedArcoAcaoGovernamental = new ArcoAcaoGovernamental();
	private ArcoAcaoGovernamental arcoAcaoGovernamental = new ArcoAcaoGovernamental();
	private List<ArcoAcaoGovernamental> arcoAcaoGovernamentais = new ArrayList<ArcoAcaoGovernamental>();
	
	/*
	 * Atributos para manipular a DualList de Zonas Ecológicas Econômicas
	 */
	private DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList = new DualListModel<ZonaEcologicaEconomica>();
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaSourceList = new ArrayList<ZonaEcologicaEconomica>();
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaTargetList = new ArrayList<ZonaEcologicaEconomica>();
	
	/*
	 * Atributos para manipular a DualList de Potencial Corredor de Biodiversidade
	 */
	private DualListModel<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeDualList = new DualListModel<PotencialCorredorBiodiversidade>();
	private List<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeSourceList = new ArrayList<PotencialCorredorBiodiversidade>();
	private List<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeTargetList = new ArrayList<PotencialCorredorBiodiversidade>();
	
	/*
	 * Atributos para manipular a DualList de Municipio
	 */
	private DualListModel<Municipio> municipioDualList = new DualListModel<Municipio>();
	private List<Municipio> municipioSourceList = new ArrayList<Municipio>();
	private List<Municipio> municipioTargetList = new ArrayList<Municipio>();
	
	/*
	 * Outras variáveis
	 */
	private Aproximacao selectedAproximacao;
	
	public String getViewMap(){
		String url = "";
		if(model.getId() != null){
			url = geoUtil.getTokenZee("arc", model.getId());
		}
		return "/sisla/ferramentas_sisla/webservices/visualiza_zee.php?token=" + url;
	}
	
	@Override
	public String save(Boolean endConversation) {
		String shapeFileSHP = model.getShapeFileSHP();
		String shapeFileDBF = model.getShapeFileDBF();
		String shapeFileSHX = model.getShapeFileSHX();
		try {
			handleUpload();
			arcoExpansaoBO.saveAllLists(
				model,
				arcoAcaoGovernamentais,
				potencialCorredorBiodiversidadeDualList.getTarget(),
				municipioDualList.getTarget(),
				zonaEcologicaEconomicaDualList.getTarget(),
				arcoRamoAtividades
			);
			//Apagando arquivos antigos de upload
			removeOldUploas(shapeFileSHP, shapeFileDBF, shapeFileSHX);
			if (!getConversation().isTransient() && endConversation) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			//Apagando arquivos antigos de upload
			removeOldUploas(shapeFileSHP, shapeFileDBF, shapeFileSHX);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	@Override
	public String delete() {
		try {
			String shapeFileSHP = model.getShapeFileSHP();
			String shapeFileDBF = model.getShapeFileDBF();
			String shapeFileSHX = model.getShapeFileSHX();
			
			arcoExpansaoBO.delete(model);
			
			//Caso tenha deletado com sucesso, remove os arquivos em anexo
			if (shapeFileSHP != null)
				uploadMB.removeFile(shapeFileSHP);
			if (shapeFileDBF != null)
				uploadMB.removeFile(shapeFileDBF);
			if (shapeFileSHX != null)
				uploadMB.removeFile(shapeFileSHX);
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null,e.getMessage());
			return viewDefault();
		} catch (EJBException e) {
			RollbackException re = (RollbackException) e.getCause();
			if (re !=null) {
				this.facesUtil.addErrorMessage(null, "Este registro não pode ser excluído, pois pode estar associado a outro cadastro.");
			} else {
				this.facesUtil.addErrorMessage(null,e.getMessage());
			}
			return viewDefault();
		}

		//Definindo o model como null para que o crudBar desabilite o botão de excluir.
		model = null;

		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return viewDefault();
	}
	
	/**
	 * Método para remover arquivos antigos do upload após subir um novo arquivo
	 * @param shapeFileSHP
	 * @param shapeFileDBF
	 * @param shapeFileSHX
	 * @param shapeFilePRJ
	 */
	private void removeOldUploas(String shapeFileSHP, String shapeFileDBF, String shapeFileSHX){
		if(shapeFileSHP != null && !shapeFileSHP.equals(model.getShapeFileSHP())){
			uploadMB.removeFile(shapeFileSHP);
		}
		if(shapeFileDBF != null && !shapeFileDBF.equals(model.getShapeFileDBF())){
			uploadMB.removeFile(shapeFileDBF);
		}
		if(shapeFileSHX != null && !shapeFileSHX.equals(model.getShapeFileSHX())){
			uploadMB.removeFile(shapeFileSHX);
		}
	}
	
	/*
	 * views
 	 */
	@Override
	public String viewNew() {
		String retorno = super.viewNew();
		beginConversation();
		
		//Pega a primeira aproximação
		List<Aproximacao> aproximacoes = aproximacaoBO.findAll(Aproximacao.class, "numero");
		//Caso não existam aproximações, não deixa criar um Arco de Expansão
		if(aproximacoes == null || aproximacoes.size() < 1){
			this.facesUtil.addInfoMessage(null, "Impossível criar um Arco de Expansão sem nenhuma Aproximação cadastrada.");
			return viewDefault(true);
		}
		selectedAproximacao = aproximacoes.get(0);
		//Garantindo que a primeira aproximação no select é o mesmo que retornou da lista
		model.setAproximacao(selectedAproximacao);
		
		populateDualLists();
		
		return retorno;
	}
	
	@Override
	public String viewEdit() {
		String retorno = super.viewEdit();
		
		if(StringUtils.isEmpty(retorno)){
			return null;
		}
		
		//Verificando aproximações cadastradas
		List<Aproximacao> aproximacoes = aproximacaoBO.findAll(Aproximacao.class, "numero");
		//Caso não existam aproximações, não deixa editar o Arco de Expansão
		if(aproximacoes == null || aproximacoes.size() < 1){
			this.facesUtil.addInfoMessage(null, "Impossível editar um Arco de Expansão sem nenhuma Aproximação cadastrada.");
			return viewDefault(true);
		}
		selectedAproximacao = model.getAproximacao();
		
		populateDualLists();
		populateLists();
		
		return retorno;
	}
	
	@Override
	public List<ArcoExpansao> getList() {
		try {
			if (list == null) {
				list = arcoExpansaoBO.getOrderedList();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;		
	}
	
	/*
	 * Populate de Listas
	 */
	
	/**
	 * Método para popular todas as Lists da tela
	 */
	private void populateLists(){
		if(this.model != null){
			populateRamoAtividade();
			populateAcaoGovernamental();
		}
	}
	
	/**
	 * Método para popular todas as DualLists da tela
	 */
	private void populateDualLists(){
		populateZonaEcologicaEconomicaDualList(true);
		populateMunicipioDualList();
		populatePotencialCorredorBiodiversidadeDualList(true);
	}
	
	/**
	 * Método para popular a lista de Ramos de Atividade
	 */
	private void populateRamoAtividade(){
		arcoRamoAtividades = this.getModel().getArcoRamoAtividades();
	}
	
	/**
	 * Método para popular a lista de Ações Governamentais
	 */
	private void populateAcaoGovernamental(){
		arcoAcaoGovernamentais = this.getModel().getArcoAcaoGovernamentais();
	}
	
	/**
	 * Método para popular a DualList de ZonaEcologicaEconomica
	 */
	private void populateZonaEcologicaEconomicaDualList(Boolean loadTargetFromDb) {
		try {
			zonaEcologicaEconomicaSourceList = zonaEcologicaEconomicaBO.findAllByAproximacao(selectedAproximacao);
			if(this.getModel() != null && loadTargetFromDb){
				zonaEcologicaEconomicaTargetList = arcoExpansaoBO.getZonas(this.getModel());
			} else {
				zonaEcologicaEconomicaTargetList.clear();
			}
			zonaEcologicaEconomicaSourceList.removeAll(zonaEcologicaEconomicaTargetList);
			zonaEcologicaEconomicaDualList = new DualListModel<ZonaEcologicaEconomica>(zonaEcologicaEconomicaSourceList, zonaEcologicaEconomicaTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de ZonaEcologicaEconomica em potencialCorredorBiodiversidadeMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de ZonaEcologicaEconomica em potencialCorredorBiodiversidadeMB");
		}
	}
	
	/**
	 * Método para popular a DualList de PotencialCorredorBiodiversidade
	 */
	private void populatePotencialCorredorBiodiversidadeDualList(Boolean loadTargetFromDb) {
		try {
			potencialCorredorBiodiversidadeSourceList = potencialCorredorBiodiversidadeBO.findAllByAproximacao(selectedAproximacao);
			if(this.getModel() != null && loadTargetFromDb){
				potencialCorredorBiodiversidadeTargetList = arcoExpansaoBO.getPotenciaisCorredoresBiodiversidade(this.getModel());
			} else {
				potencialCorredorBiodiversidadeTargetList.clear();
			}
			potencialCorredorBiodiversidadeSourceList.removeAll(potencialCorredorBiodiversidadeTargetList);
			potencialCorredorBiodiversidadeDualList = new DualListModel<PotencialCorredorBiodiversidade>(potencialCorredorBiodiversidadeSourceList, potencialCorredorBiodiversidadeTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de PotencialCorredorBiodiversidade em arcoExpansaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de PotencialCorredorBiodiversidade em arcoExpansaoMB");
		}
	}
	
	/*
	 * Método para popular a DualList de Municipio
	 */
	private void populateMunicipioDualList() {
		try {
			municipioSourceList = municipioBO.findAllByEstadoUf("MS");
			if(this.getModel() != null){
				municipioTargetList = arcoExpansaoBO.getMunicipios(this.getModel());
			}
			municipioSourceList.removeAll(municipioTargetList);
			municipioDualList = new DualListModel<Municipio>(municipioSourceList, municipioTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Municipio em arcoExpansaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Municipio em arcoExpansaoMB");
		}
	}
	
	/*
	 * Manipulação de Listas
	 */
	public void changeAproximacao() {
		selectedAproximacao = model.getAproximacao();
		populateZonaEcologicaEconomicaDualList(false);
		populatePotencialCorredorBiodiversidadeDualList(false);
	}
	
	public void addArcoRamoAtividade() {
		//Pega o ramo atividade setado pelo componente
		validacaoUtil.assertRequired(ramoAtividadeMB.getRamoAtividade(), "Selecione um Ramo de Atividade.");

		if (!validacaoUtil.isValid()) return;

		arcoRamoAtividade.setRamoAtividade(ramoAtividadeMB.getRamoAtividade());
		arcoRamoAtividade.setArcoExpansao(this.model);
		arcoRamoAtividades.add(arcoRamoAtividade);

		arcoRamoAtividade = new ArcoRamoAtividade();
		ramoAtividadeMB.setRamoAtividade(null);
	}
	
	public void deleteArcoRamoAtividade(ArcoRamoAtividade ramoAtividade) {
		arcoRamoAtividades.remove(ramoAtividade);
	}
	
	public void addAcaoGovernamental() {
		if (!validacaoUtil
				.assertRequired(arcoAcaoGovernamental.getTipoAcaoGovernamental(), "Tipo de Ação Governamental - Preenchimento obrigatório.")
				.assertRequired(arcoAcaoGovernamental.getDescricao(), "Descrição da Ação - Preenchimento obrigatório.")
			.isValid()) return;

		arcoAcaoGovernamental.setArcoExpansao(this.model);
		arcoAcaoGovernamentais.add(arcoAcaoGovernamental);

		arcoAcaoGovernamental = new ArcoAcaoGovernamental();
	}
	
	public void deleteAcaoGovernamental(ArcoAcaoGovernamental acao) {
		arcoAcaoGovernamentais.remove(acao);
	}

	/*
	 * GETTERS E SETTERS
	 */
	
	/**
	 * @return the arcoRamoAtividade
	 */
	public ArcoRamoAtividade getArcoRamoAtividade() {
		return arcoRamoAtividade;
	}

	/**
	 * @param arcoRamoAtividade the arcoRamoAtividade to set
	 */
	public void setArcoRamoAtividade(ArcoRamoAtividade arcoRamoAtividade) {
		this.arcoRamoAtividade = arcoRamoAtividade;
	}

	/**
	 * @return the arcoRamoAtividades
	 */
	public List<ArcoRamoAtividade> getArcoRamoAtividades() {
		return arcoRamoAtividades;
	}

	/**
	 * @param arcoRamoAtividades the arcoRamoAtividades to set
	 */
	public void setArcoRamoAtividades(List<ArcoRamoAtividade> arcoRamoAtividades) {
		this.arcoRamoAtividades = arcoRamoAtividades;
	}

	/**
	 * @return the arcoAcaoGovernamental
	 */
	public ArcoAcaoGovernamental getArcoAcaoGovernamental() {
		return arcoAcaoGovernamental;
	}

	/**
	 * @param arcoAcaoGovernamental the arcoAcaoGovernamental to set
	 */
	public void setArcoAcaoGovernamental(ArcoAcaoGovernamental arcoAcaoGovernamental) {
		this.arcoAcaoGovernamental = arcoAcaoGovernamental;
	}

	/**
	 * @return the arcoAcaoGovernamentais
	 */
	public List<ArcoAcaoGovernamental> getArcoAcaoGovernamentais() {
		return arcoAcaoGovernamentais;
	}

	/**
	 * @param arcoAcaoGovernamentais the arcoAcaoGovernamentais to set
	 */
	public void setArcoAcaoGovernamentais(
			List<ArcoAcaoGovernamental> arcoAcaoGovernamentais) {
		this.arcoAcaoGovernamentais = arcoAcaoGovernamentais;
	}

	/**
	 * @return the selectedArcoAcaoGovernamental
	 */
	public ArcoAcaoGovernamental getSelectedArcoAcaoGovernamental() {
		return selectedArcoAcaoGovernamental;
	}

	/**
	 * @param selectedArcoAcaoGovernamental the selectedArcoAcaoGovernamental to set
	 */
	public void setSelectedArcoAcaoGovernamental(
			ArcoAcaoGovernamental selectedArcoAcaoGovernamental) {
		this.selectedArcoAcaoGovernamental = selectedArcoAcaoGovernamental;
	}

	/**
	 * @return the zonaEcologicaEconomicaDualList
	 */
	public DualListModel<ZonaEcologicaEconomica> getZonaEcologicaEconomicaDualList() {
		return zonaEcologicaEconomicaDualList;
	}

	/**
	 * @param zonaEcologicaEconomicaDualList the zonaEcologicaEconomicaDualList to set
	 */
	public void setZonaEcologicaEconomicaDualList(
			DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList) {
		this.zonaEcologicaEconomicaDualList = zonaEcologicaEconomicaDualList;
	}

	/**
	 * @return the selectedAproximacao
	 */
	public Aproximacao getSelectedAproximacao() {
		return selectedAproximacao;
	}

	/**
	 * @param selectedAproximacao the selectedAproximacao to set
	 */
	public void setSelectedAproximacao(Aproximacao selectedAproximacao) {
		this.selectedAproximacao = selectedAproximacao;
	}

	/**
	 * @return the potencialCorredorBiodiversidadeDualList
	 */
	public DualListModel<PotencialCorredorBiodiversidade> getPotencialCorredorBiodiversidadeDualList() {
		return potencialCorredorBiodiversidadeDualList;
	}

	/**
	 * @param potencialCorredorBiodiversidadeDualList the potencialCorredorBiodiversidadeDualList to set
	 */
	public void setPotencialCorredorBiodiversidadeDualList(
			DualListModel<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeDualList) {
		this.potencialCorredorBiodiversidadeDualList = potencialCorredorBiodiversidadeDualList;
	}

	/**
	 * @return the municipioDualList
	 */
	public DualListModel<Municipio> getMunicipioDualList() {
		if(municipioDualList == null){
			populateMunicipioDualList();
		}
		return municipioDualList;
	}

	/**
	 * @param municipioDualList the municipioDualList to set
	 */
	public void setMunicipioDualList(DualListModel<Municipio> municipioDualList) {
		this.municipioDualList = municipioDualList;
	}

	/**
	 * @return the shapeFileSHP
	 */
	public UploadedFile getShapeFileSHP() {
		return shapeFileSHP;
	}

	/**
	 * @param shapeFileSHP the shapeFileSHP to set
	 */
	public void setShapeFileSHP(UploadedFile shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	/**
	 * @return the shapeFileDBF
	 */
	public UploadedFile getShapeFileDBF() {
		return shapeFileDBF;
	}

	/**
	 * @param shapeFileDBF the shapeFileDBF to set
	 */
	public void setShapeFileDBF(UploadedFile shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	/**
	 * @return the shapeFileSHX
	 */
	public UploadedFile getShapeFileSHX() {
		return shapeFileSHX;
	}

	/**
	 * @param shapeFileSHX the shapeFileSHX to set
	 */
	public void setShapeFileSHX(UploadedFile shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}
}