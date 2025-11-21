package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IEspecieAnimalBO;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.EspecieAnimal;
import br.gov.ms.imasul.siriema.entity.EspecieNomeVulgar;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class EspecieAnimalMB extends BaseMB<EspecieAnimal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB
	private IEspecieAnimalBO especieAnimalBO;
	
	private EspecieNomeVulgar especieNomeVulgar = new EspecieNomeVulgar();
	private List<EspecieNomeVulgar> especieNomesVulgares = new ArrayList<EspecieNomeVulgar>();
	
	public EspecieNomeVulgar getEspecieNomeVulgar() {
		return especieNomeVulgar;
	}
	public void setEspecieNomeVulgar(EspecieNomeVulgar especieNomeVulgar) {
		this.especieNomeVulgar = especieNomeVulgar;
	}
	
	public List<EspecieNomeVulgar> getEspecieNomesVulgares() {
		return especieNomesVulgares;
	}
	public void setEspecieNomesVulgares(List<EspecieNomeVulgar> especieNomesVulgares) {
		this.especieNomesVulgares = especieNomesVulgares;
	}
	
	@Override
	public List<EspecieAnimal> getList() {
		super.orderListBy = "nomeCientifico";
		return super.getList();
	}
	@Override
	public String viewNew() {
		super.beginConversation();
		return super.viewNew();
	}
		
	@Override
	public String viewEdit() {
		setupModel();
		return super.viewEdit();
	}
	
	@Override
	public String viewDetail() {
		setupModel();
		return super.viewDetail();
	}
	
	
	
	/**
	 * Método para inicialização das variáveis, carregando seus valores a partir do model.
	 */
	private void setupModel(){
		try {
			especieNomesVulgares = especieAnimalBO.getEspecieNomeVulgares(model);
		} catch (SGIException e) {
			e.printStackTrace();
		}
	}
	
	public List<EspecieNomeVulgar> getEspecieNomesVulgares(EspecieAnimal especieAnimal) {
		try {
			return especieAnimalBO.getEspecieNomeVulgares(especieAnimal);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return null;
	}
	
	@Override
	public String save() {
		try {
			especieAnimalBO.save(model,	especieNomesVulgares);
			if (!getConversation().isTransient()) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	public void addNomeVulgar() {
		if (getEspecieNomeVulgar().getNome() != null) {
			getEspecieNomeVulgar().setNome(getEspecieNomeVulgar().getNome().trim());
		}
		validacaoUtil.assertRequired(getEspecieNomeVulgar().getNome(), "Nome Vulgar - Preenchimento obrigatório.");

		if (!validacaoUtil.isValid()) return;

		try {
			especieAnimalBO.validateAddEspecieNomesVulgares(getEspecieNomeVulgar(), especieNomesVulgares);
			especieNomesVulgares.add(getEspecieNomeVulgar());
			especieNomeVulgar = new EspecieNomeVulgar();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public void removeNomeVulgar(EspecieNomeVulgar nomeVulgarRemover){
		try {
			List<Animal> animais = especieAnimalBO.checkThisNomeVulgarAnimal(nomeVulgarRemover);
			if (animais.isEmpty()) {
				especieNomesVulgares.remove(nomeVulgarRemover);
			} else {
				this.facesUtil.addErrorMessage(null, "Não é possível remover este Nome Vulgar pois o mesmo está associado a um ou mais Animais.");
			}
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
				list = especieAnimalBO.findFiltered((Class<EspecieAnimal>)getModelInstance().getClass(), filters);
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}
	
	public List<EspecieNomeVulgar> autoCompleteByNomeVulgar(String nome) {
		try {
			if (nome.length() > 2) {
				List<EspecieNomeVulgar> lista = especieAnimalBO.autoCompleteByNomeVulgar(nome);

				if (lista != null && lista.size() > 0) {
					return lista;
				} else {
					this.facesUtil.addInfoMessage(null, "Espécie não encontrada no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar espécie.");
			return null;
		}
	}
	
}
				