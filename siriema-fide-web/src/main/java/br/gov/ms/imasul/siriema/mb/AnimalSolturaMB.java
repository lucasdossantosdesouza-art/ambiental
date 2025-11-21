package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.IAnimalSolturaBO;
import br.gov.ms.imasul.siriema.entity.AnimalSoltura;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.List;

/**
 * 
 */
@Named
@ConversationScoped
public class AnimalSolturaMB extends BaseMB<AnimalSoltura> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB
	private IAnimalSolturaBO animalSolturaBO;
	
	@Inject
	private SearchPessoaMB searchPessoaMB;
	
	private Pessoa soltura;
	
	private Pessoa pessoaAutuada;

	private String descricao;

	private Integer id = 0;

	public void setId(Integer id){
		this.id = id;
		this.model = animalSolturaBO.findById(AnimalSoltura.class, id);
	}

	public Pessoa getSoltura() { return soltura; }

	public void setSoltura(Pessoa soltura) { this.soltura = soltura; }

	public Integer getId(){
		return this.id;
	}

	public Pessoa getPessoaAutuada() {
		return pessoaAutuada;
	}

	public void setPessoaAutuada(Pessoa pessoaAutuada) {
		this.pessoaAutuada = pessoaAutuada;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	@Override
	public List<AnimalSoltura> getList() {
		if (list == null) {
			list = animalSolturaBO.findAll();
		}
		return list;
	}
	
	@Override
	public void loadList() {
		list = animalSolturaBO.findAll();
	}
	
	@SuppressWarnings("unchecked")
	public String search() {
		if (soltura != null && !soltura.toString().equals("")) {
			filters.put("termoApreensaoParalisacao.soltura", soltura);
		} else if (pessoaAutuada != null && !pessoaAutuada.toString().equals("")) {
			filters.put("termoApreensaoParalisacao.autoInfracao.laudoConstatacao.fiscalizacao.pessoaFiscalizada", pessoaAutuada);
		}
		
		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				list = animalSolturaBO.findFiltered((Class<AnimalSoltura>)getModelInstance().getClass(), filters);
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}

	@Override
	public void clearFilters() {
		soltura = null;
		pessoaAutuada = null;
		searchPessoaMB.setAutoCompleteSelected(null);
		super.clearFilters();
	}
	
	@Override
	public String save() {
		try {
			if (descricao == null || descricao.equals("")) {
				this.facesUtil.addErrorMessage(":principal:dialogEdit", "Descrição - Preenchimento obrigatório.");
				return null;
			}

			if (!animalSolturaBO.validateSave(model)) {
				this.facesUtil.addErrorMessage(":principal:dialogEdit", "Os campos estão nulos");
				return null;
			} else {
				model.setDescricao(descricao);
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return null;
	}

}
				