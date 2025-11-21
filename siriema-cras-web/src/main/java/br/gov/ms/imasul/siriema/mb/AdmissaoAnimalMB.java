package br.gov.ms.imasul.siriema.mb;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import net.sf.jasperreports.engine.JasperPrint;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IAdmissaoAnimalBO;
import br.gov.ms.imasul.siriema.bo.IAnimalBO;
import br.gov.ms.imasul.siriema.entity.AdmissaoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.Estado;
import br.gov.ms.imasul.siriema.entity.RecintoAnimal;
import br.gov.ms.imasul.siriema.entity.TipoMarcacaoAnimal;
import br.gov.ms.imasul.siriema.model.AnimalDataModel;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.ReportUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class AdmissaoAnimalMB extends BaseMB<AdmissaoAnimal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB
	IAdmissaoAnimalBO admissaoAnimalBO;
	
	@EJB private IAnimalBO animalBO;
	
	@Inject IBaseBO<RecintoAnimal> recintoAnimalBO;
	@Inject IBaseBO<TipoMarcacaoAnimal> tipoMarcacaoAnimalBO;
	
	Estado estadoPosse = new Estado();
	
	Estado estadoApreensao = new Estado();
	
	AnimalDataModel animalDataModel = new AnimalDataModel();
	
	List<AnimalDataModel> listAnimalDataModel = new ArrayList<AnimalDataModel>();
	
	private DualListModel<Animal> animalDualList;
	private List<Animal> animalSourceList = new ArrayList<Animal>();
	private List<Animal> animalTargetList = new ArrayList<Animal>();
	
	private List<RecintoAnimal> recintosAnimais;
	private List<TipoMarcacaoAnimal> tiposMarcacaoAnimal;
	private List<Animal> animais = new ArrayList<Animal>();
	
	private RecintoAnimal recintoAnimalInsercao;
	
	private String modoAdicaoAnimal = "novo";

	@Override
	public String viewNew() {
		super.beginConversation();
		carregarListasBusca();
		return super.viewNew();
	}
	
	private void carregarListasBusca(){
		recintosAnimais = recintoAnimalBO.findAll(RecintoAnimal.class);
		tiposMarcacaoAnimal = tipoMarcacaoAnimalBO.findAll(TipoMarcacaoAnimal.class);
	}
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} 
		
		listAnimalDataModel.clear();
		if (model.getMunicipioResponsavelPosse() != null) {
			estadoPosse = model.getMunicipioResponsavelPosse().getEstado();
		}
		if (model.getMunicipioApreensao() != null) {
			estadoApreensao = model.getMunicipioApreensao().getEstado();
		}
		return super.viewEdit();
	}

	public Estado getEstadoPosse() {
		return estadoPosse;
	}

	public void setEstadoPosse(Estado estadoPosse) {
		this.estadoPosse = estadoPosse;
	}

	public Estado getEstadoApreensao() {
		return estadoApreensao;
	}

	public void setEstadoApreensao(Estado estadoApreensao) {
		this.estadoApreensao = estadoApreensao;
	}

	public AnimalDataModel getAnimalDataModel() {
		return animalDataModel;
	}

	public void setAnimalDataModel(AnimalDataModel animalDataModel) {
		this.animalDataModel = animalDataModel;
	}

	public List<AnimalDataModel> getListAnimalDataModel() {
		return listAnimalDataModel;
	}

	public void setListAnimalDataModel(List<AnimalDataModel> listAnimalDataModel) {
		this.listAnimalDataModel = listAnimalDataModel;
	}
	
	public void addAnimalDataModel() {
		validacaoUtil.assertRequired(getAnimalDataModel().getEspecieAnimal(), "Espécie - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(getAnimalDataModel().getIdadeAdmissao(), "Idade - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(getAnimalDataModel().getSexo(), "Sexo - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(getAnimalDataModel().getEstadoSaudeAdmissao(), "Estado de Saúde - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(getAnimalDataModel().getQuantidade(), "Quantidade - Preenchimento obrigatório.");

		if (!validacaoUtil.isValid()) return;

		try {
			listAnimalDataModel.add(getAnimalDataModel());
			animalDataModel = new AnimalDataModel();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public void addAnimalDataModelSearch() {
		validacaoUtil.assertRequired(animalDualList.getTarget(), "Animais - Necessário ao menos um item.");
		
		if (!validacaoUtil.isValid()) return;
		
		for(Animal animal : animalDualList.getTarget()){
			AnimalDataModel animalDM = new AnimalDataModel();
			animalDM.setAdmissaoAnimal(animal.getAdmissaoAnimal());
			if(animal.getRecintoAdmissao() == null){
				animalDM.setRecintoAdmissao(recintoAnimalInsercao);
			}else{
				animalDM.setRecintoAdmissao(animal.getRecintoAdmissao());
			}
			animalDM.setEspecieAnimal(animal.getEspecieAnimal());
			animalDM.setEstadoSaudeAdmissao(animal.getEstadoSaudeAdmissao());
			animalDM.setId(animal.getId());
			animalDM.setIdadeAdmissao(animal.getIdadeAdmissao());
			animalDM.setNomeCompleto(animal.getNomeCompleto());
			animalDM.setPropriedadesAnimal(animal.getPropriedadesAnimal());
			animalDM.setSexo(animal.getSexo());
			animalDM.setQuantidade(1);
			
			listAnimalDataModel.add(animalDM);
		}
	}
	
	public void removeAnimalDataModel(AnimalDataModel animalDataModel){
		listAnimalDataModel.remove(animalDataModel);
	}
	
	@Override
	public String save() {
		try {
			admissaoAnimalBO.save(model, listAnimalDataModel);
			super.endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	public List<Animal> getAnimaisByAdmissaoAnimal() {
		return admissaoAnimalBO.getAnimais(model);
	}
	
	@Override
	public String lazySearch() {
		if (estadoApreensao != null) { 
			filters.put("estadoApreensao", estadoApreensao);
		}
		return super.lazySearch();
	}
	
	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(AdmissaoAnimal.class, admissaoAnimalBO, filters);
		}
	}
	
	@Override
	public void clearFilters() {
		estadoApreensao = null;
		super.clearFilters();
	}
	
	@Override
	public String delete() {
		try {
			admissaoAnimalBO.delete(model);
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null,e.getMessage());
			return viewDefault();
		} catch (EJBException e) {
			if (e.getCause() instanceof RollbackException) {
				this.facesUtil.addErrorMessage(null, "Este registro não pode ser excluído, pois pode estar associado a outro cadastro.");
			} else {
				e.printStackTrace();
				this.facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao excluir o registro. Favor verificar se ele não está associado a outro cadastro.");
			}
			return viewDefault();
		}

		//Definindo o model como null para que o crudBar desabilite o botão de excluir.
		model = null;

		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return viewDefault();
	}
	
	/**
	 * 
	 */
	public void validateImpressaoTermo() {
		if (this.model == null || !this.model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar uma Admissão para imprimir o termo.");
		}
	}
	
	/**
	 * Método para impressão do termo de depósito e guarda de animais.
	 */
	public void imprimirTermoAdmissao() {
		if (this.model != null && this.model.isPersistent()) {
			ReportUtil reportUtil = new ReportUtil();
			Connection conn = reportUtil.getConnection(); 
			try {
				JasperPrint print = admissaoAnimalBO.imprimirTermoAdmissao(reportUtil.getCaminhoArquivo(), this.model, conn);
				reportUtil.viewRelatorio("application/pdf", print);
			} catch (Exception e) {
				e.printStackTrace();
				this.facesUtil.addErrorMessage(null, e.getMessage());
			} finally {
				try {
					conn.close();
				} catch (SQLException e2) {
					this.facesUtil.addErrorMessage(null, e2.getMessage());	
				}
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para esta operação.");
		}
	}
	
	public void searchAnimal() {
		try {
			animais = animalBO.findFilteredAnimalSemAdmissao(filters);
			populateAnimalDualList();
		}catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());				
		}
	}
	
	private void populateAnimalDualList() {
		try {
			animalSourceList = animais;
			setAnimalDualList(new DualListModel<Animal>(animalSourceList, animalTargetList));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Animal em manejoAnimalMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Animal em manejoAnimalMB");
		}
	}
	
	/**
	 * Método para renderizar panel na tela de admissão animal
	 * @param
	 * @return Boolean (true para novo animal e false para animal cadastrado)
	 */
	public Boolean verificaModoAdicaoAnimal(){
		if(this.modoAdicaoAnimal != null){
			if(this.modoAdicaoAnimal.equals("novo")){
				return true;
			}else{
				return false;
			}
		}else{
			return true;
		}
	}

	public String getModoAdicaoAnimal() {
		return modoAdicaoAnimal;
	}

	public void setModoAdicaoAnimal(String modoAdicaoAnimal) {
		this.modoAdicaoAnimal = modoAdicaoAnimal;
	}

	public List<RecintoAnimal> getRecintosAnimais() {
		return recintosAnimais;
	}

	public List<TipoMarcacaoAnimal> getTiposMarcacaoAnimal() {
		return tiposMarcacaoAnimal;
	}

	public List<Animal> getAnimais() {
		return animais;
	}
	
	/**
	 * @return the animalDualList
	 */
	public DualListModel<Animal> getAnimalDualList() {		
		if (animalDualList == null) {
			populateAnimalDualList();
		}
		return animalDualList;
	}

	/**
	 * @param animalDualList the animalDualList to set
	 */
	public void setAnimalDualList(DualListModel<Animal> animalDualList) {
		this.animalDualList = animalDualList;
	}

	public RecintoAnimal getRecintoAnimalInsercao() {
		return recintoAnimalInsercao;
	}

	public void setRecintoAnimalInsercao(RecintoAnimal recintoAnimalInsercao) {
		this.recintoAnimalInsercao = recintoAnimalInsercao;
	}
	
}
