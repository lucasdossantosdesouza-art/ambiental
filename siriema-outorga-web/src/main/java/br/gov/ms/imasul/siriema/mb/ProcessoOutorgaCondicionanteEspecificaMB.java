
package br.gov.ms.imasul.siriema.mb;

import java.util.*;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import br.gov.ms.imasul.siriema.bo.IProcessoAdministrativoBO;
import br.gov.ms.imasul.siriema.bo.ProcessoAdministrativoBO;
import br.gov.ms.imasul.siriema.entity.*;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.SortOrder;

import br.gov.ms.imasul.siriema.bo.IProcessoOutorgaCondicionanteEspecificaBO;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class ProcessoOutorgaCondicionanteEspecificaMB extends BaseMB<ProcessoAdministrativoCondicionanteEspecifica> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@EJB IProcessoOutorgaCondicionanteEspecificaBO processoOutorgaCondicionanteEspecificaBO;

	@Inject AnaliseOutorgaMB analiseOutorgaMB;
	@Inject SecurityMB security;

	private BaseLazyDataModel<ProcessoAdministrativoCondicionanteEspecifica> lazyListByProcessoAdministrativo;
	private Outorga outorga;

	private List<String> processosCondicionantesToReorder = new ArrayList<>();

	private HashMap<String, ProcessoAdministrativoCondicionanteEspecifica> mapProcessoAdminitrativoCondicionante = new HashMap<>();

    @Override
	public String viewDefault() {
		return "/outorga/condicionanteespecifica/default?faces-redirect=true";
	}

	public String viewAnalise() {
		return "/outorga/analise/analise?faces-redirect=true";
	}

	public String viewDefaultAnalise() {
		return "/outorga/analise/default?faces-redirect=true";
	}

	@Override
	public String cancel() {
		return viewDefault();
	}

	@Override
	public String save() {
		try {
			model.setResponsavelCriacao((PessoaFisica) security.getLoggedIn());
			model = processoOutorgaCondicionanteEspecificaBO.saveCondicionante(getOutorga(), model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefault();
	}

	@Override
	public String delete() {

		Boolean gerenteGRH = false;
		for(GrupoAlternativo grupoAlternativo : getTecnico().getUser().getGrupoAlternativos()) {
			if(grupoAlternativo.getGrupo().getName().equals("Gerente GRH")) {
				gerenteGRH = true;
			}
		}

		if(!getTecnico().equals(model.getResponsavelCriacao()) && !gerenteGRH){
			facesUtil.addErrorMessage("dialogVercondicionanteMensagem", "Somente o técnico responsável pela criação da Condicionante pode exclui-la.");
			return null;
		}

		try {
			processoOutorgaCondicionanteEspecificaBO.deleteCondicionante(model);
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
			return viewDefault();
		} catch (EJBException e) {
			RollbackException re = (RollbackException) e.getCause();
			if (re != null) {
				this.facesUtil.addErrorMessage(null, "Não foi possível excluir o registro selecionado. A associação com algum outro cadastro pode estar impedindo a realização desta ação.");
			} else {
				this.facesUtil.addErrorMessage(null, e.getMessage());
			}
			return viewDefault();
		}
		model = null;

		FacesUtil.getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return viewDefault();
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(ModeloPendencia.class, processoOutorgaCondicionanteEspecificaBO, filters);
		}
	}

	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<ProcessoAdministrativoCondicionanteEspecifica>() {

			/**
			 *
			 */
			private static final long serialVersionUID = 1L;

			@SuppressWarnings("deprecation")
			@Override
			public List<ProcessoAdministrativoCondicionanteEspecifica> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filterss) {
				try {
					datasource = processoOutorgaCondicionanteEspecificaBO.findFiltered(ProcessoAdministrativoCondicionanteEspecifica.class, startingAt, maxPerPage, filters, getSortOrder(sortOrder), sortField);
					if (getRowCount() == 0) {
						setRowCount(processoOutorgaCondicionanteEspecificaBO.getRowCountFiltered(filters, ProcessoAdministrativoCondicionanteEspecifica.class).intValue());
					}
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}

				setPageSize(maxPerPage);

				return datasource;
			}
		};
	}

	public BaseLazyDataModel<ProcessoAdministrativoCondicionanteEspecifica> getLazyListByProcessoAdministrativo() {
		beginConversation();

		if (lazyListByProcessoAdministrativo == null) {
			lazyListByProcessoAdministrativo = new BaseLazyDataModel<ProcessoAdministrativoCondicionanteEspecifica>() {

				/**
				 *
				 */
				private static final long serialVersionUID = 1L;

				@Override
				public List<ProcessoAdministrativoCondicionanteEspecifica> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {

					datasource = processoOutorgaCondicionanteEspecificaBO.findByProcessoAdministrativo(getOutorga(),
																		 new DefaultSorting().sort(sortField, sortOrder.name()),
																		 new DefaultPaging(startingAt, maxPerPage));

					setRowCount(processoOutorgaCondicionanteEspecificaBO.getRowCountByProcessoAdministrativo(getOutorga()).intValue());


					setPageSize(maxPerPage);

					return datasource;
				}
			};
		}
		return lazyListByProcessoAdministrativo;
	}

	public CondicionanteEspecificaAnaliseTecnicaOutorga getCondicionanteEspecificaAnaliseTecnicaOutorga() {
		return processoOutorgaCondicionanteEspecificaBO.findCondicionanteAnaliseTecnicaByCondicionante(model);
	}

	public Outorga getOutorga() {
		if(outorga == null) {
			setOutorga(analiseOutorgaMB.getModel());
		}
		return outorga;
	}

	public void setOutorga(Outorga outorga) {
		this.outorga = outorga;
	}

	public void setLazyListByProcessoAdministrativo(
			BaseLazyDataModel<ProcessoAdministrativoCondicionanteEspecifica> lazyListByProcessoAdministrativo) {
		this.lazyListByProcessoAdministrativo = lazyListByProcessoAdministrativo;
	}

	public PessoaFisica getTecnico(){
		return (PessoaFisica)security.getLoggedIn();
	}

	public List<String> getProcessosCondicionantesToReorder() {
		return processosCondicionantesToReorder;
	}

	public void setProcessosCondicionantesToReorder(List<String> processosCondicionantesToReorder) {
		this.processosCondicionantesToReorder = processosCondicionantesToReorder;
	}

	private void limparListasReorder() {
		processosCondicionantesToReorder = new ArrayList<>();
		mapProcessoAdminitrativoCondicionante.clear();
	}

	public void viewOrder() {
		limparListasReorder();
		for (ProcessoAdministrativoCondicionanteEspecifica processoAdministrativoCondicionanteEspecifica : lazyListByProcessoAdministrativo ) {
			processosCondicionantesToReorder.add(processoAdministrativoCondicionanteEspecifica.getDescricao());
			mapProcessoAdminitrativoCondicionante.put(processoAdministrativoCondicionanteEspecifica.getDescricao(), processoAdministrativoCondicionanteEspecifica);
		}
	}

	public void saveNewOrderProcessoAdministrativoCondicionanteEspecifica() {
		int i = 1;

		for (String descricao : processosCondicionantesToReorder) {
		    ProcessoAdministrativoCondicionanteEspecifica processoAdministrativoCondicionanteEspecifica = mapProcessoAdminitrativoCondicionante.get(descricao);
            if (processoAdministrativoCondicionanteEspecifica != null) {
                processoAdministrativoCondicionanteEspecifica.setOrdem(i);
                i++;
                processoOutorgaCondicionanteEspecificaBO.saveCondicionante(getOutorga(), processoAdministrativoCondicionanteEspecifica);
            }
        }
	}

	public HashMap<String, ProcessoAdministrativoCondicionanteEspecifica > getMapProcessoAdminitrativoCondicionante() {
		return mapProcessoAdminitrativoCondicionante;
	}

	public void setMapProcessoAdminitrativoCondicionante(HashMap<String, ProcessoAdministrativoCondicionanteEspecifica> mapProcessoAdminitrativoCondicionante) {
		this.mapProcessoAdminitrativoCondicionante = mapProcessoAdminitrativoCondicionante;
	}
}
				