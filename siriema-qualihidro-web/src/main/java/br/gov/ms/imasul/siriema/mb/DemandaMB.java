
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.el.ELContext;
import javax.enterprise.context.ConversationScoped;
import javax.faces.FacesException;
import javax.faces.context.FacesContext;
import javax.inject.Named;

import org.primefaces.event.SelectEvent;
import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IDemandaBO;
import br.gov.ms.imasul.siriema.bo.IGrupoParametroBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IPontoMonitoramentoBO;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.Demanda;
import br.gov.ms.imasul.siriema.entity.DemandaCliente;
import br.gov.ms.imasul.siriema.entity.DemandaGrupoParametro;
import br.gov.ms.imasul.siriema.entity.GrupoParametro;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 *
 */
@Named
@ConversationScoped
public class DemandaMB extends BaseMB<Demanda> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@EJB
	private IGrupoParametroBO grupoParametroBO;

	@EJB
	private IDemandaBO demandaBO;

	@EJB
	private IPontoMonitoramentoBO pontoMonitoramentoBO;

	private List<DemandaCliente> clientes = new ArrayList<DemandaCliente>();

	private DualListModel<GrupoParametro> grupoParametroDualList = new DualListModel<GrupoParametro>();

	private List<GrupoParametro> grupoParametroSourceList = new ArrayList<GrupoParametro>();

	private List<GrupoParametro> grupoParametroTargetList = new ArrayList<GrupoParametro>();

	@EJB
	private IPessoaBO pessoaBO;

	private String tipoPessoa;

	private PessoaFisica pessoa;

	private PessoaJuridica pessoaJuridica;
	
	//Essa é a coleta que veio do Plano de Monitoramento, para associar a nova Demanda ao Ponto de Monitoramento.
	private Coleta coletaPlanoMonitoramento;

	@Override
	public List<Demanda> getList() {
		super.orderListBy = "nome";
		return super.getList();
	}

	@Override
	public String viewNew() {
		beginConversation();
		return super.viewNew();
	}

	@Override
	public String viewEdit() {
		try {
			setupModel();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		return super.viewEdit();
	}

	@Override
	public String viewDetail() {
		try {
			setupModel();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		return super.viewDetail();
	}

	public String viewLocalizar() {
		beginConversation();
		return "localizar?faces-redirect=true";
	}

	@Override
	public String save() {
		try {
			demandaBO.save(model, grupoParametroDualList.getTarget(), clientes, coletaPlanoMonitoramento);
			return viewDefaultRedirect();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public String saveDemandaPlanoMonitoramento() {
		try {
			demandaBO.save(model, grupoParametroDualList.getTarget(), clientes, coletaPlanoMonitoramento);
			setModel(model);

			FacesContext fc = FacesContext.getCurrentInstance();
			PlanoMonitoramentoMB bean;

			try {
				ELContext elContext = fc.getELContext();
				bean = (PlanoMonitoramentoMB)elContext.getELResolver().getValue(elContext, null, "planoMonitoramentoMB");
			} catch (RuntimeException e) {
				throw new FacesException(e.getMessage(), e);
			}
			if (bean == null) {
				throw new FacesException("Managed bean with name 'planoMonitoramentoMB' was not found. Check your faces-config.xml or @ManagedBean annotation.");
			}
			bean.setPassoAtual(bean.getTabDemandas());
			bean.setDemanda(model);
			return "/qualihidro/planomonitoramento/new.xhtml?cid="+getConversation().getId()+"&faces-redirect=true";
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}

	public void resetMB() {
		if (model != null) {
				model = getModelInstance();
				grupoParametroDualList = new DualListModel<GrupoParametro>();
				clientes = new ArrayList<DemandaCliente>(); 
		}
	}

	/**
	 * Método para inicialização das variáveis, carregando seus valores a partir do model.
	 */
	private void setupModel() {
		if(model != null){
			try {
				clientes = demandaBO.getDemandaClientes(model);
				populateGrupoParametrosDualList();
			} catch (SGIException e) {
				facesUtil.addMessage(e);
			}
		}
	}

	public DualListModel<GrupoParametro> getGrupoParametroDualList() {
		try {
			grupoParametroSourceList = grupoParametroBO.findAll(GrupoParametro.class, "nome");
			grupoParametroSourceList.removeAll(grupoParametroTargetList);

			grupoParametroDualList.setSource(grupoParametroSourceList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}

		return grupoParametroDualList;
	}

	public void setGrupoParametroDualList(DualListModel<GrupoParametro> grupoParametros) {
		this.grupoParametroDualList = grupoParametros;
	}

	public void onTransferGrupoParametro(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!grupoParametroTargetList.contains(item)) {
				grupoParametroTargetList.add((GrupoParametro) item);
			} else {
				grupoParametroTargetList.remove((GrupoParametro) item);
			}
		}
		grupoParametroDualList.setTarget(grupoParametroTargetList);
    }

	private void populateGrupoParametrosDualList() {
		try {

			grupoParametroSourceList = grupoParametroBO.findAll(GrupoParametro.class);

			List<DemandaGrupoParametro> listaGrupos = demandaBO.getDemandaGrupoParametros(this.getModel());
			for (DemandaGrupoParametro gpm : listaGrupos) {
				grupoParametroTargetList.add(gpm.getGrupoParametro());
			}

			grupoParametroSourceList.removeAll(grupoParametroTargetList);
			grupoParametroDualList = new DualListModel<GrupoParametro>(grupoParametroSourceList, grupoParametroTargetList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	/**
	 * @param clientes the clientes to set
	 */
	public void setClientes(List<DemandaCliente> clientes) {
		this.clientes = clientes;
	}

	public String getTipoPessoa() {
		return tipoPessoa;
	}

	public void setTipoPessoa(String tipoPessoa) {
		this.tipoPessoa = tipoPessoa;
	}

	public PessoaFisica getPessoa() {
		return pessoa;
	}

	public void setPessoa(PessoaFisica pessoa) {
		this.pessoa = pessoa;
	}

	public PessoaJuridica getPessoaJuridica() {
		return pessoaJuridica;
	}

	public void setPessoaJuridica(PessoaJuridica pessoaJuridica) {
		this.pessoaJuridica = pessoaJuridica;
	}

	/**
	 * @return the clientes
	 */
	public List<DemandaCliente> getClientes() {
		return clientes;
	}

	/**
	 * Método para setar o objeto pessoa na seleção do componente
	 * @param event
	 */
	public void handleSelectPessoaFisica(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			pessoa = (PessoaFisica) event.getObject();

		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar o cliente.");
		}
	}

	public void handleSelectPessoaJuridica(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			pessoaJuridica = (PessoaJuridica) event.getObject();

		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar o cliente.");
		}
	}

	public void addRowCliente() {
		try {
			DemandaCliente obj = new DemandaCliente();
			if (getTipoPessoa().equals("CPF")) {
				validacaoUtil.assertRequired(pessoa, "CPF - Preenchimento obrigatório");

				if (!validacaoUtil.isValid()) return;

				obj.setPessoa(pessoa);

			} else {
				validacaoUtil.assertRequired(pessoaJuridica, "CNPJ - Preenchimento obrigatório");

				if (!validacaoUtil.isValid()) return;
				obj.setPessoa(pessoaJuridica);

			}

			demandaBO.validateAddCliente(obj, clientes);

			clientes.add(obj);
			pessoa = null;
			pessoaJuridica = null;

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}

	}

	public String deleteRowCliente(DemandaCliente obj) {
		clientes.remove(obj);
		return null;
	}

	/**
	 * Método para recuperar o cadastro de pessoa
	 * @param numeroIdentificacao
	 * @return List<Pessoa>
	 */
	public List<Pessoa> autoComplete(String numeroIdentificacao) {
		try {
			String numero = numeroIdentificacao.trim().replace("_", "").replace(".", "");

			if (numero.length() > 9) {
				List<Pessoa> listPessoaFisica = pessoaBO.autoComplete(numeroIdentificacao+"%");

				if (listPessoaFisica != null && listPessoaFisica.size() > 0) {
					return listPessoaFisica;
				} else {
					this.facesUtil.addWarningMessage(null, "Cadastro não encontrado no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar responsável técnico.");
			return null;
		}
	}

	/**
	 * Método para recuperar uma Demanda
	 * @param nome
	 * @return List<Demanda>
	 */
	public List<Demanda> autoCompleteDemanda(String nome) {
		try {

			List<Demanda> listDemandas = demandaBO.autoCompleteDemanda(nome);

			if (listDemandas != null && listDemandas.size() > 0) {
				return listDemandas;
			} else {
				return null;
			}

		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar Demandas.");
			return null;
		}
	}

	public Coleta getColetaPlanoMonitoramento() {
		return coletaPlanoMonitoramento;
	}

	public void setColetaPlanoMonitoramento(Coleta coletaPlanoMonitoramento) {
		this.coletaPlanoMonitoramento = coletaPlanoMonitoramento;
	}

}