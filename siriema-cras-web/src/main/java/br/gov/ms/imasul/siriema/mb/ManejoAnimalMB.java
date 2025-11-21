
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.el.ELContext;
import javax.el.ExpressionFactory;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IAnimalBO;
import br.gov.ms.imasul.siriema.bo.IManejoAnimalBO;
import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.EspecieNomeVulgar;
import br.gov.ms.imasul.siriema.entity.ManejoAnimal;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;

/**
 * 
 */
@Named
@ConversationScoped
public class ManejoAnimalMB extends BaseMB<ManejoAnimal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Atributos para manipular a DualList de Animal
	 */
	@EJB private IAnimalBO animalBO;
	private DualListModel<Animal> animalDualList;
	private List<Animal> animalSourceList = new ArrayList<Animal>();
	private List<Animal> animalTargetList = new ArrayList<Animal>();
	
	private List<Animal> animais = new ArrayList<Animal>();
	
	private Animal selectedAnimal;
	private Animal[] selectedAnimais;
	private List<Animal> listAnimais = new ArrayList<>();
	
	private EspecieNomeVulgar especieNomeVulgar;
	
	@Inject
	PessoaFisicaMB pessoaFisicaMB;
	
	private CommandButton detalhesButton;
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Inject
	SecurityMB securityMB;
	
	private Boolean presenteCRAS = true;
	
	/**
	 * Método para popular a DualList de Animal
	 */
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

	/**
	 * @return the animais
	 */
	public List<Animal> getAnimais() {
		return animais;
	}

	/**
	 * @param animais the animais to set
	 */
	public void setAnimais(List<Animal> animais) {
		this.animais = animais;
	}
	
	public void searchAnimal() {
		filters.remove("propriedadesAnimal.presenteCRAS");		
		boolean vazio = true;
		for (Object value : filters.values()) {
			if (value != null && !"".equals(value)) {
				vazio = false;
			}
		}		
		filters.put("propriedadesAnimal.presenteCRAS", getPresenteCRAS());
		if (!vazio) {
			try {
				animais = animalBO.findFilteredManejo(filters);
				populateAnimalDualList();
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());				
			}			
		}
	}

	public Animal getSelectedAnimal() {
		return selectedAnimal;
	}

	public void setSelectedAnimal(Animal selectedAnimal) {
		this.selectedAnimal = selectedAnimal;
	}
	
	public PessoaFisica getSessionTecnico() throws SGIException {
		return pessoaFisicaMB.getSessionPessoaFisica();
	}

	/**
	 * @return the especieNomeVulgar
	 */
	public EspecieNomeVulgar getEspecieNomeVulgar() {
		return especieNomeVulgar;
	}

	/**
	 * @param especieNomeVulgar the especieNomeVulgar to set
	 */
	public void setEspecieNomeVulgar(EspecieNomeVulgar especieNomeVulgar) {
		this.especieNomeVulgar = especieNomeVulgar;
	}

	
	public CommandButton getDetalhesButton() {
		return detalhesButton;
	}

	public void setDetalhesButton(CommandButton detalhesButton) {
		this.detalhesButton = detalhesButton;
	}

	@SuppressWarnings("static-access")
	public void onRowSelect(SelectEvent event) {
		TipoManejoAnimal tipoManejo = model.getTipoManejo();
		String tipoManejoMB  = tipoManejo.getMb();		
		
		ELContext elContext = facesUtil.getFacesContext().getCurrentInstance().getELContext();
        ExpressionFactory expFact = facesUtil.getFacesContext().getCurrentInstance().getApplication().getExpressionFactory();
        
        detalhesButton.setActionExpression(expFact.createMethodExpression(elContext, "#{" + tipoManejoMB + ".viewDetail(manejoAnimalMB.model)}", String.class, new Class[0]));
    }  

	public Boolean getPresenteCRAS() {
		return presenteCRAS;
	}

	public void setPresenteCRAS(Boolean presenteCRAS) {
		this.presenteCRAS = presenteCRAS;
	}
	
	public void preRenderViewDefault() {
		securityMB.check("MOD_MANEJOANIMAL",false,"VIEW");
		beginConversation();
	}
	
	/**
	 * @return the selectedAnimais
	 */
	public Animal[] getSelectedAnimais() {
		return selectedAnimais;
	}

	/**
	 * @param selectedAnimais the selectedAnimais to set
	 */
	public void setSelectedAnimais(Animal[] selectedAnimais) {
		this.selectedAnimais = selectedAnimais;
	}
	
	public void addAnimalSelecionado(){	
		try{
			for(Animal animal : selectedAnimais){
				if(listAnimais.contains(animal)){
					facesUtil.addErrorMessage(null, "Um dos animais selecionados ja estão na lista.");
					return;
				} else {
					listAnimais.add(animal);
				}
			}
			selectedAnimais = null;
			selectedAnimal = new Animal();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public void deleteAnimalSelecionado(Animal animal) {
		if(listAnimais.contains(animal))
			listAnimais.remove(animal);
	}

	public List<Animal> getListAnimais() {
		return listAnimais;
	}

	public void setListAnimais(List<Animal> listAnimais) {
		this.listAnimais = listAnimais;
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(ManejoAnimal.class, manejoAnimalBO, filters);
		}
	}
	
	public List<PessoaFisica> autoCompleteByNomeAndCentroInformacaoIsCRAS(String nomeTecnico) {
		try {
			if (nomeTecnico.length() > 2) {
				List<PessoaFisica> listTecnicos = manejoAnimalBO.autoCompleteByNomeAndCentroInformacaoIsCRAS(nomeTecnico);

				if (listTecnicos != null && listTecnicos.size() > 0) {
					return listTecnicos;
				} else {
					this.facesUtil.addInfoMessage(null, "Técnico não encontrado no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar cadastro de técnicos.");
			return null;
		}
	}

}
				