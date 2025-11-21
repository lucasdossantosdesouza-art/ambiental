package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.IBemApreendidoBO;
import br.gov.ms.imasul.siriema.domain.TipoBemApreendido;
import br.gov.ms.imasul.siriema.entity.BemApreendido;
import br.gov.ms.imasul.siriema.entity.DestinacaoBemApreendido;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.Unidade;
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
public class BemApreendidoMB extends BaseMB<BemApreendido> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB
	private IBemApreendidoBO bemApreendidoBO;
	
	@Inject
	private SearchPessoaMB searchPessoaMB;
	
	private Pessoa fielDepositario;
	
	private Pessoa pessoaAutuada;
	
	private TipoBemApreendido tipoBemApreendido;
	
	private String descricao;
	
	private Double quantidade;
	
	private Integer id = 0;

	private Unidade unidade;

	private String situacao;

	private Double valorAvaliacao;

	public Double getValorAvaliacao() {
		return valorAvaliacao;
	}

	public void setValorAvaliacao(Double valorAvaliacao) {
		this.valorAvaliacao = valorAvaliacao;
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public Unidade getUnidade() {
		return unidade;
	}

	public void setUnidade(Unidade unidade) {
		this.unidade = unidade;
	}

	public void setId(Integer id){
		this.id = id;
		this.model = bemApreendidoBO.findById(BemApreendido.class, id);
	}

	public Integer getId(){
		return this.id;
	}
	
	public Pessoa getFielDepositario() {
		return fielDepositario;
	}

	public void setFielDepositario(Pessoa fielDepositario) {
		this.fielDepositario = fielDepositario;
	}

	public Pessoa getPessoaAutuada() {
		return pessoaAutuada;
	}

	public void setPessoaAutuada(Pessoa pessoaAutuada) {
		this.pessoaAutuada = pessoaAutuada;
	}

	public TipoBemApreendido getTipoBemApreendido() {
		return tipoBemApreendido;
	}

	public void setTipoBemApreendido(TipoBemApreendido tipoBemApreendido) {
		this.tipoBemApreendido = tipoBemApreendido;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Double getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Double quantidade) {
		this.quantidade = quantidade;
	}

	public List<DestinacaoBemApreendido> getAllDestinacaoByBemApreendido() {
		return bemApreendidoBO.getDestinacaoBemApreendidos(model);
	}
	
	@Override
	public List<BemApreendido> getList() {
		if (list == null) {
			list = bemApreendidoBO.findAll();
		}
		return list;
	}
	
	@Override
	public void loadList() {
		list = bemApreendidoBO.findAll();
	}
	
	@SuppressWarnings("unchecked")
	public String search() {
		if (fielDepositario != null && !fielDepositario.toString().equals("")) {
			filters.put("termoApreensaoParalisacao.fielDepositario", fielDepositario);
		} else if (pessoaAutuada != null && !pessoaAutuada.toString().equals("")) {
			filters.put("termoApreensaoParalisacao.autoInfracao.laudoConstatacao.fiscalizacao.pessoaFiscalizada", pessoaAutuada);
		}
		
		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				list = bemApreendidoBO.findFiltered((Class<BemApreendido>)getModelInstance().getClass(), filters);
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
		fielDepositario = null;
		pessoaAutuada = null;
		searchPessoaMB.setAutoCompleteSelected(null);
		super.clearFilters();
	}
	
	@Override
	public String save() {
		try {
			if (tipoBemApreendido == null) {
				this.facesUtil.addErrorMessage(":principal:dialogEdit", "Tipo do Bem Apreendido - Preenchimento obrigatório.");
				return null;
			} else if (descricao == null || descricao.equals("")) {
				this.facesUtil.addErrorMessage(":principal:dialogEdit", "Descrição - Preenchimento obrigatório.");
				return null;
			} else if (quantidade == null) {
				this.facesUtil.addErrorMessage(":principal:dialogEdit", "Quantidade - Preenchimento obrigatório.");
				return null;
			} else if (quantidade != null && quantidade <= 0) {
				this.facesUtil.addErrorMessage(":principal:dialogEdit", "Quantidade inválida.");
				return null;
			} else if (unidade == null) {
				this.facesUtil.addErrorMessage(":principal:dialogEdit", "Unidade - Preenchimento obrigatório.");
				return null;
			}

			
			if (!bemApreendidoBO.validateSave(model, quantidade)) {
				this.facesUtil.addErrorMessage(":principal:dialogEdit", "Quantidade inválida. Já foi feita uma doação deste Bem Apreendido de uma quantidade maior que a informada.");
				return null;
			} else {
				model.setTipoBemApreendido(tipoBemApreendido);
				model.setDescricao(descricao);
				model.setQuantidade(quantidade);
				model.setUnidade(unidade);
				model.setValorAvaliacao(valorAvaliacao);
				model.setSituacao(situacao);
			}
			
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return null;
	}

}
				