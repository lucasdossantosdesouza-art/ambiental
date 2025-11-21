package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.bo.IAproximacaoBO;
import br.gov.ms.imasul.siriema.bo.IZonaEcologicaEconomicaBO;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ZonaDiretrizEspecifica;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.imasul.siriema.entity.ZonaMunicipio;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;

/**
 * 
 */
@Named
@ConversationScoped
public class ZonaEcologicaEconomicaMB extends BaseMB<ZonaEcologicaEconomica> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private UploadedFile shapeFileSHP;
	private UploadedFile shapeFileDBF;
	private UploadedFile shapeFileSHX;
	
	//Lista de Diretrizes Específicas
	private ZonaDiretrizEspecifica selectedDiretriz = new ZonaDiretrizEspecifica();
	private ZonaDiretrizEspecifica zonaDiretrizEspecifica = new ZonaDiretrizEspecifica();
	private List<ZonaDiretrizEspecifica> zonaDiretrizesEspecificas = new ArrayList<ZonaDiretrizEspecifica>();
	
	//Lista de Municípios
	private ZonaMunicipio zonaMunicipio = new ZonaMunicipio();
	private List<ZonaMunicipio> zonaMunicipios = new ArrayList<ZonaMunicipio>();

	@Inject
	private UploadMB uploadMB;
	
	@Inject
	private GeoUtil geoUtil;
	
	@EJB
	private IZonaEcologicaEconomicaBO zonaEcologicaEconomicaBO;
	
	@EJB
	private IAproximacaoBO aproximacaoBO;
	
	public String getViewMap(){
		String url = "";
		if(model.getId() != null){
			url = geoUtil.getTokenZee("zee", model.getId());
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
			zonaEcologicaEconomicaBO.save(model,zonaDiretrizesEspecificas,zonaMunicipios);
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
			
			zonaEcologicaEconomicaBO.delete(model);
			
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
	
	@Override
	public String viewNew() {
		String retorno = super.viewNew();
		beginConversation();

		//Pega a primeira aproximação
		List<Aproximacao> aproximacoes = aproximacaoBO.findAll(Aproximacao.class, "numero");
		//Caso não existam aproximações, não deixa criar Zona Ecológica Econômica
		if(aproximacoes == null || aproximacoes.size() < 1){
			this.facesUtil.addInfoMessage(null, "Impossível criar Zona Ecológica Econômica sem nenhuma Aproximação cadastrada.");
			return viewDefault(true);
		}
		
		return retorno;
	}
	
	@Override
	public String viewEdit() {
		populateLists();
		return super.viewEdit();
	}
	
	@Override
	public String viewDetail() {
		populateLists();
		return super.viewDetail();
	}
	
	@Override
	public List<ZonaEcologicaEconomica> getList() {
		try {
			if (list == null) {
				list = zonaEcologicaEconomicaBO.getOrderedList();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;		
	}
	
	/**
	 * Método para a adição de Diretrizes Específicas
	 */
	public void addDiretriz() {
		if (!validacaoUtil
			.assertRequired(zonaDiretrizEspecifica.getRecomendacao(), "Recomendação - Preenchimento obrigatório.")
			.assertRequired(zonaDiretrizEspecifica.getDescricao(), "Descrição da Diretriz - Preenchimento obrigatório.")
		.isValid()) return;

		try{
			zonaDiretrizEspecifica.setZonaEcologicaEconomica(this.model);
			zonaDiretrizesEspecificas.add(zonaDiretrizEspecifica);
			zonaDiretrizEspecifica = new ZonaDiretrizEspecifica();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	/**
	 * Método para a remoção de Diretrizes Específicas
	 */
	public void deleteDiretriz(ZonaDiretrizEspecifica diretriz){
		zonaDiretrizesEspecificas.remove(diretriz);
	}
	
	/**
	 * Método para a adição de Municípios
	 */
	public void addMunicipio() {
		if (!validacaoUtil
			.assertRequired(zonaMunicipio.getMunicipio(), "Município - Preenchimento obrigatório.")
			.assertRequired(zonaMunicipio.getRepresentatividadePopulacional(), "Representatividade Populacional - Preenchimento obrigatório.")
			.assertRequired(zonaMunicipio.getPorcaoComposicao(), "Porção na Composição  - Preenchimento obrigatório.")
		.isValid()) return;

		try{
			zonaEcologicaEconomicaBO.validateAddZonaMunicipios(zonaMunicipio, zonaMunicipios);
			zonaMunicipio.setZonaEcologicaEconomica(this.model);
			zonaMunicipios.add(zonaMunicipio);
			zonaMunicipio = new ZonaMunicipio();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	/**
	 * Método para a remoção de Municípios
	 */
	public void deleteMunicipio(ZonaMunicipio municipio){
		zonaMunicipios.remove(municipio);
	}
	
	/**
	 * Método para popular todas as Lists da tela
	 */
	private void populateLists(){
		if(this.getModel() != null){
			zonaDiretrizesEspecificas = this.getModel().getZonaDiretrizEspecificas();
			zonaMunicipios = this.getModel().getZonaMunicipios();
		}
	}
	
	/*
	 * GETTERS E SETTERS
	 */

	/**
	 * @return the zonaDiretrizEspecifica
	 */
	public ZonaDiretrizEspecifica getZonaDiretrizEspecifica() {
		return zonaDiretrizEspecifica;
	}

	/**
	 * @param zonaDiretrizEspecifica the zonaDiretrizEspecifica to set
	 */
	public void setZonaDiretrizEspecifica(
			ZonaDiretrizEspecifica zonaDiretrizEspecifica) {
		this.zonaDiretrizEspecifica = zonaDiretrizEspecifica;
	}

	/**
	 * @return the zonaDiretrizesEspecificas
	 */
	public List<ZonaDiretrizEspecifica> getZonaDiretrizesEspecificas() {
		return zonaDiretrizesEspecificas;
	}

	/**
	 * @param zonaDiretrizesEspecificas the zonaDiretrizesEspecificas to set
	 */
	public void setZonaDiretrizesEspecificas(
			List<ZonaDiretrizEspecifica> zonaDiretrizesEspecificas) {
		this.zonaDiretrizesEspecificas = zonaDiretrizesEspecificas;
	}

	/**
	 * @return the zonaMunicipio
	 */
	public ZonaMunicipio getZonaMunicipio() {
		return zonaMunicipio;
	}

	/**
	 * @param zonaMunicipio the zonaMunicipio to set
	 */
	public void setZonaMunicipio(ZonaMunicipio zonaMunicipio) {
		this.zonaMunicipio = zonaMunicipio;
	}

	/**
	 * @return the zonaMunicipios
	 */
	public List<ZonaMunicipio> getZonaMunicipios() {
		return zonaMunicipios;
	}

	/**
	 * @param zonaMunicipios the zonaMunicipios to set
	 */
	public void setZonaMunicipios(List<ZonaMunicipio> zonaMunicipios) {
		this.zonaMunicipios = zonaMunicipios;
	}
	
	public UploadedFile getShapeFileSHP() {
		return shapeFileSHP;
	}

	public void setShapeFileSHP(UploadedFile shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	public UploadedFile getShapeFileDBF() {
		return shapeFileDBF;
	}

	public void setShapeFileDBF(UploadedFile shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	public UploadedFile getShapeFileSHX() {
		return shapeFileSHX;
	}

	public void setShapeFileSHX(UploadedFile shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	/**
	 * @return the selectedDiretriz
	 */
	public ZonaDiretrizEspecifica getSelectedDiretriz() {
		return selectedDiretriz;
	}

	/**
	 * @param selectedDiretriz the selectedDiretriz to set
	 */
	public void setSelectedDiretriz(ZonaDiretrizEspecifica selectedDiretriz) {
		this.selectedDiretriz = selectedDiretriz;
	}
}