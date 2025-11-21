package br.gov.ms.imasul.siriema.mb;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import net.sf.jasperreports.engine.JasperPrint;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.collections.CollectionUtils;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IAmostraBO;
import br.gov.ms.imasul.siriema.bo.IColetaBO;
import br.gov.ms.imasul.siriema.bo.IColetaParametroMonitoramentoBO;
import br.gov.ms.imasul.siriema.bo.ICorpoDaguaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaFisicaBO;
import br.gov.ms.imasul.siriema.bo.IPlanoMonitoramentoBO;
import br.gov.ms.imasul.siriema.bo.IPontoMonitoramentoBO;
import br.gov.ms.imasul.siriema.bo.ITecnicoBO;
import br.gov.ms.imasul.siriema.datamodel.AmostraDataModel;
import br.gov.ms.imasul.siriema.datamodel.DemandaDataModel;
import br.gov.ms.imasul.siriema.datamodel.GrupoParametroMonitoramentoDataModel;
import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.domain.SituacaoPlanoMonitoramento;
import br.gov.ms.imasul.siriema.entity.Amostra;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.ColetaDemanda;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ColetaTecnico;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.Demanda;
import br.gov.ms.imasul.siriema.entity.GrupoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PlanoMonitoramento;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.annotation.Ucca;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.PrimefacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class PlanoMonitoramentoMB extends BaseMB<PlanoMonitoramento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final int TAB_DADOSGERAIS = 0;
	private static final int TAB_PONTOS = 1;
	private static final int TAB_DEMANDAS = 2;
	private static final int TAB_PARAMETROS = 3;
	private static final int TAB_AMOSTRAS = 4;
	private static final int TAB_RESUMO = 5;
	
	@EJB private IAmostraBO amostraBO;
	
	@EJB private IColetaBO coletaBO;
	
	@EJB private IPlanoMonitoramentoBO planoMonitoramentoBO;
	
	@EJB private IColetaParametroMonitoramentoBO coletaParamentroMonitoramentoBO;
	
	private PontoMonitoramento[] selectedPontosMonitoramento;
	
	private GrupoParametroMonitoramento[] selectedParametrosMonitoramento;
	
	private List<PontoMonitoramento> listPontosMonitoramento = new LinkedList<PontoMonitoramento>();

	private int activeTab = TAB_DADOSGERAIS;
	
	private boolean localizarPontos = true;
	
	private boolean pontosNaoDefinidos = false;
	
	private boolean edit = false;
	
	private Integer quantidadeColetas = 0;
	
	private Demanda demanda = new Demanda();
	
	private Map<Integer, DemandaDataModel> demandasPlano =  new Hashtable<Integer, DemandaDataModel>();
	
	private List<ColetaDemanda> coletaDemandas = new ArrayList<ColetaDemanda>();
	
	private Map<Integer, GrupoParametroMonitoramentoDataModel> parametrosColeta = new Hashtable<Integer, GrupoParametroMonitoramentoDataModel>();
	
	private Map<Integer, GrupoParametroMonitoramentoDataModel> parametrosColetaCopy = new Hashtable<Integer, GrupoParametroMonitoramentoDataModel>();
	
	private List<ColetaParametroMonitoramento> coletaParametros = new ArrayList<ColetaParametroMonitoramento>();
	
	private List<String> listPontoMonitoramentoToReorder = new ArrayList<String>();
	
	private boolean tipoPlanoDefinido = false;
	private boolean copiar;
	
	List<Coleta> coletasPlanoMonitoramento = new ArrayList<Coleta>();
	
	List<Coleta> coletasPlanoMonitoramentoLaboratorio = new ArrayList<Coleta>();
	
	@Inject 
	private PessoaFisicaMB pessoaFisicaMB;
	
	@Inject
	private SecurityMB securityMB;
	
	@Inject
	private DemandaLocalizarMB demandaLocalizarMB;
	
	@EJB
	private ITecnicoBO tecnicoBO;
	
	private Integer passoAtual;
	
	private Boolean shouldChangeSituacaoIncompleto = true;
	
	@EJB
	private ICorpoDaguaBO corpoDaguaBO;
	
	@EJB
	private IPontoMonitoramentoBO pontoMonitoramentoBO;
	
	@EJB 
	IPessoaFisicaBO pessoaFisicaBO;
	
	private PessoaFisica responsavelColeta;
	
	private String cpfResponsavelColeta = new String();
	
	private Pessoa unidadeColetora;
	
	private CorpoDagua corpoDagua;	
	
	private Amostra amostra = new Amostra();
	
	private List<Coleta> coletasParaReplicacaoAmostra = new ArrayList<>();
	private Coleta[] coletasParaReplicacaoAmostraSelected;
	
	public String getResponsavelImprimirColetas() {
		return responsavelImprimirColetas;
	}

	public void setResponsavelImprimirColetas(String responsavelImprimirColetas) {
		this.responsavelImprimirColetas = responsavelImprimirColetas;
	}

	private List<ColetaTecnico> outrosTecnicos = new ArrayList<ColetaTecnico>();
	
	private PessoaFisica tecnicoImprimirColetas;
	
	private ColetaTecnico coletaTecnico = new ColetaTecnico();
	
	
	private String responsavelImprimirColetas = "IMASUL";
	
	private String tipoUnidadeColedora = "CPF";
	
	@Inject @Ucca
	private CentroInformacao ucca;

	public List<ColetaTecnico> getOutrosTecnicos() {
		return outrosTecnicos;
	}

	public void setOutrosTecnicos(List<ColetaTecnico> outrosTecnicos) {
		this.outrosTecnicos = outrosTecnicos;
	}

	public void setupModel() {
		if (model.getPassoAtual() != null) {
			setPassoAtual(model.getPassoAtual());
		}
		
		listPontosMonitoramento = planoMonitoramentoBO.getPontosMonitoramento(model);
		quantidadeColetas = getQuantidadeColetasPlanoMonitoramento(model);
		tipoPlanoDefinido = (getColetasPlanoMonitoramento().size() > 0);
		
		initHashMaps();
		
		setSelectedDemandasPrincipais();
		setColetasPlanoMonitoramentoLaboratorio(getColetasPlanoMonitoramentoLaboratorio(this.model));
		
		if (listPontosMonitoramento.size() == 0 && quantidadeColetas > 0) {
			localizarPontos = false;
			pontosNaoDefinidos = true;
		}
		
		if (pontosNaoDefinidos) {
			List<Coleta> coletasPlanoMonitoramento = getColetasPlanoMonitoramento();		
			if (!coletasPlanoMonitoramento.isEmpty()) {
				List<Demanda> demandasColeta = planoMonitoramentoBO.getDemandasColeta(coletasPlanoMonitoramento.get(0));
				if (!demandasColeta.isEmpty()) {
					demanda = demandasColeta.get(0);
				} else {
					demanda = null;
				}
			}
			setSelectedParametrosMonitoramentoPontosNaoDefinidos();
		} else {
			initHashParametrosColetaCopy();
		}

	}
	
	public boolean isLocalizarPontos() {
		return localizarPontos;
	}

	public void setLocalizarPontos(boolean localizarPontos) {
		this.localizarPontos = localizarPontos;
	}

	public boolean isPontosNaoDefinidos() {
		return pontosNaoDefinidos;
	}

	public void setPontosNaoDefinidos(boolean pontosNaoDefinidos) {
		this.pontosNaoDefinidos = pontosNaoDefinidos;
	}

	public PontoMonitoramento[] getSelectedPontosMonitoramento() {
		return selectedPontosMonitoramento;
	}

	public void setSelectedPontosMonitoramento(
			PontoMonitoramento[] selectedPontosMonitoramento) {
		this.selectedPontosMonitoramento = selectedPontosMonitoramento;
	}

	public GrupoParametroMonitoramento[] getSelectedParametrosMonitoramento() {
		return selectedParametrosMonitoramento;
	}

	public void setSelectedParametrosMonitoramento(
			GrupoParametroMonitoramento[] selectedParametrosMonitoramento) {
		this.selectedParametrosMonitoramento = selectedParametrosMonitoramento;
	}

	public List<PontoMonitoramento> getListPontosMonitoramento() {
		return listPontosMonitoramento;
	}

	public void setListPontosMonitoramento(List<PontoMonitoramento> listPontosMonitoramento) {
		this.listPontosMonitoramento = listPontosMonitoramento;
	}
	
	public Integer getQuantidadeColetas() {
		return quantidadeColetas;
	}

	public void setQuantidadeColetas(Integer quantidadeColetas) {
		this.quantidadeColetas = quantidadeColetas;
	}

	public Demanda getDemanda() {
		return demanda;
	}

	public void setDemanda(Demanda demanda) {
		this.demanda = demanda;
	}

	/**
	 * @return the demandasPlano
	 */
	public Map<Integer, DemandaDataModel> getDemandasPlano() {
		return demandasPlano;
	}

	/**
	 * @param demandasPlano the demandasPlano to set
	 */
	public void setDemandasPlano(HashMap<Integer, DemandaDataModel> demandasPlano) {
		this.demandasPlano = demandasPlano;
	}

	public List<ColetaDemanda> getColetaDemandas() {
		return coletaDemandas;
	}

	public void setColetaDemandas(List<ColetaDemanda> coletaDemandas) {
		this.coletaDemandas = coletaDemandas;
	}

	public int getActiveTab() {
		return activeTab;
	}

	public void setActiveTab(int activeTab) {
		this.activeTab = activeTab;
	}
	
	public Map<Integer, GrupoParametroMonitoramentoDataModel> getParametrosColeta() {
		return parametrosColeta;
	}

	public void setParametrosColeta(Hashtable<Integer, GrupoParametroMonitoramentoDataModel> parametrosColeta) {
		this.parametrosColeta = parametrosColeta;
	}

	public Map<Integer, GrupoParametroMonitoramentoDataModel> getParametrosColetaCopy() {
		return parametrosColetaCopy;
	}

	public void setParametrosColetaCopy(HashMap<Integer, GrupoParametroMonitoramentoDataModel> parametrosColetaCopy) {
		this.parametrosColetaCopy = parametrosColetaCopy;
	}

	public List<ColetaParametroMonitoramento> getColetaParametros() {
		return coletaParametros;
	}

	public void setColetaParametros(
			List<ColetaParametroMonitoramento> coletaParametros) {
		this.coletaParametros = coletaParametros;
	}

	/**
	 * @return the coletasPlanoMonitoramentoLaboratorio
	 */
	public List<Coleta> getColetasPlanoMonitoramentoLaboratorio() {
		return coletasPlanoMonitoramentoLaboratorio;
	}

	/**
	 * Método para carregar coletas plano de monitoramento laboratorial por plano de monitoramento
	 * @return the coletasPlanoMonitoramentoLaboratorio
	 */
	public List<Coleta> getColetasPlanoMonitoramentoLaboratorio(PlanoMonitoramento planoMonitoramento) {		
		return planoMonitoramentoBO.getAllColetasParametroMonitoramentoLaboratorioByPlanoMonitoramento(planoMonitoramento);
	}
	
	/**
	 * @param coletasPlanoMonitoramentoLaboratorio the coletasPlanoMonitoramentoLaboratorio to set
	 */
	public void setColetasPlanoMonitoramentoLaboratorio(
			List<Coleta> coletasPlanoMonitoramentoLaboratorio) {
		this.coletasPlanoMonitoramentoLaboratorio = coletasPlanoMonitoramentoLaboratorio;
	}

	@Override
	public String viewNew() {
		beginConversation();
		return super.viewNew();
	}
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		
		boolean editarRealizado = 
				securityMB.hasUserPermissionInModule("MOD_PLANOMONITORAMENTO", false, "EDITARPLANOMONITORAMENTOAUTORIZADO");
		
		if (model.getSituacao().equals(SituacaoPlanoMonitoramento.AUTORIZADO) && !editarRealizado){
			facesUtil.addWarningMessage(null, "Seu Usuário não tem permissão para editar uma Plano de Monitoramento Autorizado.");
			return null;
		}else if (model.getSituacao().equals(SituacaoPlanoMonitoramento.CANCELADO)){
			facesUtil.addWarningMessage(null, "Não é possível editar um Plano de Monitoramento Cancelado.");
			return null;
		}else {
			shouldChangeSituacaoIncompleto = true;
			activeTab = model.getPassoAtual();
			setupModel();
			return super.viewEdit();
		}
		
	}
	
	@Override
	public String viewDetail() {
		String retorno = super.viewDetail();
		if(retorno != null){
			setupModel();
			coletasPlanoMonitoramentoLaboratorio = getColetasPlanoMonitoramentoLaboratorio(model);
		}
		return retorno;
	}
	
	/**
	 *   Método utilizado para salvar os atributos do model, da aba Dados Gerais.
	 */
	@Override
	public String save() {
		try {
			if (model.getSituacao() != null && model.getSituacao().equals(SituacaoPlanoMonitoramento.AUTORIZADO)) {
				model = planoMonitoramentoBO.save(model);
				return viewDefaultRedirect();
			}else {
				changeStatusIncompleto();
				model = planoMonitoramentoBO.save(model);
				if (!this.listPontosMonitoramento.isEmpty()
						|| this.getQuantidadeColetas() > 0) {
					this.initHashMaps();
					this.initHashParametrosColetaCopy();
					this.setColetasPlanoMonitoramentoLaboratorio(getColetasPlanoMonitoramentoLaboratorio(this.model));

					if (copiar) {
						setupModelCopiar();
					}
				}
			}
			
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return null;
	}

	private void changeStatusIncompleto() {
		if (shouldChangeSituacaoIncompleto) {
			model.setSituacao(SituacaoPlanoMonitoramento.INCOMPLETO);
		}
		setShouldChangeSituacaoIncompleto(false);
	}

	public String concluir() {
		try {
			List <ColetaParametroMonitoramento> coletasParamentroMonitoramento = 
					planoMonitoramentoBO.getAllColetasParametroMonitoramentoLaboratorioWithoutAmostraByPlanoMonitoramento(model);
			
			if (coletasParamentroMonitoramento.size() == 0) {
				model.setSituacao(SituacaoPlanoMonitoramento.PLANEJADO);
				model.setPassoAtual(0);
				planoMonitoramentoBO.save(model);
				
				return viewDefaultRedirect(true);
			} else {
				throw new SGIErrorException("O Plano de Monitoramento não pode ser concluido pois há Parâmetros de Monitoramento que não estão associados a uma Amostra.");
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}
	
	public void autoCompleteResponsavelColeta() {
		if (cpfResponsavelColeta == null) {
			setResponsavelColeta(null);
		} else {
			try {
				PessoaFisica pessoa = pessoaFisicaBO.findByCPF(cpfResponsavelColeta);
				if (pessoa != null) {
					responsavelColeta = pessoa;
					cpfResponsavelColeta = null;
				} else {
					facesUtil.addWarningMessage(null, "Nenhum cadastro encontrado para o CPF informado.");
				}
			} catch (SGIException e) {
				facesUtil.addMessage(e);
			}
		}
	}
	
	public void setSituacaoIncompleto() {
		model.setSituacao(SituacaoPlanoMonitoramento.INCOMPLETO);
		
		planoMonitoramentoBO.save(model);
	}
	
	/**
	 * Método para salvar coletas com pontos definidos.
	 */
	public void saveColetasPontosMonitoramento() {
		try {
			if (listPontosMonitoramento.size() == 0) {
				throw new SGIErrorException("Selecione ao menos um Ponto de Monitoramento.");
			}
			
			model = planoMonitoramentoBO.saveColetasPontosMonitoramento(model, listPontosMonitoramento);
			
			initHashMaps();

			for(Iterator<Map.Entry<Integer, GrupoParametroMonitoramentoDataModel>> it = parametrosColetaCopy.entrySet().iterator(); it.hasNext(); ) {
				Map.Entry<Integer, GrupoParametroMonitoramentoDataModel> entry = it.next();
				if (!parametrosColeta.containsKey(entry.getKey())) {
					it.remove();
				}
			}

			setSelectedDemandasPrincipais();
			tipoPlanoDefinido = true;
			changeStatusIncompleto();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}
	
	public void verifyHashMaps(){
		if(this.demandasPlano == null || this.demandasPlano.size() == 0){
			setSelectedDemandasPrincipais();
		}
		
		if(this.parametrosColeta == null || this.parametrosColeta.size() == 0){
			initHashParametrosColetaCopy();
		}
	}
	
	/**
	 * Método para instanciar os Maps utilizados no selection dos dataTable. 
	 */
	private void initHashMaps() {
		
		coletasPlanoMonitoramento = getColetasPlanoMonitoramento();

		this.demandasPlano.clear();
		this.parametrosColeta.clear();
		
		for (Coleta coleta : coletasPlanoMonitoramento) {
			demandasPlano.put(coleta.getId(), new DemandaDataModel());
			parametrosColeta.put(coleta.getId(), new GrupoParametroMonitoramentoDataModel());
		}
	}
	
	/**
	 * Método para instanciar os Map de parametro Coleta no editar 
	 */
	private void initHashParametrosColetaCopy() {

		
		coletasPlanoMonitoramento = getColetasPlanoMonitoramento();
		
		coletaParametros = planoMonitoramentoBO.getAllColetasParametroMonitoramentoByPlanoMonitoramento(model);
		

		for (Coleta coleta : coletasPlanoMonitoramento) {
			
			try {
				
				List<ColetaParametroMonitoramento> coletaParametrosThis = coletaParamentroMonitoramentoBO.findAllByColetaEdit(coleta);
				
				if (coletaParametrosThis.isEmpty()) {
					setSelectedParametrosByColeta(coleta);
				} else {
				
					List<GrupoParametroMonitoramento> grupoParametroMonitoramentos = planoMonitoramentoBO.getParametrosByColeta(coleta);
					List<GrupoParametroMonitoramento> grupoParametroMonitoramentosSelected = new ArrayList<GrupoParametroMonitoramento>();
	
					
					for (ColetaParametroMonitoramento coletaParametro : coletaParametrosThis) {
						for (GrupoParametroMonitoramento grupoParametroMonitoramento : grupoParametroMonitoramentos) {
							if (grupoParametroMonitoramento.getGrupoParametro().getMatriz().equals(coletaParametro.getMatriz()) &&
									grupoParametroMonitoramento.getParametroMonitoramento().equals(coletaParametro.getParametroMonitoramento())) {
								
								GrupoParametroMonitoramento g = new GrupoParametroMonitoramento();
								g.setGrupoParametro(grupoParametroMonitoramento.getGrupoParametro());
								g.setParametroMonitoramento(coletaParametro.getParametroMonitoramento());
								g.setId(grupoParametroMonitoramento.getId());
								grupoParametroMonitoramentosSelected.add(g);
								
							}
								
						}
						
					}
					
					GrupoParametroMonitoramentoDataModel gpm = new GrupoParametroMonitoramentoDataModel();
	
					GrupoParametroMonitoramento[] selectedParamentros = new GrupoParametroMonitoramento[grupoParametroMonitoramentosSelected.size()];
					grupoParametroMonitoramentosSelected.toArray(selectedParamentros);
	
					gpm.setSelected(selectedParamentros);
					parametrosColetaCopy.put(coleta.getId(), gpm);
					parametrosColeta = copyHashMap(parametrosColetaCopy);

					for(ColetaParametroMonitoramento c : coletaParametros) {
						c.setId(null);
					}
				}

			} catch (Exception e) {
				throw new SGIErrorException(e.getMessage());
			}
		}

		for (Coleta coleta : coletasPlanoMonitoramento) {
			if(!parametrosColeta.containsKey(coleta.getId())){
				parametrosColeta.put(coleta.getId(), new GrupoParametroMonitoramentoDataModel());
			}
		}
	}
	
	
	/**
	 * Método para setar o map e a list de demandas com os valores do banco, caso existam, ou com as demandas principais de cada ponto de monitoramento.
	 */
	private void setSelectedDemandasPrincipais() {
		initHashMaps();
		demandasPlano.clear();
		coletaDemandas.clear();
		List<Coleta> coletasPlanoMonitoramento = getColetasPlanoMonitoramento();

		for (Coleta coleta : coletasPlanoMonitoramento) {
			
			List<Demanda> demandasColeta = new ArrayList<Demanda>();

			demandasColeta = planoMonitoramentoBO.getDemandasColeta(coleta);

			if (demandasColeta.size() == 0) {
				demandasColeta = planoMonitoramentoBO.getDemandasPrincipaisByPonto(coleta.getPontoMonitoramento());
			}

			for (Demanda demanda : demandasColeta) {
				ColetaDemanda coletaDemanda = new ColetaDemanda();
				coletaDemanda.setColeta(coleta);
				coletaDemanda.setDemanda(demanda);
				coletaDemandas.add(coletaDemanda);
			}

			DemandaDataModel dm = new DemandaDataModel();

			Demanda[] selectedDemandas = new Demanda[demandasColeta.size()];
			demandasColeta.toArray(selectedDemandas);

			dm.setSelected(selectedDemandas);

			demandasPlano.put(coleta.getId(), dm);
		}
	}
	
	/**
	 * Método para carregar o map de demandas com os valores da lista que contém as demandas selecionadas de cada coleta.
	 */
	private void setSelectedDemandas() {
		demandasPlano.clear();
		List<Coleta> coletasPlanoMonitoramento = getColetasPlanoMonitoramento();
		
		for (Coleta coleta : coletasPlanoMonitoramento) {
			List<Demanda> demandas = new ArrayList<Demanda>();
			
			for (ColetaDemanda coletaDemanda : coletaDemandas) {
				if (coletaDemanda.getColeta().equals(coleta)) {
					demandas.add(coletaDemanda.getDemanda());
				}
				
			}
			
			DemandaDataModel dm = new DemandaDataModel();

			Demanda[] selectedDemandas = new Demanda[demandas.size()];
			demandas.toArray(selectedDemandas);

			dm.setSelected(selectedDemandas);

			demandasPlano.put(coleta.getId(), dm);

		}
	}
	
	/**
	 * Método para salvar coleta pela informação da quantidade da mesma.
	 */
	public void saveColetasQuantidade() {
		try {
			
			if (quantidadeColetas == 0) {
				throw new SGIErrorException("O Plano de Monitoramento deve possuir ao menos uma Coleta associada.");
			}
			
			planoMonitoramentoBO.saveColetasQuantidade(model, quantidadeColetas);
			
			initHashMaps();
			
			tipoPlanoDefinido = true;
			
			changeStatusIncompleto();
			model = planoMonitoramentoBO.save(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}
	
	
	/**
	 * Método para salvar demandas com os pontos de monitoramento definidos.
	 */
	public void saveDemandasPontosDefinidos() {
		try {
			
			this.carregaListaColetaDemandas();
			
			List<Coleta> coletasDoPlano = getColetasPlanoMonitoramento();
			for (Coleta coleta : coletasDoPlano) {
				List<Demanda> demandasSelecionadasDaColeta = new ArrayList<Demanda>();
				for (ColetaDemanda cd : coletaDemandas) {
					if (cd.getColeta().equals(coleta)) {
						demandasSelecionadasDaColeta.add(cd.getDemanda());
					}
				}
				
				List<Demanda> demandasGravadasDaColeta = planoMonitoramentoBO.getDemandasColeta(coleta);
				if (demandasSelecionadasDaColeta.isEmpty()) {
					setSelectedDemandas();
					throw new SGIErrorException("Todas as coletas devem ter ao menos uma Demanda associada.");
					
				} else {
					if (!isEqualsDemandas(demandasGravadasDaColeta, demandasSelecionadasDaColeta)) {
						planoMonitoramentoBO.deleteDemandas(coleta);
						planoMonitoramentoBO.saveDemandasPontosDefinidos(model, coleta, demandasSelecionadasDaColeta);
						setSelectedParametrosByColeta(coleta);
						parametrosColetaCopy.put(coleta.getId(), (GrupoParametroMonitoramentoDataModel) BeanUtils.cloneBean(parametrosColeta.get(coleta.getId())));
					} else {
						parametrosColeta = copyHashMap(parametrosColetaCopy);
					}
				}
			}
			
			changeStatusIncompleto();
			model = planoMonitoramentoBO.save(model);
			
		} catch (Exception e) {
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, e.getMessage()) ;
		}
	}
	
	private void carregaListaColetaDemandas() {
		try {
			this.coletaDemandas.clear();
			for(Integer coletaId: demandasPlano.keySet()){
				DemandaDataModel demandaDataModel = demandasPlano.get(coletaId);
				if(demandaDataModel.getSelected().length > 0){
					Coleta coleta = planoMonitoramentoBO.getColetaById(coletaId);
					for(Demanda demanda: demandaDataModel.getSelected()){
						ColetaDemanda coletaDemanda = new ColetaDemanda();
						coletaDemanda.setColeta(coleta);
						coletaDemanda.setDemanda(demanda);
						coletaDemandas.add(coletaDemanda);
					}
				}
			}
		} catch (Exception e) {
			throw e;
		}
	}

	public void setPlanoPassoAtual(Integer tabIndex) {
		if (model.getPassoAtual() == null || (tabIndex < model.getPassoAtual() && validaAbaParamentros())) {
			model.setPassoAtual(tabIndex);
		}
	}

	private boolean validaAbaParamentros() {
		if(model.getPassoAtual()!=null && model.getPassoAtual().equals(TAB_PARAMETROS)){
			if(!validaQtdMinimaParametrosPorPontoMonitoramento()){
				facesUtil.addErrorMessage(null, "Todas as coletas devem ter ao menos um Parâmetro de Monitoramento associado.");
				return false;
			}
		}
		return true;
	}

	private boolean validaQtdMinimaParametrosPorPontoMonitoramento() {

		for (Map.Entry<Integer, GrupoParametroMonitoramentoDataModel> entry : parametrosColeta.entrySet())
		{
			if(entry.getValue().getSelected()==null || entry.getValue().getSelected().length==0){
				return false;
			}
		}
		return true;
	}

	/**
	 * Método para salvar a Demanda selecionada quando não há pontos de monitoramento definidos.
	 */
	public void saveDemandasPontosNaoDefinidos() {
		try {
			
			if (demanda == null) {
				throw new SGIErrorException("Demanda - Preenchimento obrigatório.");
			}
			
			List<Coleta> coletasPlanoMonitoramento = getColetasPlanoMonitoramento();
			
			for (Coleta coleta : coletasPlanoMonitoramento) {
				List<Demanda> demandasThisColeta = planoMonitoramentoBO.getDemandasColeta(coleta);
				
				if (!demandasThisColeta.contains(demanda)) {					
					planoMonitoramentoBO.deleteDemandas(coleta);
					planoMonitoramentoBO.saveDemandasPontosNaoDefinidos(model, coleta, demandasThisColeta, demanda);
					setSelectedParametrosMonitoramentoPontosNaoDefinidos();
				}
			}

			changeStatusIncompleto();
			model = planoMonitoramentoBO.save(model);
		} catch (SGIException e) {
			log.error("Ocorreu um erro inesperado", e);
			this.facesUtil.addMessage(e);
		}
	}
	
	public void setSelectedParametrosByColeta(Coleta coleta) {
		try {
			deleteListColetaParametrosByColeta(coleta);
			deleteHashMapParametrosColeta(coleta);
			
			List<GrupoParametroMonitoramento> grupoParametroMonitoramentos = planoMonitoramentoBO.getParametrosByColeta(coleta);
			List<ColetaParametroMonitoramento> parametrosGravadosDaColeta = planoMonitoramentoBO.getParametrosColeta(coleta);
			List<GrupoParametroMonitoramento> grupoParametroMonitoramentosSelecionados = new ArrayList<GrupoParametroMonitoramento>();
			for (GrupoParametroMonitoramento gpm : grupoParametroMonitoramentos) {
				ColetaParametroMonitoramento coletaParametro = new ColetaParametroMonitoramento();
				coletaParametro.setColeta(coleta);
				coletaParametro.setParametroMonitoramento(gpm.getParametroMonitoramento());
				coletaParametro.setMatriz(gpm.getGrupoParametro().getMatriz());
				coletaParametros.add(coletaParametro);
				for (ColetaParametroMonitoramento cpm : parametrosGravadosDaColeta) {
					if (cpm.getMatriz().equals(gpm.getGrupoParametro().getMatriz())
							&& cpm.getParametroMonitoramento().equals(gpm.getParametroMonitoramento())) {
						grupoParametroMonitoramentosSelecionados.add(gpm);
					}
				}
			}
			
			GrupoParametroMonitoramentoDataModel gpmDataModel = new GrupoParametroMonitoramentoDataModel();
			if (grupoParametroMonitoramentosSelecionados.isEmpty()) {
				GrupoParametroMonitoramento[] selectedParametros = new GrupoParametroMonitoramento[grupoParametroMonitoramentos.size()];
				grupoParametroMonitoramentos.toArray(selectedParametros);
				gpmDataModel.setSelected(selectedParametros);
			} else {
				GrupoParametroMonitoramento[] selectedParametros = new GrupoParametroMonitoramento[grupoParametroMonitoramentosSelecionados.size()];
				grupoParametroMonitoramentosSelecionados.toArray(selectedParametros);
				gpmDataModel.setSelected(selectedParametros);
			}
			
			parametrosColeta.put(coleta.getId(), gpmDataModel);
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	private void deleteHashMapParametrosColeta(Coleta coleta) {
		try {
			parametrosColeta.remove(coleta.getId());
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	private void deleteListColetaParametrosByColeta(Coleta coleta) {
		try {
			List<ColetaParametroMonitoramento> coletaParametrosAux = new ArrayList<ColetaParametroMonitoramento>();
			for (ColetaParametroMonitoramento coletaParametro : coletaParametros) {
				if (coletaParametro.getColeta().equals(coleta)) {
					coletaParametrosAux.add(coletaParametro);
				}
			}
			
			coletaParametros.removeAll(coletaParametrosAux);
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * Método para setar o map e a list de parâmetros de monitoramento com os valores do banco, caso existam, ou com todos os parâmetros da coleta.
	 */
	private void setSelectedParametrosMonitoramentoPontosNaoDefinidos() {
		try {
			List<Coleta> coletasPlanoMonitoramento = getColetasPlanoMonitoramento();
			Coleta coleta = coletasPlanoMonitoramento.get(0);
			
			List<ColetaParametroMonitoramento> coletaParametrosThis = coletaParamentroMonitoramentoBO.findAllByColetaEdit(coleta);
			
			if (coletaParametrosThis.isEmpty()) {
				List<GrupoParametroMonitoramento> grupoParamentoMonitoramentos = planoMonitoramentoBO.getParametrosByColeta(coleta);
				selectedParametrosMonitoramento = new GrupoParametroMonitoramento[grupoParamentoMonitoramentos.size()];
				grupoParamentoMonitoramentos.toArray(selectedParametrosMonitoramento);
			} else {
				List<GrupoParametroMonitoramento> grupoParametroMonitoramentos = planoMonitoramentoBO.getParametrosByColeta(coleta);
				List<GrupoParametroMonitoramento> grupoParametroMonitoramentosSelected = new ArrayList<GrupoParametroMonitoramento>();
	
				
				for (ColetaParametroMonitoramento coletaParametro : coletaParametrosThis) {
					for (GrupoParametroMonitoramento grupoParametroMonitoramento : grupoParametroMonitoramentos) {
						if (grupoParametroMonitoramento.getGrupoParametro().getMatriz().equals(coletaParametro.getMatriz()) &&
								grupoParametroMonitoramento.getParametroMonitoramento().equals(coletaParametro.getParametroMonitoramento())) {
							
							GrupoParametroMonitoramento g = new GrupoParametroMonitoramento();
							g.setGrupoParametro(grupoParametroMonitoramento.getGrupoParametro());
							g.setParametroMonitoramento(coletaParametro.getParametroMonitoramento());
							g.setId(grupoParametroMonitoramento.getId());
							grupoParametroMonitoramentosSelected.add(g);
							
						}
							
					}
					
				}
				
				GrupoParametroMonitoramentoDataModel gpm = new GrupoParametroMonitoramentoDataModel();
	
				selectedParametrosMonitoramento = new GrupoParametroMonitoramento[grupoParametroMonitoramentosSelected.size()];
				grupoParametroMonitoramentosSelected.toArray(selectedParametrosMonitoramento);
	
				gpm.setSelected(selectedParametrosMonitoramento);
			}
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}

	}
	
	/**
	 * Método para carregar o map de Parâmetros com os valores do HashMap clone.
	 */
	private void setSelectedParametrosOnError() {
		try {
			parametrosColeta = copyHashMap(parametrosColetaCopy);
		} catch (Exception e) {
			log.error("Ocorreu um erro inesperado", e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	public void voltarDeAmostra() {
		try {
			setSelectedParametrosOnError();
			setPlanoPassoAtual(getTabAmostras()-1);
		} catch (Exception e) {
			log.error("Ocorreu um erro inesperado", e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * Método para salvar Parâmetros de Monitoramento com os Pontos de Monitoramento definidos.
	 */
	public void saveParametrosPontosDefinidos() {
		try {
			
			this.carregaListaColetaParametros();
			
			List<Coleta> coletasDoPlano = getColetasPlanoMonitoramento();
			for (Coleta coleta : coletasDoPlano) {
				List<ColetaParametroMonitoramento> parametrosSelecionadosDaColeta = new ArrayList<ColetaParametroMonitoramento>();
				for (ColetaParametroMonitoramento cpm : coletaParametros) {
					if (cpm.getColeta() != null && cpm.getColeta().equals(coleta)) {
						parametrosSelecionadosDaColeta.add(cpm);
					}
				}

				List<ColetaParametroMonitoramento> parametrosGravadosDaColeta = planoMonitoramentoBO.getParametrosColeta(coleta);
				if (parametrosSelecionadosDaColeta.isEmpty()) {
					setSelectedParametrosOnError();
					throw new SGIErrorException("Todas as coletas devem ter ao menos um Parâmetro de Monitoramento associado.");

				} else if (!isEqualsParametrosMonitoramento(parametrosGravadosDaColeta, parametrosSelecionadosDaColeta)) {
					List<ColetaParametroMonitoramento> parametrosParaRemover = new ArrayList<ColetaParametroMonitoramento>();
					parametrosParaRemover.addAll(parametrosGravadosDaColeta);
					parametrosParaRemover.removeAll(parametrosSelecionadosDaColeta);
				
					List<ColetaParametroMonitoramento> parametrosMantidos = new ArrayList<ColetaParametroMonitoramento>();
					parametrosMantidos.addAll(parametrosGravadosDaColeta);
					parametrosMantidos.retainAll(parametrosSelecionadosDaColeta);
					
					List<ColetaParametroMonitoramento> parametrosNovos = new ArrayList<ColetaParametroMonitoramento>();
					parametrosNovos.addAll(parametrosSelecionadosDaColeta);
					parametrosNovos.removeAll(parametrosGravadosDaColeta);

					List<ColetaParametroMonitoramento> parametrosParaInserir = new ArrayList<ColetaParametroMonitoramento>();
					parametrosParaInserir.addAll(parametrosMantidos);
					parametrosParaInserir.addAll(parametrosNovos);
					
					if (!parametrosParaRemover.isEmpty()) {
						model = planoMonitoramentoBO.removeParametros(model, coleta, parametrosParaRemover);
					}
					
					if (!parametrosParaInserir.isEmpty()) {					
						model = planoMonitoramentoBO.saveParametros(model, coleta, parametrosParaInserir);
					}
				}
			}
			
			changeStatusIncompleto();
			model = planoMonitoramentoBO.save(model);
//			Set para lista de coletas plano de monitoramento laboratoria para amostra 
			setColetasPlanoMonitoramentoLaboratorio(getColetasPlanoMonitoramentoLaboratorio(this.model));
			
		} catch (Exception e) {
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, e.getMessage()) ;
		}
	}
	
	private void carregaListaColetaParametros() {
		try {
			this.coletaParametros.clear();
			for(Integer coletaId: parametrosColeta.keySet()){
				GrupoParametroMonitoramentoDataModel dataModel = parametrosColeta.get(coletaId);
				if (dataModel.getSelected().length > 0) {
					Coleta coleta = planoMonitoramentoBO.getColetaById(coletaId);
					for (GrupoParametroMonitoramento gpm : dataModel.getSelected()) {
						ColetaParametroMonitoramento cpm = new ColetaParametroMonitoramento(coleta, gpm.getParametroMonitoramento());
						cpm.setMatriz(gpm.getGrupoParametro().getMatriz());
						coletaParametros.add(cpm);
					}
				}
				parametrosColetaCopy.put(coletaId, (GrupoParametroMonitoramentoDataModel) BeanUtils.cloneBean(parametrosColeta.get(coletaId)));
			}
			
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * Método utilizado para comparar a lista de ColetaParametrosMonitoramento do banco com a lista de ColetaParametroMonitoramento de selecionados.
	 * @param parametrosGravadosDaColeta
	 * @param parametrosSelecionadosDaColeta
	 * @return
	 */
	public boolean isEqualsParametrosMonitoramento(
			List<ColetaParametroMonitoramento> parametrosGravadosDaColeta, 
			List<ColetaParametroMonitoramento> parametrosSelecionadosDaColeta) {
		
		if (parametrosGravadosDaColeta.size() != parametrosSelecionadosDaColeta.size()) {
			return false;
		} else {
			for (ColetaParametroMonitoramento persistent : parametrosGravadosDaColeta) {
				if (!parametrosSelecionadosDaColeta.contains(persistent)) {
					return false;
				}
			}
		}
		
		return true;
	}
	
	public boolean isEqualsDemandas(
			List<Demanda> demandasGravadasDaColeta, 
			List<Demanda> demandasSelecionadasDaColeta) {
		
		if (demandasGravadasDaColeta.size() != demandasSelecionadasDaColeta.size()) {
			return false;
		} else {
			for (Demanda persistent : demandasGravadasDaColeta) {
				if (!demandasSelecionadasDaColeta.contains(persistent)) {
					return false;
				}
			}
		}
		
		return true;
	}
	
	/**
	 * Método para salvar Parâmetros de Monitoramento sem Pontos de Monitoramento definidos.
	 */
	public void saveParametrosPontosNaoDefinidos() {
		try {
			
			List<Coleta> coletasPlanoMonitoramento = getColetasPlanoMonitoramento();
			
			for (Coleta coleta : coletasPlanoMonitoramento) {

				List<ColetaParametroMonitoramento> parametrosSelecionadosDaColeta = new ArrayList<ColetaParametroMonitoramento>();
				
				for (GrupoParametroMonitoramento grupoParametroMonitoramento : selectedParametrosMonitoramento) {
					ColetaParametroMonitoramento cpm = new ColetaParametroMonitoramento();
					
					cpm.setMatriz(grupoParametroMonitoramento.getGrupoParametro().getMatriz());
					cpm.setParametroMonitoramento(grupoParametroMonitoramento.getParametroMonitoramento());
					cpm.setColeta(coleta);
					
					parametrosSelecionadosDaColeta.add(cpm);
				}
				
				List<ColetaParametroMonitoramento> parametrosGravadosDaColeta = planoMonitoramentoBO.getParametrosColeta(coleta);
				if (parametrosSelecionadosDaColeta.size() == 0) {
					setSelectedParametrosOnError();
					throw new SGIErrorException("Todas as coletas devem ter ao menos um Parâmetro de Monitoramento associado.");
					
				} else if (!isEqualsParametrosMonitoramento(parametrosGravadosDaColeta, parametrosSelecionadosDaColeta)) {					
					List<ColetaParametroMonitoramento> parametrosParaRemover = new ArrayList<ColetaParametroMonitoramento>();
					parametrosParaRemover.addAll(parametrosGravadosDaColeta);
					parametrosParaRemover.removeAll(parametrosSelecionadosDaColeta);
				
					List<ColetaParametroMonitoramento> parametrosMantidos = new ArrayList<ColetaParametroMonitoramento>();
					parametrosMantidos.addAll(parametrosGravadosDaColeta);
					parametrosMantidos.retainAll(parametrosSelecionadosDaColeta);
					
					List<ColetaParametroMonitoramento> parametrosNovos = new ArrayList<ColetaParametroMonitoramento>();
					parametrosNovos.addAll(parametrosSelecionadosDaColeta);
					parametrosNovos.removeAll(parametrosGravadosDaColeta);

					List<ColetaParametroMonitoramento> parametrosParaInserir = new ArrayList<ColetaParametroMonitoramento>();
					parametrosParaInserir.addAll(parametrosMantidos);
					parametrosParaInserir.addAll(parametrosNovos);
					
					if (!parametrosParaRemover.isEmpty()) {
						model = planoMonitoramentoBO.removeParametros(model, coleta, parametrosParaRemover);
					}
					
					if (!parametrosParaInserir.isEmpty()) {					
						model = planoMonitoramentoBO.saveParametros(model, coleta, parametrosParaInserir);
					}
				}
			}
			
			changeStatusIncompleto();
			model = planoMonitoramentoBO.save(model);
//			Set para lista de coletas plano de monitoramento laboratoria para amostra 
			setColetasPlanoMonitoramentoLaboratorio(getColetasPlanoMonitoramentoLaboratorio(this.model));
			
		} catch (Exception e) {
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, e.getMessage()) ;
		}
	}
	
	/**
	 * Método utilizado para copiar um HashMap. 
	 */
	public Map<Integer,GrupoParametroMonitoramentoDataModel> copyHashMap(Map<Integer,GrupoParametroMonitoramentoDataModel> map) {
		try {
			Map<Integer,GrupoParametroMonitoramentoDataModel> mapAux = new Hashtable<Integer,GrupoParametroMonitoramentoDataModel>();
			for(Map.Entry<Integer,GrupoParametroMonitoramentoDataModel> item : map.entrySet()) {
				mapAux.put(item.getKey(), (GrupoParametroMonitoramentoDataModel) BeanUtils.cloneBean(item.getValue()));
			}
			
			return mapAux;
		} catch (Exception e) {
			log.error("Ocorreu um erro inesperado", e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public void loadList() {
		list = planoMonitoramentoBO.findAll();
	}
	
	public String deleteRow(PontoMonitoramento object) {
		listPontosMonitoramento.remove(object);
		return null;
	}

	public List<PontoMonitoramento> addPontosMonitoramento() {		
		try {
			String pontosNaoPossuemDemandas = "";
			
			if (selectedPontosMonitoramento != null && selectedPontosMonitoramento.length > 0) {
				for (PontoMonitoramento pontoMonitoramento : selectedPontosMonitoramento) {
					List<Demanda> demandas = planoMonitoramentoBO.getDemandasPontoMonitoramento(pontoMonitoramento);
					if (demandas.isEmpty()) {
						if (pontosNaoPossuemDemandas.equals("")) {
							pontosNaoPossuemDemandas = "Os seguintes Pontos de Monitoramento selecionados não possuem demandas associadas: " + pontoMonitoramento.getNumeroECodigoImasul();
						} else {
							pontosNaoPossuemDemandas += ", " + pontoMonitoramento.getNumeroECodigoImasul();
						}
					}
				}
				
				if (pontosNaoPossuemDemandas.equals("")) {
					for (PontoMonitoramento pontoMonitoramento : selectedPontosMonitoramento) {
						if (!listPontosMonitoramento.contains(pontoMonitoramento) && pontosNaoPossuemDemandas.equals("")) {
							listPontosMonitoramento.add(pontoMonitoramento);					
						}
					}
					localizarPontos = true;
					pontosNaoDefinidos = false;
				} else {
					this.facesUtil.addErrorMessage(null, pontosNaoPossuemDemandas);
					return null;
				}
			}
			
			return listPontosMonitoramento;
			
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	public List<PontoMonitoramento> getPontosPlanoMonitoramento(PlanoMonitoramento object) {
		return planoMonitoramentoBO.getPontosMonitoramento(object);
	}
	
	public List<PontoMonitoramento> getPontosPlanoMonitoramento() {
		return planoMonitoramentoBO.getPontosMonitoramento(model);
	}
	
	public List<Coleta> getColetasPlanoMonitoramento() {
		if(planoMonitoramentoBO.getColetas(model)!=null){
			return new CopyOnWriteArrayList<Coleta>(planoMonitoramentoBO.getColetas(model));
		} else {
			return new CopyOnWriteArrayList<Coleta>();
		}
	}
	
	public int getQuantidadeColetasPlanoMonitoramento(PlanoMonitoramento object) {
		if (object != null) {
			if (getPontosPlanoMonitoramento(object).size() > 0) {
				return 0;
			}
			
			List<Coleta> coletas = planoMonitoramentoBO.getColetas(object);
			
			return coletas.size();
		}
		return 0;
	}
	
	public DemandaDataModel getDemandasPontoMonitoramento(PontoMonitoramento object) {
		if (object != null) {
     		DemandaDataModel dm = new DemandaDataModel();
			dm.setWrappedData(planoMonitoramentoBO.getDemandasPontoMonitoramento(object));
			return dm; 
		}
		
		return null;
	}
	
	public GrupoParametroMonitoramentoDataModel getParametrosByColeta(Coleta object) {
		if (object != null) {
     		GrupoParametroMonitoramentoDataModel grupoParametro = new GrupoParametroMonitoramentoDataModel();
			grupoParametro.setWrappedData(planoMonitoramentoBO.getParametrosByColeta(object));
			return grupoParametro; 
		}
		return null;
	}
	
	/**
	 * 
	 * @return
	 */
	public List<GrupoParametroMonitoramento> getParametrosByColetaPontosNaoDefinidos() {
		try {
			List<Coleta> coletas = planoMonitoramentoBO.getColetas(getModel());
			
			if (coletas != null && !coletas.isEmpty() && coletas.get(0).getId() != null && coletas.get(0).getId() > 0) {
				return  planoMonitoramentoBO.getParametrosByColeta(coletas.get(0));
			}
			
			return null;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * Método para recuperar as Amostras por coleta. 
	 * @param coleta
	 * @return ColetaParametroMonitoramentoDataModel
	 */
	public AmostraDataModel getAmostrasByColeta(Coleta coleta) {
		if (coleta != null) {
     		AmostraDataModel amostraDataModel = new AmostraDataModel();
     		amostraDataModel.setWrappedData(planoMonitoramentoBO.getAmostrasByColeta(coleta));
			return amostraDataModel; 
		}
		
		return null;
	}
	
	/**
	 * Método para recuperar as Amostras por coleta. 
	 * @param coleta
	 * @return AmostraDataModel
	 */
	public List<Amostra> getAllAmostrasByColeta(Coleta coleta) {
		return planoMonitoramentoBO.getAllAmostrasByColeta(coleta);
	}
	
	/**
	 * Método para recuperar as Demandas por Ponto de Monitoramento 
	 * @param coleta
	 * @return Demanda
	 */
	public List<ColetaDemanda> getAllDemandasByColeta(Coleta coleta) {
		return planoMonitoramentoBO.getColetaDemandaByColeta(coleta);
	}
	
	/**
	 * Método para recuperar ColetaParametroMonitoramento por Amostra.
	 * @param amostra
	 * @return List<ColetaParametroMonitoramento>
	 */
	public List<ColetaParametroMonitoramento> getAllColetasParametroMonitoramentoByAmostra(Amostra amostra) {
		return planoMonitoramentoBO.getAllColetasParametroMonitoramentoByAmostra(amostra);
	}	

	/**
	 * Método para efetuar a validação de situação do plano de monitoramento como Planjado para permitir a copia.
	 */
	public void validateCopiarPlano() {
		if (this.model != null && this.model.isPersistent()) {
			if (!(this.model.getSituacao().equals(SituacaoPlanoMonitoramento.PLANEJADO) || this.model.getSituacao().equals(SituacaoPlanoMonitoramento.AUTORIZADO))) {
				this.facesUtil.addWarningMessage(null, "Somente podem ser copiados Planos de Monitoramento com situação Planejado ou Autorizado.");
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um Plano de Monitoramento.");
		}
	}

	/**
	 * Método para efetuar a copia do plano de monitoramento e enviar a para pagina de edição do plano
	 */
	public String copyPlanoMonitoramento() {
		beginConversation();
		
		listPontosMonitoramento = planoMonitoramentoBO.getPontosMonitoramento(model);
		quantidadeColetas = planoMonitoramentoBO.getColetas(model).size();
		tipoPlanoDefinido = true;
		copiar = true;
		
		if (listPontosMonitoramento.size() == 0 || listPontosMonitoramento.size() != quantidadeColetas) {
			listPontosMonitoramento.clear();
			localizarPontos = false;
			pontosNaoDefinidos = true;
		} else {
			quantidadeColetas = 0;
		}
		
//		Set new plano monitoramento
		this.setModel(planoMonitoramentoBO.copyPlanoMonitoramento(this.model));

		if (this.model != null) {
			return "new?faces-redirect=true";
		} else {
			this.facesUtil.addErrorMessage(null, "Não foi possível copiar plano de monitoramento.");
			return "";
		}
	}
	
	/**
	 * Método para inicializar o Plano na ação de copiar um Plano de Monitoramento.
	 */
	public void setupModelCopiar() {
		if (pontosNaoDefinidos) {
			List<Coleta> coletasPlanoMonitoramento = getColetasPlanoMonitoramento();		
			if (!coletasPlanoMonitoramento.isEmpty()) {
				List<Demanda> demandasColeta = planoMonitoramentoBO.getDemandasColeta(coletasPlanoMonitoramento.get(0));
				if (!demandasColeta.isEmpty()) {
					demanda = demandasColeta.get(0);
				} else {
					demanda = null;
				}
			}
			setSelectedParametrosMonitoramentoPontosNaoDefinidos();
		}
	}
	
	public void autorizarPlanoMonitoramento() {
		beginConversation();
		try {
			planoMonitoramentoBO.autorizar(model, getSessionTecnico());			
		} catch(Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}
	}

	public void cancelarPlanoMonitoramento() {
		beginConversation();
		try {
			planoMonitoramentoBO.cancelar(model);			
		} catch(Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}
	}

	public PessoaFisica getSessionTecnico() throws SGIException {
		return (PessoaFisica) pessoaFisicaMB.getSessionPessoaFisica();
		
	}
	/**
	 * Método para checar se o Plano de Monitoramento é Autorizável
	 */
	public void checkAutorizar() {
		beginConversation();
		if (this.model != null && this.model.isPersistent()) {
			try {
				planoMonitoramentoBO.validateAutorizar(model);
			} catch (SGIException e) {
				this.facesUtil.addWarningMessage(null, e.getMessage());
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um plano de monitoramento planejado na listagem abaixo.");
		}
	}

	/**
	 * Método para checar se o Plano de Monitoramento pode imprimir coletas
	 */
	public String checkImprimirFichaColetas() {
		beginConversation();
		if (this.model != null && this.model.isPersistent()) {
			try {
				planoMonitoramentoBO.validateImprimirColetas(model);
				responsavelImprimirColetas = "IMASUL";
				tipoUnidadeColedora = "CPF";
				listPontosMonitoramento = planoMonitoramentoBO.getPontosMonitoramento(model);
				quantidadeColetas = getQuantidadeColetasPlanoMonitoramento(model);
				tipoPlanoDefinido = true;
				if (listPontosMonitoramento.size() == 0 && quantidadeColetas > 0) {
					localizarPontos = false;
					pontosNaoDefinidos = true;
				}
				return "imprimirfichacoletas?faces-redirect=true";
			} catch (SGIException e) {
				this.facesUtil.addWarningMessage(null, e.getMessage());
				return null;
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um plano de monitoramento planejado na listagem abaixo.");
			return null;
		}
	}

	public void checkCancelar() {
		beginConversation();
		if (this.model != null && this.model.isPersistent()) {
			try {
				planoMonitoramentoBO.validateCancelar(model);
			} catch (SGIException e) {
				this.facesUtil.addWarningMessage(null, e.getMessage());
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um plano de monitoramento planejado na listagem abaixo.");
		}
	}

	
	@Override
	public String delete() {
		if (this.model != null && this.model.isPersistent()) {
			try {
				amostraBO.deleteAmostrasByPlano(getModel());
				return super.delete();
			} catch(Exception e) {
				facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
		} 
		return null;
	}
	
	public void checkExcluir() {
		beginConversation();
		if (this.model != null && this.model.isPersistent()) {
			try {
				planoMonitoramentoBO.validateExcluir(model);
			} catch (SGIException e) {
				this.facesUtil.addWarningMessage(null, e.getMessage());
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para esta operação.");
		}
	}
	
	public List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByColeta(Coleta coleta) {
		return planoMonitoramentoBO.getAllColetaParametroMonitoramentoByColeta(coleta);
	}
	public boolean isEdit() {
		return edit;
	}

	public void setEdit(boolean edit) {
		this.edit = edit;
	}

	public boolean isTipoPlanoDefinido() {
		return tipoPlanoDefinido;
	}

	public void setTipoPlanoDefinido(boolean tipoPlanoDefinido) {
		this.tipoPlanoDefinido = tipoPlanoDefinido;
	}
	
	public void setPassoAtualAmostras() {
		changeStatusIncompleto();
		model = planoMonitoramentoBO.save(model);
		setPlanoPassoAtual(getTabAmostras()+1);
	}

	public Integer getPassoAtual() {
		return passoAtual;
	}

	public void setPassoAtual(Integer passoAtual) {
		this.passoAtual = passoAtual;
	}

	public Boolean getShouldChangeSituacaoIncompleto() {
		return shouldChangeSituacaoIncompleto;
	}

	public void setShouldChangeSituacaoIncompleto(
			Boolean shouldChangeSituacaoIncompleto) {
		this.shouldChangeSituacaoIncompleto = shouldChangeSituacaoIncompleto;
	}
	
	@Override
	public String lazySearch() {
		DualListModel<PontoMonitoramento> pontos = demandaLocalizarMB.getPontoMonitoramentosDualList();
		if (pontos.getTarget().size() > 0) {
			filters.put("pontoMonitoramentos", pontos.getTarget());
		}
		return super.lazySearch();
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(PlanoMonitoramento.class, planoMonitoramentoBO, filters);
		}
	}

	public CorpoDagua getCorpoDagua() {
		return corpoDagua;
	}

	public void setCorpoDagua(CorpoDagua corpoDagua) {
		this.corpoDagua = corpoDagua;
	}

	/**
	 * Método para validar a situação do plano de monitoramento 
	 */
	public void validateImpressaoPontoMonitoramento() {
		if (this.model != null && this.model.isPersistent()) {
			if (!this.model.getSituacao().equals(SituacaoPlanoMonitoramento.AUTORIZADO)) {
				this.facesUtil.addWarningMessage(null, "Para a impressão do(s) ponto(s) de monitoramento(s) o plano deve possuir situação autorizado.");
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um plano de monitoramento com situação autorizado na listagem abaixo.");
		}
	}

	/**
	 * Método para impressão do(s) ponto(s) de monitoramento do plano de monitoramento selecioando
	 */
	public void impressaoPontoMonitoramento() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection(); 
		try {
			JasperPrint print = planoMonitoramentoBO.imprimirPontoMonitoramentoByPlanoMonitoramento(reportUtil.getCaminhoArquivo(), this.model, conn);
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
	}
	
	/**
	 * Método para validar a situação do plano de monitoramento 
	 */
	public void validateImpressaoEtiquetasAmostra() {
		if (this.model != null && this.model.isPersistent()) {
			try {
				planoMonitoramentoBO.validateImprimirEtiquetas(this.model);
			}  catch (SGIException e) {
				this.facesUtil.addWarningMessage(null, e.getMessage());
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um plano de monitoramento com situação autorizado na listagem abaixo.");
		}
	}
	
	/**
	 * Método para impressão das etiquetas de amostra do plano de monitoramento selecionado.
	 */
	public void impressaoEtiquetasAmostra() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection(); 
		String unidadeColetadora = "";
		try {
			if (ucca != null) {
				unidadeColetadora = "IMASUL / " + ucca.getSigla();
			}
			JasperPrint print = planoMonitoramentoBO.imprimirEtiquetasAmostraByPlanoMonitoramento(reportUtil.getCaminhoArquivo(), this.model, unidadeColetadora, conn);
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
	}
	
	public void gerarFichaColeta() {
		if (responsavelImprimirColetas.equals("IMASUL")) {
			validacaoUtil.assertRequired(tecnicoImprimirColetas, "Técnico responsável - Preenchimento obrigatório", "tecnicoWrap2");
		} else {
			validacaoUtil.assertRequired(responsavelColeta, "Pessoa Responsável - Preenchimento obrigatório", "responsavelWrap");
			validacaoUtil.assertRequired(unidadeColetora, "Unidade Coletadora - Preenchimento obrigatório", "unidadeWrap");
			
		}
		if (!validacaoUtil.isValid()) return;

		try {
			planoMonitoramentoBO.gerarFichaColetas(model, tecnicoImprimirColetas, outrosTecnicos, responsavelColeta, unidadeColetora);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		}
	}
	
	/**
	 * Método para impressão das fichas de coleta do plano de monitoramento selecionado.
	 */
	public void impressaoFichaColeta() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection();
		String unidadeColetadora = "";
		String coordenador = "";
		String telefone = "";
		try {
			if (tecnicoImprimirColetas == null) {
				unidadeColetadora = unidadeColetora.getNomeCompleto();
			} else {
				if (ucca != null) {
					unidadeColetadora = "ÓRGÃO AMBIENTAL / " + ucca.getSigla();
					if (ucca.getGerente() != null) {
						coordenador = ucca.getGerente().getNomePessoa();
						telefone = ucca.getGerente().getTelefone();
					}
				}
			}
			JasperPrint print = planoMonitoramentoBO.imprimirFichaColeta(reportUtil.getCaminhoArquivo(), this.model, unidadeColetadora, coordenador, telefone, conn);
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
	}
	
	public String savePontosNaoDefinidos() {
		try {
			List<Coleta> coletas = new ArrayList<>(coletasPlanoMonitoramentoLaboratorio);
			Coleta coletaDefault = coletas.get(0);
			coletas.remove(0);
			for(Coleta coleta : coletas){
				coletaBO.deleteAmostraAndColetaParametroMonitoramento(coleta, DeterminacaoParametroMonitoramento.LABORATORIO);
			}
			planoMonitoramentoBO.savePontosNaoDefinidos(coletaDefault, coletas);
			
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return null;
	}

	public PessoaFisica getTecnicoImprimirColetas() {
		return tecnicoImprimirColetas;
	}

	public void setTecnicoImprimirColetas(PessoaFisica tecnicoImprimirColetas) {
		this.tecnicoImprimirColetas = tecnicoImprimirColetas;
	}
	
	public void preRenderViewDefault() {
		securityMB.check("MOD_PLANOMONITORAMENTO",false,"VIEW");
		beginConversation();
	}
	
	public void addOutroTecnico() {
		validacaoUtil.assertRequired(coletaTecnico.getTecnico(), "Técnico responsável - Preenchimento obrigatório", "tecnicoWrap");
		validacaoUtil.assertRequired(coletaTecnico.getColeta(), "Ponto de Monitoramento - Preenchimento obrigatório", "attr_coleta");
		if (!validacaoUtil.isValid()) return;
		
		outrosTecnicos.add(coletaTecnico);
		coletaTecnico = new ColetaTecnico();
	}

	public void deleteOutroTecnico(ColetaTecnico coletaTecnico) {
		outrosTecnicos.remove(coletaTecnico);
	}

	
	public ColetaTecnico getColetaTecnico() {
		return coletaTecnico;
	}

	public void setColetaTecnico(ColetaTecnico coletaTecnico) {
		this.coletaTecnico = coletaTecnico;
	}
	
	public void handleSelectUnidadeColetadora(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			unidadeColetora  = (Pessoa) event.getObject();
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel encontrar a unidade coletora.");
		}
	}

	public void handleSelectResponsavelColeta(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			responsavelColeta = (PessoaFisica) event.getObject();
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar responsavel técnico.");
		}
	}
	
	public void recuperarColetasParaReplicarConfiguracao(){
		try {
			PrimefacesUtil.addCallbackParam("isConfigReplicable", false);
			if(!pontosNaoDefinidos){
				coletasParaReplicacaoAmostra = planoMonitoramentoBO.getColetasParaReplicacaoAmostra(amostra, coletasPlanoMonitoramentoLaboratorio);
				if(!coletasParaReplicacaoAmostra.isEmpty()){
					PrimefacesUtil.addCallbackParam("isConfigReplicable", true);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return;
		}
	}
	
	public void replicarAmostraParaColeta(){
		try {
			if(coletasParaReplicacaoAmostraSelected == null || coletasParaReplicacaoAmostraSelected.length == 0){
				facesUtil.addErrorMessage("dialogReplicaAmostraMessages", "Favor selecionar um ou mais Pontos.");
				return;
			}
			planoMonitoramentoBO.replicarAmostra(coletasParaReplicacaoAmostraSelected, this.amostra);
			coletasParaReplicacaoAmostraSelected = null;
			coletasParaReplicacaoAmostra = new ArrayList<Coleta>();
		} catch (Exception e) {
			log.debug(e.getCause());
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao associar a Amostra as outras Coletas.");
		}
	}
	
	public void cancelarDialogReplicacao(){
		PrimefacesUtil.addCallbackParam("isConfigReplicable", false);
		coletasParaReplicacaoAmostra = new ArrayList<>();
		coletasParaReplicacaoAmostraSelected = null;
	}
	
	public List<Coleta> getColetasParaReplicacaoAmostra() {
		return coletasParaReplicacaoAmostra;
	}

	public void setColetasParaReplicacaoAmostra(
			List<Coleta> coletasParaReplicacaoAmostra) {
		this.coletasParaReplicacaoAmostra = coletasParaReplicacaoAmostra;
	}

	public PessoaFisica getResponsavelColeta() {
		return responsavelColeta;
	}

	public void setResponsavelColeta(PessoaFisica responsavelColeta) {
		this.responsavelColeta = responsavelColeta;
	}

	public Pessoa getUnidadeColetora() {
		return unidadeColetora;
	}

	public void setUnidadeColetora(Pessoa unidadeColetora) {
		this.unidadeColetora = unidadeColetora;
	}

	public String getTipoUnidadeColedora() {
		return tipoUnidadeColedora;
	}

	public void setTipoUnidadeColedora(String tipoUnidadeColedora) {
		this.tipoUnidadeColedora = tipoUnidadeColedora;
	}

	@Override
	public void clearFilters() {

		demandaLocalizarMB.filtersPontoMonitoramento.clear();
		demandaLocalizarMB.getPontoMonitoramentoTargetList().clear();
		demandaLocalizarMB.getPontoMonitoramentosDualList().setTarget(demandaLocalizarMB.getPontoMonitoramentoTargetList());
		demandaLocalizarMB.getPontoMonitoramentosDualList();

		
		super.clearFilters();
	}

	public boolean isCopiar() {
		return copiar;
	}

	public void setCopiar(boolean copiar) {
		this.copiar = copiar;
	}
	
	public Amostra getAmostra() {
		return amostra;
	}
	
	public void setAmostra(Amostra amostra) {
		this.amostra = amostra;
	}
	
	public int getTabDadosGerais() {
		return TAB_DADOSGERAIS;
	}

	public int getTabPontos() {
		return TAB_PONTOS;
	}

	public int getTabDemandas() {
		return TAB_DEMANDAS;
	}

	public int getTabParametros() {
		return TAB_PARAMETROS;
	}
	
	public int getTabAmostras() {
		return TAB_AMOSTRAS;
	}

	public int getTabResumo() {
		return TAB_RESUMO;
	}
	
	public Coleta[] getColetasParaReplicacaoAmostraSelected() {
		return coletasParaReplicacaoAmostraSelected;
	}
	
	public void setColetasParaReplicacaoAmostraSelected(
			Coleta[] coletasParaReplicacaoAmostraSelected) {
		this.coletasParaReplicacaoAmostraSelected = coletasParaReplicacaoAmostraSelected;
	}
	
	public boolean isAutorizado(){
		if (model.getSituacao() != null && model.getSituacao().equals(SituacaoPlanoMonitoramento.AUTORIZADO)) {
			return true;
		}
		
		return false;
	}
	
	@PostConstruct
	private void init(){
		Calendar dataAtual = Calendar.getInstance();
		filters.put("dataInicio1" ,DateUtil.firstDayInYear(dataAtual.get(Calendar.YEAR))) ;
	}

	public String getCpfResponsavelColeta() {
		return cpfResponsavelColeta;
	}

	public void setCpfResponsavelColeta(String cpfResponsavelColeta) {
		this.cpfResponsavelColeta = cpfResponsavelColeta;
	}
	
	public void viewOrderPontosMonitoramtento() {
		this.listPontoMonitoramentoToReorder = new ArrayList<>();
		
		for (PontoMonitoramento ponto : this.listPontosMonitoramento) {
			this.listPontoMonitoramentoToReorder.add(ponto.getNumeroECodigoImasul());
		}
	}
	
	public void saveOrderPontosMonitoramento() {
		List<PontoMonitoramento> listSorted = new LinkedList<PontoMonitoramento>();
		
		for (String pontoOrdenado : listPontoMonitoramentoToReorder) {
			for (PontoMonitoramento pontoMonitoramento : listPontosMonitoramento) {
				if(pontoMonitoramento.getNumeroECodigoImasul().equals(pontoOrdenado)) {
					listSorted.add(pontoMonitoramento);
				}
			}
		}
		
		this.listPontosMonitoramento = listSorted;
	}

	public List<String> getListPontoMonitoramentoToReorder() {
		return listPontoMonitoramentoToReorder;
	}

	public void setListPontoMonitoramentoToReorder(
			List<String> listPontoMonitoramentoToReorder) {
		this.listPontoMonitoramentoToReorder = listPontoMonitoramentoToReorder;
	}
	
	
}				