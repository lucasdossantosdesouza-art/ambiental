
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import org.primefaces.model.DualListModel;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.bo.IAproximacaoBO;
import br.gov.ms.imasul.siriema.bo.IArcoExpansaoBO;
import br.gov.ms.imasul.siriema.bo.IEixoDesenvolvimentoBO;
import br.gov.ms.imasul.siriema.bo.IPotencialCorredorBiodiversidadeBO;
import br.gov.ms.imasul.siriema.bo.IZonaEcologicaEconomicaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ArcoExpansao;
import br.gov.ms.imasul.siriema.entity.EixoDesenvolvimento;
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
public class EixoDesenvolvimentoMB extends BaseMB<EixoDesenvolvimento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
				
	/**
	 * Atributos para manipular a DualList de PotencialCorredorBiodiversidade
	 */
	@EJB private IPotencialCorredorBiodiversidadeBO potencialCorredorBiodiversidadeBO;
	private DualListModel<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeDualList;
	private List<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeSourceList = new ArrayList<PotencialCorredorBiodiversidade>();
	private List<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeTargetList = new ArrayList<PotencialCorredorBiodiversidade>();
			
	/**
	 * Atributos para manipular a DualList de ArcoExpansao
	 */
	@EJB private IArcoExpansaoBO arcoExpansaoBO;
	private DualListModel<ArcoExpansao> arcoExpansaoDualList;
	private List<ArcoExpansao> arcoExpansaoSourceList = new ArrayList<ArcoExpansao>();
	private List<ArcoExpansao> arcoExpansaoTargetList = new ArrayList<ArcoExpansao>();
			
	@EJB
	private IEixoDesenvolvimentoBO eixoDesenvolvimentoBO;
	
	/**
	 * Atributos para manipular a DualList de ZonaEcologicaEconomica
	 */
	@EJB 
	private IZonaEcologicaEconomicaBO zonaEcologicaEconomicaBO;
	
	private DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList;
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaSourceList = new ArrayList<ZonaEcologicaEconomica>();
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaTargetList = new ArrayList<ZonaEcologicaEconomica>();
	
	private Aproximacao selectedAproximacao;
	
	
	/**
	 * Atributos para manipular a DualList de Municipio
	 */
	@Inject MunicipioBO municipioBO;
	private DualListModel<Municipio> municipioDualList;
	private List<Municipio> municipioSourceList = new ArrayList<Municipio>();
	private List<Municipio> municipioTargetList = new ArrayList<Municipio>();
	
	private UploadedFile shapeFileSHP;
	private UploadedFile shapeFileDBF;
	private UploadedFile shapeFileSHX;
	
	@Inject
	private UploadMB uploadMB;

	@EJB
	private IAproximacaoBO aproximacaoBO;
	
	@Inject
	GeoUtil geoUtil;
	
	/**
	 * Método para popular a DualList de PotencialCorredorBiodiversidade
	 */
	private void populatePotencialCorredorBiodiversidadeDualList(Boolean loadTargetfromDb) {
		try {
			potencialCorredorBiodiversidadeSourceList = potencialCorredorBiodiversidadeBO.findAllByAproximacao(selectedAproximacao);
			if(this.getModel() != null && loadTargetfromDb){
				potencialCorredorBiodiversidadeTargetList = eixoDesenvolvimentoBO.getPotencialCorredorBiodiversidades(this.getModel());
			} else {
				potencialCorredorBiodiversidadeTargetList.clear();
			}
			potencialCorredorBiodiversidadeSourceList.removeAll(potencialCorredorBiodiversidadeTargetList);
			setPotencialCorredorBiodiversidadeDualList(new DualListModel<PotencialCorredorBiodiversidade>(potencialCorredorBiodiversidadeSourceList, potencialCorredorBiodiversidadeTargetList));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de PotencialCorredorBiodiversidade em eixoDesenvolvimentoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de PotencialCorredorBiodiversidade em eixoDesenvolvimentoMB");
		}
	}
			
	/**
	 * Método para popular a DualList de ArcoExpansao
	 */
	private void populateArcoExpansaoDualList(Boolean loadTargetfromDb) {
		try {
			arcoExpansaoSourceList = arcoExpansaoBO.findAllByAproximacao(selectedAproximacao);
			if(this.getModel() != null && loadTargetfromDb){
				arcoExpansaoTargetList = eixoDesenvolvimentoBO.getArcoExpansoes(this.getModel());
			} else {
				arcoExpansaoTargetList.clear();
			}
			arcoExpansaoSourceList.removeAll(arcoExpansaoTargetList);
			setArcoExpansaoDualList(new DualListModel<ArcoExpansao>(arcoExpansaoSourceList, arcoExpansaoTargetList));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de ArcoExpansao em eixoDesenvolvimentoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de ArcoExpansao em eixoDesenvolvimentoMB");
		}
	}
	
	/**
	 * Método para popular a DualList de ZonaEcologicaEconomica
	 */
	private void populateZonaEcologicaEconomicaDualList(Boolean loadTargetfromDb) {
		try {
			zonaEcologicaEconomicaSourceList = zonaEcologicaEconomicaBO.findAllByAproximacao(selectedAproximacao);
			if(this.getModel() != null && loadTargetfromDb){
				zonaEcologicaEconomicaTargetList = eixoDesenvolvimentoBO.getZonaEcologicaEconomicas(this.getModel());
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
	 * Método para popular a DualList de Municipio
	 */
	private void populateMunicipioDualList() {
		try {
			municipioSourceList = municipioBO.findAllByEstadoUf("MS");
			if(this.getModel() != null){
				municipioTargetList = eixoDesenvolvimentoBO.getMunicipios(this.getModel());
			}
			municipioSourceList.removeAll(municipioTargetList);
			municipioDualList = new DualListModel<Municipio>(municipioSourceList, municipioTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Municipio em potencialCorredorBiodiversidadeMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Municipio em potencialCorredorBiodiversidadeMB");
		}
	}

	/**
	 * @return
	 */
	public DualListModel<ZonaEcologicaEconomica> getZonaEcologicaEconomicaDualList() {
		if (zonaEcologicaEconomicaDualList == null) {
			populateZonaEcologicaEconomicaDualList(true);
		}
		return zonaEcologicaEconomicaDualList;
	}

	/**
	 * @param zonaEcologicaEconomicaDualList
	 */
	public void setZonaEcologicaEconomicaDualList(
			DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList) {
		this.zonaEcologicaEconomicaDualList = zonaEcologicaEconomicaDualList;
	}

	/**
	 * @return
	 */
	public DualListModel<Municipio> getMunicipioDualList() {
		if (municipioDualList == null) {
			populateMunicipioDualList();
		}
		return municipioDualList;
	}

	/**
	 * @param municipioDualList
	 */
	public void setMunicipioDualList(DualListModel<Municipio> municipioDualList) {
		this.municipioDualList = municipioDualList;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#getList()
	 */
	@Override
	public List<EixoDesenvolvimento> getList() {
		try {
			if (list == null) {
				list = eixoDesenvolvimentoBO.findAll();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		this.model = getModelInstance();
		
		// pegar a primeira aproximacao
		List<Aproximacao> aproximacoes = aproximacaoBO.findAll(Aproximacao.class, "numero");
		
		//Caso não existam aproximações, não deixa criar um Eixo de Desenvolvimento
		if(aproximacoes == null || aproximacoes.size() < 1){
			this.facesUtil.addInfoMessage(null, "Impossível criar um Eixo de Desenvolvimento sem nenhuma Aproximação cadastrada.");
			return viewDefault(true);
		}
		
		selectedAproximacao = aproximacoes.get(0);
		
		// garantir que a primeira aproximacao no select é o mesmo que retornou da lista
		model.setAproximacao(selectedAproximacao);
		return "new?faces-redirect=true";
	}

	@Override
	public String viewEdit() {
		if(model != null){
			selectedAproximacao = model.getAproximacao();
		}
		return super.viewEdit();
	}

	
	
	/**
	 * 
	 */
	public void changeAproximacao() {
		selectedAproximacao = model.getAproximacao();		
		populateZonaEcologicaEconomicaDualList(false);
		populatePotencialCorredorBiodiversidadeDualList(false);
		populateArcoExpansaoDualList(false);		
	}

	/**
	 * @return
	 */
	public DualListModel<ArcoExpansao> getArcoExpansaoDualList() {
		if (arcoExpansaoDualList == null) {
			populateArcoExpansaoDualList(true);
		}
		return arcoExpansaoDualList;
	}

	/**
	 * @param arcoExpansaoDualList
	 */
	public void setArcoExpansaoDualList(DualListModel<ArcoExpansao> arcoExpansaoDualList) {
		this.arcoExpansaoDualList = arcoExpansaoDualList;
	}

	/**
	 * @return
	 */
	public DualListModel<PotencialCorredorBiodiversidade> getPotencialCorredorBiodiversidadeDualList() {
		if (potencialCorredorBiodiversidadeDualList == null) {
			populatePotencialCorredorBiodiversidadeDualList(true);
		}
		return potencialCorredorBiodiversidadeDualList;
	}

	/**
	 * @param potencialCorredorBiodiversidadeDualList
	 */
	public void setPotencialCorredorBiodiversidadeDualList(
			DualListModel<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeDualList) {
		this.potencialCorredorBiodiversidadeDualList = potencialCorredorBiodiversidadeDualList;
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

	
	public String save() {
		String shapeFileSHP = model.getShapeFileSHP();
		String shapeFileDBF = model.getShapeFileDBF();
		String shapeFileSHX = model.getShapeFileSHX();
		try {
			handleUpload();
			eixoDesenvolvimentoBO.saveAll(model, zonaEcologicaEconomicaDualList.getTarget(), municipioDualList.getTarget(), potencialCorredorBiodiversidadeDualList.getTarget(), arcoExpansaoDualList.getTarget());
			//Apagando arquivos antigos de upload
			removeOldUploas(shapeFileSHP, shapeFileDBF, shapeFileSHX);
			endConversation();
		} catch (SGIException e) {
			removeOldUploas(shapeFileSHP, shapeFileDBF, shapeFileSHX);
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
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
	
	@Override
	public String delete() {
		try {
			String shapeFileSHP = model.getShapeFileSHP();
			String shapeFileDBF = model.getShapeFileDBF();
			String shapeFileSHX = model.getShapeFileSHX();
			
			eixoDesenvolvimentoBO.delete(model);
			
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

	public String getViewMap(){
		String url = "";
		if(model.getId() != null){
			url = geoUtil.getTokenZee("eix", model.getId());
		}
		return "/sisla/ferramentas_sisla/webservices/visualiza_zee.php?token=" + url;
	}
}
				