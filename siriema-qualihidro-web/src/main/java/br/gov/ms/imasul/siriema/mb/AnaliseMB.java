package br.gov.ms.imasul.siriema.mb;

import java.text.SimpleDateFormat;
import java.util.*;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.application.FacesMessage;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.SortOrder;

import br.gov.ms.imasul.siriema.datamodel.AnaliseDataModel;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;

/**
 * 
 */
@Named
@ConversationScoped
public class AnaliseMB extends BaseMB<Analise> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Date dataInicio;
	
	private String horaInicio;
	
	private Date dataTermino;
	
	private String horaTermino;

	@Inject
	private PessoaFisicaMB pessoaFisicaMB;

    @EJB
    private IAnaliseBO analiseBO;

    @EJB
    private IParametroMonitoramentoBO parametroMonitoramentoBO;

    @EJB
    private IPlanoMonitoramentoBO planoMonitoramentoBO;

    @EJB
    private IColetaParametroMonitoramentoBO coletaParametroMonitoramentoBO;

    @Inject
    private GrupoBO grupoBO;

    @EJB
    private IUsuarioBO usuarioBO;


    private VariavelAnalise variavelAnalise = new VariavelAnalise();

    private List<VariavelAnalise> listaVariavelAnalises = new ArrayList<VariavelAnalise>();

    public List<VariavelAnalise> getListaVariavelAnalises() {
        return listaVariavelAnalises;
    }

    public void setListaVariavelAnalises(List<VariavelAnalise> listaVariavelAnalises) {
        this.listaVariavelAnalises = listaVariavelAnalises;
    }

    private List<VariavelAnaliseParametroMonitoramento> variaveisAnaliseParametroDialog = new ArrayList<>();
    private VariavelAnaliseParametroMonitoramento variavelAnaliseParametroMonitoramento = new VariavelAnaliseParametroMonitoramento();

    private boolean edit = false;

    @Inject
    private SecurityMB securityMB;

    private ParametroMonitoramento parametroMonitoramentoAnalise;

    private PlanoMonitoramento planoMonitoramentoAnalise;

    private List<ColetaParametroMonitoramento> coletaParametroMonitoramentos = new ArrayList<>();
    Map<Integer, ColetaParametroMonitoramento> resultadosParametroMonitoramento = new HashMap<>();

    private List<AnaliseDataModel> listaAnaliseDataModel = new ArrayList<>();

    private int indexVariaveis;

    @Inject
    UploadMB uploadMB;

    @EJB
    IColetaParametroMonitoramentoContestacaoBO coletaParametroMonitoramentoContestacaoBO;

    public String viewRealizar() {
        model = new Analise();
        model.setResiduos(true);
        return "realizar?faces-redirect=true";
    }

	public String viewDesprezar() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			//Análises que jé possuam seus resultados aprovados Não podem ser desprezadas
			if (model != null && model.getColetaParametroMonitoramento().getSituacao() != null && model.getColetaParametroMonitoramento().getSituacao().equals(SituacaoParametroMonitoramento.APROVADO)) {
				this.facesUtil.addWarningMessage(null, "Não é possível desprezar uma Análise que possua seu resultado aprovado.");
				return null;
			}
			
			if (model != null && model.getSituacao() != null && !model.getSituacao().equals(SituacaoAnalise.REALIZADA)) {
				facesUtil.addWarningMessage(null, "Somente é permitido desprezar Análises que jé tenham sido realizadas.");
				return null;
			}

			beginConversation();
			return "desprezar?faces-redirect=true";
		}
	}

    public boolean saveGeneric() {
        try {
            if (listaAnaliseDataModel.isEmpty()) {
                AnaliseDataModel analiseDataModel = new AnaliseDataModel();
                analiseDataModel.setAnalise(this.model);
                criaAnalise(analiseDataModel);
                analiseDataModel = atualizarVariavelAnalises(listaVariavelAnalises, analiseDataModel);
                saveListaAnalise(analiseDataModel);
            } else {
                for (AnaliseDataModel analiseDataModel : listaAnaliseDataModel) {
                    if (criaAnalise(analiseDataModel) == null) {
                        return false;
                    }
                    if (!edit) {
                        analiseDataModel = atualizarVariavelAnalises(listaVariavelAnalises, analiseDataModel);
                        analiseDataModel.getAnalise().setVariavelAnalises(analiseDataModel.getVariaveisAnalise());
                    }
                    saveListaAnalise(analiseDataModel);
                }
            }
            endConversation();

        } catch (SGIException e) {
            this.facesUtil.addErrorMessage(null, e.getMessage());
            return false;
        }
        return true;
    }

    public String saveContestacao() {
        if (!saveGeneric()) {
            return null;
        }
        return facesUtil.redirectToPageWithMessage("/qualihidro/analise/default", "Resultado alterado com sucesso! ", SGIException.Level.INFO);
    }


    public String saveRealizar() {
        if (!saveGeneric()) {
            return null;
        }
        facesUtil.redirectToPageWithMessage("editar?faces-redirect=true", "Análise salva com sucesso! ", SGIException.Level.INFO);
        return viewDefaultRedirect();
    }

    private AnaliseDataModel atualizarVariavelAnalises(List<VariavelAnalise> variaveis, AnaliseDataModel analiseDataModel) {
        if (analiseDataModel.getAnalise().getVariavelAnalises() == null) {
            analiseDataModel.getAnalise().setVariavelAnalises(new ArrayList<VariavelAnalise>());
        }
        analiseDataModel.getAnalise().getVariavelAnalises().clear();
        analiseDataModel.getAnalise().getVariavelAnalises().addAll(listaVariavelAnalises);

        setAnalise(listaVariavelAnalises, analiseDataModel.getAnalise());

        return analiseDataModel;
    }

	public List<VariavelAnalise> setAnalise(List<VariavelAnalise> variaveisAnalise, Analise analise){
		for (VariavelAnalise variavelAnalise : variaveisAnalise) {
			variavelAnalise.setAnalise(analise);
		}
		return variaveisAnalise;
	}
	
	public AnaliseDataModel criaAnalise(AnaliseDataModel analiseDataModel){
		
		String[] timeInicio = horaInicio.split(":");
		String[] timeTermino = horaTermino.split(":");

        if (Integer.parseInt(timeInicio[0]) > 23 || Integer.parseInt(timeInicio[1]) > 59) {
            facesUtil.addErrorMessage(null, "Hora de Início inválida.");
            return null;
        }

        if (Integer.parseInt(timeTermino[0]) > 23 || Integer.parseInt(timeTermino[1]) > 59) {
            this.facesUtil.addErrorMessage(null, "Hora de Término inválida.");
            return null;
        }

        Calendar calInicio = Calendar.getInstance();
        calInicio.setTime(dataInicio);
        calInicio.set(Calendar.HOUR_OF_DAY, Integer.parseInt(timeInicio[0]));
        calInicio.set(Calendar.MINUTE, Integer.parseInt(timeInicio[1]));
        calInicio.set(Calendar.SECOND, 0);
        calInicio.set(Calendar.MILLISECOND, 0);

        Date dataHoraInicio = calInicio.getTime();

        Calendar calTermino = Calendar.getInstance();
        calTermino.setTime(dataTermino);
        calTermino.set(Calendar.HOUR_OF_DAY, Integer.parseInt(timeTermino[0]));
        calTermino.set(Calendar.MINUTE, Integer.parseInt(timeTermino[1]));
        calTermino.set(Calendar.SECOND, 0);
        calTermino.set(Calendar.MILLISECOND, 0);

        Date dataHoraTermino = calTermino.getTime();

        if (dataHoraTermino.before(dataHoraInicio)) {
            this.facesUtil.addErrorMessage(null, "A Data de Término não pode ser anterior à Data de Início.");
            return null;
        }

        if (analiseDataModel.getAnalise().getColetaParametroMonitoramento().getColeta().getDataHoraRealizacao() == null) {
            this.facesUtil.addErrorMessage(null, "Esta coleta " + analiseDataModel.getAnalise().getColetaParametroMonitoramento().getColeta().getNumero() + " não possui data de realização. Favor inserir a data antes de continuar o processo.");
            return null;
        }

        Date dataRealizacaoDaColeta = analiseDataModel.getAnalise().getColetaParametroMonitoramento().getColeta().getDataHoraRealizacao();

        if (dataInicio.before(dataRealizacaoDaColeta)) {
            this.facesUtil.addErrorMessage(null, "A data de início da análise não pode acontecer antes da Data de Término do Plano de Monitoramento e/ou da Coleta.");
            return null;
        }
        analiseDataModel.getAnalise().setDataHoraInicio(dataHoraInicio);
        analiseDataModel.getAnalise().setDataHoraTermino(dataHoraTermino);
        analiseDataModel.getAnalise().setArquivoCalculo(model.getArquivoCalculo());
        analiseDataModel.getAnalise().setObservacoes(model.getObservacoes());
        analiseDataModel.getAnalise().setResiduos(model.getResiduos());
        analiseDataModel.getAnalise().setDescritivoResiduos(model.getDescritivoResiduos());
        if (analiseDataModel.getColetaParametroMonitoramento() != null) {
            analiseDataModel.getAnalise().setValor(analiseDataModel.getColetaParametroMonitoramento().getValor());
        }
        handleUpload();
        return analiseDataModel;
    }

    public void saveListaAnalise(AnaliseDataModel analiseDataModel) {
        if (edit) {
            analiseBO.saveEdit(model);
        } else {
            analiseBO.realizar(analiseDataModel.getAnalise(), getSessionTecnico());
        }
    }

    public void setDataHoras() {

    }

    public Date getDataInicio() {
        return dataInicio;
    }

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public String getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(String horaInicio) {
		this.horaInicio = horaInicio;
	}

	public Date getDataTermino() {
		return dataTermino;
	}

	public void setDataTermino(Date dataTermino) {
		this.dataTermino = dataTermino;
	}

	public String getHoraTermino() {
		return horaTermino;
	}


    public void setHoraTermino(String horaTermino) {
        this.horaTermino = horaTermino;
    }

    public String justificar() {
        try {
            if (edit) {
                analiseBO.save(model);
            } else {
                model = analiseBO.justificar(model, getSessionTecnico());
            }
            return viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    public String repetir() {
        try {
            if (edit) {
                analiseBO.save(model);
            } else {
                model = analiseBO.repetir(model);
            }
            return viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    public String desprezar() {
        try {
            if (edit) {
                model = analiseBO.save(model);
            } else {
                model = analiseBO.desprezar(model);
            }
            return viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    public PessoaFisica getSessionTecnico() throws SGIException {
        return (PessoaFisica) pessoaFisicaMB.getSessionPessoaFisica();
    }

    private boolean validarJustificar() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return false;
        } else if (model.getSituacao() == null || !model.getSituacao().equals(SituacaoAnalise.PREVISTA)) {
            this.facesUtil.addWarningMessage(null, "Somente é permitido justificar Análises com situação Prevista.");
            return false;
        } else if (model.getColetaParametroMonitoramento() != null && model.getColetaParametroMonitoramento().getAmostra() != null && model.getColetaParametroMonitoramento().getAmostra().getSituacao().equals(SituacaoAmostra.PENDENTE)) {
            //Impedindo justificar Análises de Amostras com situação Pendente
            this.facesUtil.addWarningMessage(null, "Não é permitido justificar Análises de Amostras com situação Pendente.");
            return false;
        }
        return true;
    }

    public String viewJustificar() {
        if (!validarJustificar()) {
            return null;
        }

        beginConversation();
        return "justificar?faces-redirect=true";

    }

    private boolean validarRepetir() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return false;
        }

        if (model.getSituacao() == null || !model.getSituacao().equals(SituacaoAnalise.REALIZADA)) {
            this.facesUtil.addWarningMessage(null, "Somente é permitido repetir Análises que já tenham sido realizadas.");
            return false;
        }

        //Verifica se o usuério tem permissão para repetir Análise com resultados validados
        if (model.getColetaParametroMonitoramento().getSituacao() != null
                && model.getColetaParametroMonitoramento().getSituacao().equals(SituacaoParametroMonitoramento.VALIDADO)
                && !securityMB.hasUserPermissionInModule("MOD_ANALISE", false, "REPETIRANALISEVALIDADA")) {
            this.facesUtil.addWarningMessage(null, "Não é possível repetir uma Análise que possua seu resultado validado.");
            return false;
        }

        //Análises que jé possuam seus resultados aprovados Não podem ser repetidas
        if (model != null && model.getColetaParametroMonitoramento().getSituacao() != null && model.getColetaParametroMonitoramento().getSituacao().equals(SituacaoParametroMonitoramento.APROVADO)) {
            this.facesUtil.addWarningMessage(null, "Não é possével repetir uma Análise que possua seu resultado aprovado.");
            return false;
        }
        return true;
    }

    public String viewRepetir() {
        if (!validarRepetir()) {
            return null;
        }

        beginConversation();
        return "repetir?faces-redirect=true";
    }

    public void addVariavelAnalise() {
        try {
            if (!validacaoUtil
                    .assertRequired(variavelAnaliseParametroMonitoramento.getNome(), "Variável da Análise - Preenchimento obrigatório.", "variaveisAnalise")
                    .assertRequired(variavelAnalise.getValorVariavel(), "Valor da Variável - Preenchimento obrigatório.", "variaveisAnalise")
                    .isValid()) return;

            VariavelAnalise novoValorVariavelAnalise = new VariavelAnalise();
            novoValorVariavelAnalise.setNomeVariavel(variavelAnaliseParametroMonitoramento.getNome());
            novoValorVariavelAnalise.setValorVariavel(variavelAnalise.getValorVariavel());
            novoValorVariavelAnalise.setAnalise(model);
            novoValorVariavelAnalise.setOrdemVariavel(variavelAnaliseParametroMonitoramento.getOrdem());
            novoValorVariavelAnalise.setId(variavelAnaliseParametroMonitoramento.getId());

            variavelAnalise = new VariavelAnalise();
            variavelAnaliseParametroMonitoramento = new VariavelAnaliseParametroMonitoramento();

            if (containsVariableInListAnalise(novoValorVariavelAnalise)) {
                this.facesUtil.addErrorMessage("mensageDialog_variavelId", "Não é permitido adicionar variável que já foi inserida. ");
                return;
            }

            listaAnaliseDataModel.get(indexVariaveis).getVariaveisAnalise().add(novoValorVariavelAnalise);
            model.getVariavelAnalises().add(novoValorVariavelAnalise);
            getVariaveisParametroMonitoramento();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean containsVariableInListAnalise(VariavelAnalise variavelAnalise) {
        for (VariavelAnalise variavel : listaAnaliseDataModel.get(indexVariaveis).getVariaveisAnalise()) {
            if (variavel.getNomeVariavel() != null && variavelAnalise.getNomeVariavel() != null) {
                if (variavel.getNomeVariavel().trim().toUpperCase().equals(variavelAnalise.getNomeVariavel().trim().toUpperCase())) {
                    return true;
                }
            }
        }
        return false;
    }

    public VariavelAnalise getVariavelAnalise() {
        return variavelAnalise;
    }


    public void setVariavelAnalise(VariavelAnalise variavelAnalise) {
        this.variavelAnalise = variavelAnalise;
    }


    public List<VariavelAnalise> listaVariavelAnalises() {
        return listaVariavelAnalises;
    }


    public void setVariavelAnalises(List<VariavelAnalise> listaVariavelAnalises) {
        this.listaVariavelAnalises = listaVariavelAnalises;
    }

    private boolean validarEdit() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return false;
        }

        //Verifica se o usuário tem permissão para editar Análise com resultados aprovados
        boolean editarAprovada = securityMB.hasUserPermissionInModule("MOD_ANALISE", false, "EDITARANALISEAPROVADA");
        //Verifica se o usuário tem permissão para editar Análise com resultados validados
        boolean editarValidada = securityMB.hasUserPermissionInModule("MOD_ANALISE", false, "EDITARANALISEVALIDADA");
        //Verifica se o usuário tem permissão para editar Análise de outros técnicos
        boolean superTecnico = false;
        boolean isTemContestacaoPendente = isTemContestacaoPendente();
        if (editarAprovada || editarValidada) {
            superTecnico = true;
        }

        //Análises com situação Prevista ou Cancelada não possuem informações a serem alteradas, por isso Não devem ser disponibilizadas para edição
        if (model.getSituacao().equals(SituacaoAnalise.PREVISTA) || model.getSituacao().equals(SituacaoAnalise.CANCELADA)) {
            facesUtil.addWarningMessage(null, "Não é possível editar análises com situação prevista ou cancelada.");
            return false;
        }

        //Se o usuario logado nao for o tecnico responsavel pela analise, verificar se o mesmo tem permissao especial para editar qualquer analise
        if (!getSessionTecnico().equals(model.getTecnicoResponsavel()) && !superTecnico) {
            facesUtil.addWarningMessage(null, "Edição permitida somente ao Técnico Responsável.");
            return false;
        }

        //Caso Não tenha permissão de editar Análises com resultados aprovados
        if (!editarAprovada && model.getColetaParametroMonitoramento().getSituacao() != null && model.getColetaParametroMonitoramento().getSituacao().equals(SituacaoParametroMonitoramento.APROVADO) && !isTemContestacaoPendente) {
            facesUtil.addWarningMessage(null, "Seu Usuário não tem permissão para editar uma Análise que possua resultado aprovado.");
            return false;
        }

        //Caso Não tenha permissão de editar Análises com resultados validados
        if (!editarValidada && model.getColetaParametroMonitoramento().getSituacao() != null && model.getColetaParametroMonitoramento().getSituacao().equals(SituacaoParametroMonitoramento.VALIDADO) && !isTemContestacaoPendente) {
            facesUtil.addWarningMessage(null, "Seu Usuário não tem permissão para editar uma Análise que possua resultado validado.");
            return false;
        }
        return true;
    }

    private String returnEdit() {
        switch (model.getSituacao()) {
            case REALIZADA:
                populateDataHoraInicioTermino();
                if (isTemContestacaoPendente()) {
                    return "contestacao?faces-redirect=true";
                }
                return "editar?faces-redirect=true";
            case REPETIDA:
                return "repetir?faces-redirect=true";
            case JUSTIFICADA:
                return "justificar?faces-redirect=true";
            case DESPREZADA:
                return "desprezar?faces-redirect=true";
            default:
                return viewDefault();
        }
    }

    public String viewEdit() {

        if (!validarEdit()) {
            return null;
        }

        beginConversation();
        edit = true;
        model.getColetaParametroMonitoramento().setColetaParametroMonitoramentoContestacoes(coletaParametroMonitoramentoContestacaoBO.findAllByColetaParametroMonitoramentoAndDeterminacao(model.getColetaParametroMonitoramento(), DeterminacaoParametroMonitoramento.LABORATORIO));
        listaAnaliseDataModel = new ArrayList<>();
        AnaliseDataModel analiseDataModel = new AnaliseDataModel();
        analiseDataModel.setVariaveisAnalise(model.getVariavelAnalises());
        analiseDataModel.setAnalise(model);
        analiseDataModel.setColetaParametroMonitoramento(model.getColetaParametroMonitoramento());
        listaAnaliseDataModel.add(analiseDataModel);

        listaVariavelAnalises = analiseDataModel.getVariaveisAnalise();

        return returnEdit();
    }

    /**
     * Método para carregar as datas e horas de inicio e termino da analise
     */
    private void populateDataHoraInicioTermino() {
        if (this.model != null) {
            SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");
            if (this.model.getDataHoraInicio() != null) {
                dataInicio = model.getDataHoraInicio();
                horaInicio = formatoHora.format(dataInicio);
            }
            if (this.model.getDataHoraTermino() != null) {
                dataTermino = model.getDataHoraTermino();
                horaTermino = formatoHora.format(dataTermino);
            }
        }
    }

    private String returnDetail() {
        switch (model.getSituacao()) {
            case REALIZADA:
                return "detalhes/realizar?faces-redirect=true";
            case REPETIDA:
                return "detalhes/repetir?faces-redirect=true";
            case JUSTIFICADA:
                return "detalhes/justificar?faces-redirect=true";
            case DESPREZADA:
                return "detalhes/desprezar?faces-redirect=true";
            case PREVISTA:
            case CANCELADA:
                return "detalhes/previstaCancelada?faces-redirect=true";
            default:
                return null;
        }
    }

    @Override
    public String viewDetail() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        }

        beginConversation();
        listaVariavelAnalises = analiseBO.getVariavelAnalises(model);
        model.getColetaParametroMonitoramento().setColetaParametroMonitoramentoContestacoes(coletaParametroMonitoramentoContestacaoBO.findAllByColetaParametroMonitoramentoAndDeterminacao(model.getColetaParametroMonitoramento(), DeterminacaoParametroMonitoramento.LABORATORIO));
        populateDataHoraInicioTermino();

        return returnDetail();
    }

    @Override
    public String cancel() {
        return "/qualihidro/analise/" + super.viewDefaultRedirect();
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void lazySearchList() throws Exception {
        if (!filters.isEmpty()) {
            lazyList = new FilteredLazyDataModel(Analise.class, analiseBO, filters);
        }
    }

    @Override
    public List<Analise> getList() {
        try {
            if (list == null) {
                list = analiseBO.findAll();
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return list;
    }

    public void loadLazyList() throws Exception {
        lazyList = new BaseLazyDataModel<Analise>() {
            /**
             *
             */
            private static final long serialVersionUID = 1L;

            @Override
            public List<Analise> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
                datasource = analiseBO.findAllNaoCanceladas(startingAt, maxPerPage, sortField, getSortOrder(sortOrder));

                if (getRowCount() == 0) {
                    setRowCount(analiseBO.findAllNaoCanceladasCount().intValue());
                }

                setPageSize(maxPerPage);

                return datasource;
            }
        };
    }

    public List<VariavelAnaliseParametroMonitoramento> getVariaveisParametroMonitoramento() {
        ComparableVariavelAnalise compare = new ComparableVariavelAnalise();
        if (model.getColetaParametroMonitoramento() == null) {
            model.setColetaParametroMonitoramento(new ColetaParametroMonitoramento());
            if (model.getVariavelAnalises() == null) {
                model.setVariavelAnalises(new ArrayList<VariavelAnalise>());
            }
        }
        List<VariavelAnaliseParametroMonitoramento> orderVariaveisLista = parametroMonitoramentoBO.
                getVariavelAnaliseParametroMonitoramentos(model.getColetaParametroMonitoramento().getParametroMonitoramento());


        Collections.sort(orderVariaveisLista, compare);

	     return orderVariaveisLista; 
	}
	
	public List<VariavelAnaliseParametroMonitoramento> getVariaveisParametroByParametro(ParametroMonitoramento parametroMonitoramento){
		return parametroMonitoramentoBO.getVariavelAnaliseParametroMonitoramentos(parametroMonitoramento);
	}
	
	public List<VariavelAnaliseParametroMonitoramento>buscaNomeVariaveisParametroMonitoramento() {
		return parametroMonitoramentoBO.getVariavelAnaliseParametroMonitoramentos(model.getColetaParametroMonitoramento().getParametroMonitoramento());
	}
	
	
	public ParametroMonitoramento getParametroMonitoramentoFiltrado() {
		return parametroMonitoramentoAnalise;
	}

	public void setParametroMonitoramentoFiltrado(
			ParametroMonitoramento parametroMonitoramentoFiltrado) {
		this.parametroMonitoramentoAnalise = parametroMonitoramentoFiltrado;
	}
	
	public PlanoMonitoramento getPlanoMonitoramentoAnalise() {
		return planoMonitoramentoAnalise;
	}

    public void setPlanoMonitoramentoAnalise(
            PlanoMonitoramento planoMonitoramentoAnalise) {
        this.planoMonitoramentoAnalise = planoMonitoramentoAnalise;
    }

    public List<ColetaParametroMonitoramento> getColetaParametroMonitoramentos() {
        return coletaParametroMonitoramentos;
    }

    public void setColetaParametroMonitoramentos(
            List<ColetaParametroMonitoramento> coletaParametroMonitoramentos) {
        this.coletaParametroMonitoramentos = coletaParametroMonitoramentos;
    }

    public Map<Integer, ColetaParametroMonitoramento> getResultadosParametroMonitoramento() {
        return resultadosParametroMonitoramento;
    }

    public void setResultadosParametroMonitoramento(
            Map<Integer, ColetaParametroMonitoramento> resultadosParametroMonitoramento) {
        this.resultadosParametroMonitoramento = resultadosParametroMonitoramento;
    }

    public List<AnaliseDataModel> getAnaliseDataModels() {
        return listaAnaliseDataModel;
    }

    public void setAnaliseDataModels(List<AnaliseDataModel> analiseDataModels) {
        this.listaAnaliseDataModel = analiseDataModels;
    }

    public int getIndexVariaveis() {
        return indexVariaveis;
    }

    public void setIndexVariaveis(int indexVariaveis) {
        this.indexVariaveis = indexVariaveis;
    }

    public List<AnaliseDataModel> getListaAnaliseDataModel() {
        Collections.sort(listaAnaliseDataModel, new Comparator<AnaliseDataModel>() {
            @Override
            public int compare(AnaliseDataModel o1,
                               AnaliseDataModel o2) {

                if (o1.getColetaParametroMonitoramento().getAmostra().getNumero() == null || o2.getColetaParametroMonitoramento().getAmostra().getNumero() == null) {
                    return 0;
                }

                return o1.getColetaParametroMonitoramento().getAmostra().getNumero().compareTo(o2.getColetaParametroMonitoramento().getAmostra().getNumero());
            }
        });

        return listaAnaliseDataModel;
    }

    public List<AnaliseDataModel> getVariaveisAnalise() {
        Collections.sort(getVariaveisAnalise(), new Comparator<AnaliseDataModel>() {

            @Override
            public int compare(AnaliseDataModel o1, AnaliseDataModel o2) {

                return 0;
            }
        });
        return getListaAnaliseDataModel();

    }

    public void setListaAnaliseDataModel(
            List<AnaliseDataModel> listaAnaliseDataModel) {
        this.listaAnaliseDataModel = listaAnaliseDataModel;
    }

    public ParametroMonitoramento getParametroMonitoramentoAnalise() {

        return parametroMonitoramentoAnalise;
    }

    public void setParametroMonitoramentoAnalise(
            ParametroMonitoramento parametroMonitoramentoAnalise) {
        this.parametroMonitoramentoAnalise = parametroMonitoramentoAnalise;
    }

    public List<VariavelAnaliseParametroMonitoramento> getVariaveisAnaliseParametroDialog() {
        return variaveisAnaliseParametroDialog;
    }

    public void setVariaveisAnaliseParametroDialog(
            List<VariavelAnaliseParametroMonitoramento> variaveisAnaliseParametroDialog) {
        this.variaveisAnaliseParametroDialog = variaveisAnaliseParametroDialog;
    }

    public VariavelAnaliseParametroMonitoramento getVariavelAnaliseParametroMonitoramento() {
        return variavelAnaliseParametroMonitoramento;
    }

    public void setVariavelAnaliseParametroMonitoramento(
            VariavelAnaliseParametroMonitoramento variavelAnaliseParametroMonitoramento) {
        this.variavelAnaliseParametroMonitoramento = variavelAnaliseParametroMonitoramento;
    }

    public List<PlanoMonitoramento> getPlanoMonitoramentoAnalisePrevista() {
        if (parametroMonitoramentoAnalise != null) {
            return planoMonitoramentoBO.getallByAnalisePrevistaAndParametroMonitoramento(parametroMonitoramentoAnalise);
        }
        return null;
    }

    public List<ColetaParametroMonitoramento> recuperaColetaParametroMonitoramentoByParametroAndPlano() {
        if (planoMonitoramentoAnalise != null && parametroMonitoramentoAnalise != null) {

            coletaParametroMonitoramentos.clear();
            coletaParametroMonitoramentos = findColetaParametroMonitoramentoByParametroAndPlano();
            criarAnaliseDataModel();

            return coletaParametroMonitoramentos;
        }
        return null;
    }

    public List<ColetaParametroMonitoramento> findColetaParametroMonitoramentoByParametroAndPlano() {
        return coletaParametroMonitoramentoBO
                .findAllByParametroMonitoramentoAndPlanoMonitoramento(
                        planoMonitoramentoAnalise,
                        parametroMonitoramentoAnalise);
    }

    public void criarAnaliseDataModel() {
        listaAnaliseDataModel.clear();
        for (ColetaParametroMonitoramento cpm : coletaParametroMonitoramentos) {
            Analise analise = analiseBO.findByColetaParametroMonitoramentoSituacao(cpm, SituacaoAnalise.PREVISTA);

            if (analise != null) {
                AnaliseDataModel analiseDataModel = new AnaliseDataModel();
                analiseDataModel.setColetaParametroMonitoramento(cpm);
                analiseDataModel.setAnalise(analise);
                analiseDataModel.getVariaveisAnalise().addAll(analise.getVariavelAnalises());

                listaAnaliseDataModel.add(analiseDataModel);
            }
        }
    }

    public List<VariavelAnalise> getVariavelAnalisesDialog() {
        if (!listaAnaliseDataModel.isEmpty()) {
            return getModelAnalise().getVariaveisAnalise();
        }
        return new ArrayList<>();
    }

    public void saveVariaveisAnalise() {
        model.getVariavelAnalises().addAll(listaVariavelAnalises);
        analiseBO.saveVariaveisAnalise(getModelAnalise().getAnalise(), getVariavelAnalisesDialog());
    }

    public List<VariavelAnaliseParametroMonitoramento> getVariaveisAnaliseParametro() {
        if (parametroMonitoramentoAnalise != null) {
            List<VariavelAnaliseParametroMonitoramento> variaveis = parametroMonitoramentoAnalise.getVariavelAnaliseParametroMonitoramentos();

            Collections.sort(variaveis, new Comparator<VariavelAnaliseParametroMonitoramento>() {
                @Override
                public int compare(VariavelAnaliseParametroMonitoramento o1, VariavelAnaliseParametroMonitoramento o2) {
                    if (o1.getNome() == null || o2.getNome() == null) {
                        return 0;
                    }
                    return o1.getNome().compareTo(o2.getNome());
                }
            });
            return variaveis;
        }

        return null;
    }

    public AnaliseDataModel getModelAnalise() {
        if (indexVariaveis >= 0) {
            return listaAnaliseDataModel.get(indexVariaveis);
        }
        return null;
    }

    public void removeRealizarVariavelAnalise(VariavelAnalise variavelAnalise) {
        listaVariavelAnalises().remove(variavelAnalise);
        model.getVariavelAnalises().remove(variavelAnalise);
    }

    public void removeVariavelAnaliseEdit(VariavelAnalise variavelAnalise) {
        listaAnaliseDataModel.get(indexVariaveis).getVariaveisAnalise().remove(variavelAnalise);
        model.getVariavelAnalises().remove(variavelAnalise);
    }

    public void uploadArquivoCalculo(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.model != null) {
                String path = uploadMB.doUpload(event);
                this.model.setArquivoCalculo(path);
            }
        }
    }

    private boolean isTemContestacaoPendente() {
        return getContestacaoPendente() != null;
    }

    private ColetaParametroMonitoramentoContestacao getContestacaoPendente() {
        for (ColetaParametroMonitoramentoContestacao contestacao : model.getColetaParametroMonitoramento().getColetaParametroMonitoramentoContestacoes()) {
            if (SituacaoContestacaoColeta.PENDENTE.equals(contestacao.getSituacaoContestacaoColeta())) {
                return contestacao;
            }
        }
        return null;
    }


}

