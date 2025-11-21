package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.imasul.siriema.exception.RelatorioQualiHidroException;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.RelatorioEnsaioWrapper;
import br.gov.ms.sgi.crud.annotation.Ucca;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FiltersUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import br.gov.ms.sgi.crud.view.util.UploadUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.primefaces.component.tabview.TabView;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.TransferEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.DualListModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.*;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.*;
import org.primefaces.component.tabview.TabView;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.TabCloseEvent;
import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 *
 */
@Named
@ConversationScoped
public class ColetaMB extends BaseMB<Coleta> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

	@EJB IColetaBO coletaBO;

    @EJB
    IRelatorioQualihidroBO relatorioQualihidroBO;

	@EJB IPontoMonitoramentoBO pontoMonitoramentoBO;

    @EJB
    IColetaParametroMonitoramentoContestacaoBO coletaParametroMonitoramentoContestacaoBO;

    @Inject
    UploadUtil uploadUtil;

    @Inject
	private UploadMB uploadMB;
	
	@Inject
	private SecurityMB securityMB;
	
	@Inject @Ucca
	private CentroInformacao ucca;
	
	private UploadedFile fichaDigitalizada;
	
	private ColetaImagem imagemSelecionada;
	
	private Boolean renderParametroMonitoramentoCampo = false;
	
	private Date dataRealizacaoColeta;
	
	private String horaRealizacaoColeta;
	
	private ColetaParametroMonitoramento coletaParametroMonitoramento = new ColetaParametroMonitoramento();

    private ColetaParametroMonitoramentoContestacao coletaParametroMonitoramentoContestacao = new ColetaParametroMonitoramentoContestacao();
	
	private Amostra amostra = new Amostra();
	
	private boolean checkAll = false;

    private boolean checkAllParametroRelatorioEnsaio = false;
	
	private String responsavelColetas = "IMASUL";
	
	private String tipoUnidadeColedora = "CPF";

    private List<Coleta> coletasSelecionadas;

    private List<ColetaParametroMonitoramento> coletaParametrosMonitoramentoSelecionados;

    private List<ColetaParametroMonitoramento> coletaParametrosMonitoramentoSelecionadosPorColeta;

    private List<RelatorioEnsaio> relatorios;

    private List<RelatorioEnsaioWrapper> relatoriosWrapper;

    private List<Interessado> interessados;

    private Interessado interessado;

    private int indexViewRelatorio;
    private int selecionarAba = -1;

    private String observacaoRelatorioEnsaio = "As coletas, as medições em campo e as análises laboratoriais seguem as normas definidas no Standard Methods for the Examination of Water and Wastewater, 22 nd Edition e Normas Técnicas da ABNT." +
            "Os Parâmetros: Temperatura de amostra, Temperatura do ar, Condutividade Elétrica\n\n\n\n\n" +
            "Legenda: LQ = Limite de Quantificação; LD = Limite de Detecção; NPM = Número Mais Provável; N/A = Não Se Aplica; ND = Não Determinado.";

    private String tipoPessoa;

    private PessoaFisica pessoa;

    private PessoaJuridica pessoaJuridica;
	
	@Inject SecurityMB security;

    @Inject
    private PessoaFisicaMB pessoaFisicaMB;

    @Resource(lookup = "java:app/data/relatorio/temp/quali-hidro")
    private String pathTemp = null;

    private String nomeRelatorio;

    /**
	 * Atributo para utilização no detail de parametro da coleta somente são carregados nesse lista parametros do tipo de determinação CAMPO
	 */
	private List<ColetaParametroMonitoramento> listaColetaParametroMonitoramento = new ArrayList<ColetaParametroMonitoramento>();
	
	private HashMap<Integer, ColetaParametroMonitoramento> hashColetaParametroMonitoramento = new HashMap<Integer, ColetaParametroMonitoramento>();
	
	/* Atributos para manipulação do picklist na tela de pesquisa */
	private Map<String, Object> filtersPontoMonitoramento = new HashMap<String, Object>();
	private List<PontoMonitoramento> pontoMonitoramentoSourceList = new ArrayList<PontoMonitoramento>();
	private List<PontoMonitoramento> pontoMonitoramentoTargetList = new ArrayList<PontoMonitoramento>();
	private DualListModel<PontoMonitoramento> pontoMonitoramentosDualList = new DualListModel<PontoMonitoramento>();
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
            boolean realizada = SituacaoColeta.REALIZADA.equals(model.getSituacao());
            boolean justificada = SituacaoColeta.JUSTIFICADA.equals(model.getSituacao());
            if (realizada || justificada) {
                if (!isTecnicoResponsavel()) {
                    facesUtil.addWarningMessage(null, "Retificação permitida somente ao Técnico Responsável.");
                    return null;
                }
				beginConversation();
				if (SituacaoColeta.JUSTIFICADA.equals(model.getSituacao())) {
					return "justificar?faces-redirect=true";
				} else {
					this.setVisibleParametroJutificativa(this.model);
					
					this.setRenderParametroMonitoramentoCampo(this.setVisibleParametroMonitoramentoCampo(this.model));
					
					this.setDataHoraRealizacaoColeta(this.model);
					
					this.model.setAmostras(coletaBO.setDisableAmostra(this.model));
					
					this.orderByColetaParametroMonitoramento(this.model);
					
					return "edit?faces-redirect=true";
				}
			} else {
                boolean validada = SituacaoColeta.VALIDADA.equals(model.getSituacao());
                boolean aprovada = SituacaoColeta.APROVADA.equals(model.getSituacao());
                boolean possuiPermissaoParaEditarColetaValidada = securityMB.hasUserPermissionInModule("MOD_COLETA", false, "UPDATEVALIDADA");
                boolean possuiPermissaoParaEditarColetaAprovada = securityMB.hasUserPermissionInModule("MOD_COLETA", false, "UPDATECOLETAAPROVADA");
                boolean existemContestacoesPendentes = existemContestacoesPendentes();

                if ((validada && (possuiPermissaoParaEditarColetaValidada || existemContestacoesPendentes)) || (aprovada && (possuiPermissaoParaEditarColetaAprovada || existemContestacoesPendentes))) {

                    if (existemContestacoesPendentes) {
                        if (!possuiPermissaoParaEditarColetaValidada && !isTecnicoResponsavel()) {
                            facesUtil.addWarningMessage(null, "Retificação permitida somente ao Técnico Responsável.");
                            return null;
                        }
                    }

					beginConversation();
					this.setVisibleParametroJutificativa(this.model);
					
					this.setRenderParametroMonitoramentoCampo(this.setVisibleParametroMonitoramentoCampo(this.model));
					
					this.setDataHoraRealizacaoColeta(this.model);
					
					this.model.setAmostras(coletaBO.setDisableAmostra(this.model));
					
					this.orderByColetaParametroMonitoramento(this.model);
					
					return "edit?faces-redirect=true";
				} else {
                    if (SituacaoColeta.VALIDADA.equals(model.getSituacao()) || SituacaoColeta.APROVADA.equals(model.getSituacao())) {
						this.facesUtil.addWarningMessage(null, "Usuario não tem permissão para editar uma coleta "+this.model.getSituacao().getValor()+".");
					} else  {
						this.facesUtil.addWarningMessage(null, "Somente é possivel editar coleta com situação realizada ou justificada.");
					}
					
					return null;
				}
			}
		}
	}

    private boolean existeContestacaoPendente(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        return isExisteContestacaoPendente(coletaParametroMonitoramento);
    }

    private boolean existemContestacoesPendentes() {
        return isExisteContestacaoPendente();
    }

    private boolean isTecnicoResponsavel() {
        boolean isResponsavel = false;
        PessoaFisica tecnicoLogado = getSessionTecnico();
        for (ColetaTecnico coletaTecnico : model.getColetaTecnicos()) {
            PessoaFisica tecnico = coletaTecnico.getTecnico();
            if (tecnicoLogado.equals(tecnico)) {
                isResponsavel = true;
            }
        }
        return isResponsavel;
    }

    public PessoaFisica getSessionTecnico() throws SGIException {
        return (PessoaFisica) pessoaFisicaMB.getSessionPessoaFisica();
    }

    @Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			try {
				beginConversation();
				String retorno = "";
                if (SituacaoColeta.JUSTIFICADA.equals(model.getSituacao())) {
					retorno =  "detail_justificada?faces-redirect=true";
				} else {
					this.setListaColetaParametroMonitoramento(coletaBO.getColetaParametroMonitoramentosCampo(this.model));

					retorno = "detail?faces-redirect=true";
				}
				return retorno; 
			} catch (Exception e) {
				this.facesUtil.addWarningMessage(null, "Não foi possível visualizar o detalhes da coleta.");
				return null;
			}
		}
	}
	
	public List<Amostra> getAmostras(){
		try {
			return coletaBO.getAmostras(this.model);
		} catch (Exception e) {
			this.facesUtil.addWarningMessage(null, "Não foi possível recuperar amostras da coleta.");
			return null;
		}
	}

	/**
	 * Método para lista a pagina de detalhes de resultados
	 * @return pagina de detailResultado.xhtml
	 */
	public String viewDetailResultado() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			try {
				beginConversation();
				String retorno = "";
                if (SituacaoColeta.JUSTIFICADA.equals(model.getSituacao())) {
					retorno =  "detail_justificada?faces-redirect=true";
				} else {
					this.setListaColetaParametroMonitoramento(coletaBO.findAllColetaParametroMonitoramentosByColeta(this.model));
					
					retorno = "detailresultado?faces-redirect=true";
				}
				return retorno; 
			} catch (Exception e) {
				this.facesUtil.addWarningMessage(null, "Não foi possível visualizar o detalhes de resultados da coleta.");
				return null;
			}
		}
	}

    public String viewRelatorioEnsaio() {
        String msg = new String();
        if (validarColetaParametroMonitoramentoRelatorioEnsaio()) {
            msg = "Pelo menos uma coleta selecionada não possui nenhum parâmetro Aprovado. Essa(s) coleta(s) será(ão) desconsiderada(s).";
        }
        if (coletasSeletionadasIsNullOrEmpty()) {
            if (!msg.isEmpty()) {
                this.facesUtil.addWarningMessage(null, msg);
            } else {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            }
            return null;
        }
        try {
            beginConversation();
            if (relatoriosWrapper == null) {
                relatoriosWrapper = new ArrayList<>();
            }
            carregaApenasColetaParamentroMonitoramentoComSituacaoIgualAprovado();
            findRelatorioByColetas();
            if (!msg.isEmpty()) {
                return facesUtil.redirectToPageWithMessage("relatorios/ensaio?faces-redirect=true", msg, Level.WARNING);
            } else {
                return "relatorios/ensaio?faces-redirect=true";
            }
        } catch (RelatorioQualiHidroException e) {
            this.facesUtil.addWarningMessage(null, e.getMessage());
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            this.facesUtil.addWarningMessage(null, "Não foi possível direcionar para a tela de emissão do relatório de ensaio.");
            return null;
        }

    }

    public void carregaApenasColetaParamentroMonitoramentoComSituacaoIgualAprovado(){
	    if(coletasSelecionadas == null) return;
	    for(Coleta coleta : coletasSelecionadas) {
           coleta.getColetaParametroMonitoramentos().clear();
           coleta.setColetaParametroMonitoramentos(coletaBO.getColetaParametroMonitoramentosBySituacao(coleta, SituacaoParametroMonitoramento.APROVADO));
        }
    }

    private boolean coletasSeletionadasIsNullOrEmpty() {
        return coletasSelecionadas == null || coletasSelecionadas.size() < 1;
    }

    private Boolean validarColetaParametroMonitoramentoRelatorioEnsaio() {
        Boolean existeColetaComParametroNaoAprovado = false;
        if (coletasSelecionadas != null && !coletasSelecionadas.isEmpty()) {
            for (Iterator coletaIterator = coletasSelecionadas.iterator(); coletaIterator.hasNext(); ) {
                Coleta coleta = (Coleta) coletaIterator.next();
                boolean temParametroAprovado = false;
                for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
                    if (SituacaoParametroMonitoramento.APROVADO.equals(coletaParametroMonitoramento.getSituacao())) {
                        temParametroAprovado = true;
                        break;
                    }
                }
                if (!temParametroAprovado) {
                    coletaIterator.remove();
                    coleta.setSelecionada(false);
                    existeColetaComParametroNaoAprovado = true;
                }
            }
        }
        return existeColetaComParametroNaoAprovado;
    }

    public void addRemoveColeta(Coleta coleta) {
        if (coletasSelecionadas == null) {
            coletasSelecionadas = new ArrayList<>();
        }

        if (!coletasSelecionadas.contains(coleta)) {
            coletasSelecionadas.add(coleta);
            coleta.setSelecionada(true);
        } else {
            coleta.setSelecionada(false);
            coletasSelecionadas.remove(coleta);
        }
    }

    public void addRemoveColetaParamentroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        if (coletaParametrosMonitoramentoSelecionados == null) {
            coletaParametrosMonitoramentoSelecionados = new ArrayList<>();
        }
        if (!coletaParametrosMonitoramentoSelecionados.contains(coletaParametroMonitoramento)) {
            coletaParametrosMonitoramentoSelecionados.add(coletaParametroMonitoramento);
            coletaParametroMonitoramento.setParametroMonitoramentoSelecionado(true);
        } else {
            coletaParametroMonitoramento.setParametroMonitoramentoSelecionado(false);
            coletaParametrosMonitoramentoSelecionados.remove(coletaParametroMonitoramento);
        }
        if (coletaParametroMonitoramento.getColeta().getColetaParametroMonitoramentos().size() == coletaParametrosMonitoramentoSelecionados.size()){
            checkAllParametroRelatorioEnsaio = true;
        } else {
            checkAllParametroRelatorioEnsaio = false;
        }
    }

    public void handleSelectPessoa(SelectEvent event) {
        pessoa = null;
        pessoaJuridica = null;
        if (event.getObject() != null) {
            if (event.getObject() instanceof PessoaFisica) {
                pessoa = (PessoaFisica) event.getObject();

            } else if (event.getObject() instanceof PessoaJuridica) {
                pessoaJuridica = (PessoaJuridica) event.getObject();
            } else {
                this.facesUtil.addInfoMessage(null, "Não foi possivel associar o interessado.");
            }
        } else {
            this.facesUtil.addInfoMessage(null, "Não foi possivel associar o interessado.");
        }
    }

    public void addInteressado() {
        try {
            if (interessados == null) {
                interessados = new ArrayList<>();
            }
            if (getTipoPessoa() == null) {
                facesUtil.addErrorMessage(null, "Favor preencher os dados obrigatórios");
                return;
            }
            if ("CPF".equals(getTipoPessoa())) {
                validacaoUtil.assertRequired(pessoa, "CPF - Preenchimento obrigatório");

                if (!validacaoUtil.isValid()) return;

            } else {
                validacaoUtil.assertRequired(pessoaJuridica, "CNPJ - Preenchimento obrigatório");

                if (!validacaoUtil.isValid()) return;
            }

            if (interessado == null) {
                interessado = new Interessado();
            }

            addPessoaInteressado();

            pessoa = null;
            pessoaJuridica = null;
        } catch (SGIException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }

    }

    private void addPessoaInteressado() {
        if (getInteressado() == null) return;
        boolean interessadoJaAdicionado = false;
        for (Interessado interessado : interessados) {
            if (interessado.getPessoa().equals(pessoa) || interessado.getPessoa().equals(pessoaJuridica)) {
                interessadoJaAdicionado = true;
                break;
            }
        }
        if (!interessadoJaAdicionado) {
            if (pessoa != null) {
                getInteressado().setPessoa(pessoa);
            } else if (pessoaJuridica != null) {
                getInteressado().setPessoa(pessoaJuridica);
            }
            interessados.add(getInteressado());
            setInteressado(new Interessado());
        } else {
            facesUtil.addWarningMessage(null, "Este interessado já foi adicionado");
        }
    }


    public String deleteInteressado(Interessado interesado) {
        interessados.remove(interesado);
        return null;
    }

    public void gerarRelatorioDeEnsaio() {
        RelatorioEnsaio relatorio = null;
        try {
            if (validaGerarRelatorioDeEnsaio()) return;

            Calendar calendar = Calendar.getInstance();

            relatorioQualihidroBO.atualizarSequence();

            for (Coleta coleta : coletasSelecionadas) {

                setModel(coleta);

                List<Integer> coletaParametroMonitoramentoSelecionado = new ArrayList<>();
                preencherColetaParametroMonitoramentoSelecionado(coletaParametroMonitoramentoSelecionado);

                if (coletaParametrosMonitoramentoSelecionadosPorColeta.isEmpty()){
                    facesUtil.addWarningMessage(null, "Não foram selecionados parâmetros na coleta " + coleta.getNumero() + ".");
                    continue;
                }

                for (Interessado interessado : interessados) {

                    Integer anoRelatorio = calendar.get(Calendar.YEAR);

                    relatorio = new RelatorioEnsaio();
                    relatorio.setNumero(relatorioQualihidroBO.getNumeroRelatorio());
                    relatorio.setAno(anoRelatorio);
                    relatorio.setUsuario(security.getLoggedIn().getUser());
                    relatorio.setDataEmissao(calendar.getTime());

                    relatorio = (RelatorioEnsaio) relatorioQualihidroBO.save(relatorio);

                    if (relatorio == null) {
                        facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
                        return;
                    }
                    if (relatorio.getNumero() == null) {
                        facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gerar o número do relatório. Favor contate o suporte técnico.");
                        return;
                    }

                    if (relatoriosWrapper == null) {
                        relatoriosWrapper = new ArrayList<>();
                    }

                    if (!relatorioQualihidroBO.esseRelatorioJaFoiImpresso(coletaParametrosMonitoramentoSelecionadosPorColeta, coleta, interessado)) {

                        String caminhoRelatorio = getCaminhoRelatorio(relatorio.getNumero(), anoRelatorio, coletaParametroMonitoramentoSelecionado, interessado);
                        if (caminhoRelatorio == null) continue;

                        List<Interessado> interessados = new ArrayList<>();
                        interessados.add(interessado);

                        interessado.setRelatorioQualiHidro(relatorio);

                        relatorio.setColetaParametroMonitoramentoRelatorioEnsaio(preencherColetaParametrosMonitoramentoRelatorioEnsaio(relatorio));
                        relatorio.setInteressados(interessados);
                        relatorio.setCaminhoRelatorio(caminhoRelatorio);

                        relatorio = (RelatorioEnsaio) relatorioQualihidroBO.save(relatorio);

                    } else {
                        relatorioQualihidroBO.atualizarSequence(relatorio.getNumero());
                        excluirRelatorioEnsaio(relatorio);
                        facesUtil.addWarningMessage(null, "Os parâmetros selecionados para a coleta " + coleta.getNumero() + " já foram impressos para o interessado " + interessado.getPessoa().getNomePessoa() + ". Favor verificar na aba 'Relatório(s)'.");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            String erro = e.getCause().getMessage().replace("java.lang.RuntimeException: ", "");
            facesUtil.addErrorMessage(null, erro);
            excluirRelatorioEnsaio(relatorio);
        }
        findRelatorioByColetas();
        selecionarAba = 3;
    }

    private void excluirRelatorioEnsaio(RelatorioEnsaio relatorio) {
        relatorioQualihidroBO.delete(relatorio);
        relatoriosWrapper = new ArrayList<>();
        findRelatorioByColetas();
    }

    private void findRelatorioByColetas() {
        relatoriosWrapper = relatorioQualihidroBO.findRelatorioByColetas(coletasSelecionadas);
    }

    private boolean validaGerarRelatorioDeEnsaio() {
        if (coletaParametrosMonitoramentoSelecionados == null || coletaParametrosMonitoramentoSelecionados.size() < 1) {
            facesUtil.addErrorMessage(null, "Favor selecionar ao menos um parâmetro na aba 'Parâmetros'");
            selecionarAba = 0;
            return true;
        }

        if (observacaoRelatorioEnsaio == null || observacaoRelatorioEnsaio.trim().isEmpty()) {
            facesUtil.addErrorMessage(null, "Favor preencher a observação na aba 'Observação'");
            selecionarAba = 1;
            return true;
        }

        if (interessados == null || interessados.size() < 1) {
            facesUtil.addErrorMessage(null, "Favor adicionar ao menos um interessado na aba 'Interessado(s)'");
            selecionarAba = 2;
            return true;
        }
        return false;
    }

    public String getColetaByRelatorio(RelatorioEnsaio relatorioEnsaio) {
        for (ColetaParametroMonitoramentoRelatorioEnsaio comr : relatorioEnsaio.getColetaParametroMonitoramentoRelatorioEnsaio()) {
            return comr.getColetaParametroMonitoramento().getColeta().getNumero();
        }
        return "";
    }

    private List<ColetaParametroMonitoramentoRelatorioEnsaio> preencherColetaParametrosMonitoramentoRelatorioEnsaio(RelatorioEnsaio relatorio) {
        List<ColetaParametroMonitoramentoRelatorioEnsaio> coletaParametroMonitoramentoRelatorioEnsaios = new ArrayList<>();
        for (ColetaParametroMonitoramento coletaParametroMonitoramento : coletaParametrosMonitoramentoSelecionadosPorColeta) {
            ColetaParametroMonitoramentoRelatorioEnsaio coletaParametroMonitoramentoRelatorioEnsaio = new ColetaParametroMonitoramentoRelatorioEnsaio();
            coletaParametroMonitoramentoRelatorioEnsaio.setRelatorioEnsaio(relatorio);
            coletaParametroMonitoramentoRelatorioEnsaio.setColetaParametroMonitoramento(coletaParametroMonitoramento);
            coletaParametroMonitoramentoRelatorioEnsaios.add(coletaParametroMonitoramentoRelatorioEnsaio);
        }
        return coletaParametroMonitoramentoRelatorioEnsaios;
    }

    public byte[] buildRelatorio(Integer numeroRelatorio, Integer anoRelatorio, List<Integer> coletaParametroMonitoramentoSelecionado, Interessado interessado) {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            List<Matriz> matrizes = new ArrayList<>();

            preencherMatrizesNaColeta(matrizes);

            String matrizesENumeroRelatorio = getMatrizesENumeroRelatorio(numeroRelatorio, anoRelatorio, matrizes);

            if (coletaParametroMonitoramentoSelecionado.size() == 0) {
                facesUtil.addWarningMessage(null, "Não foram selecionado parâmetros para a coleta " + getModel().getNumero());
                return new byte[0];
            }

            Map<String, Object> params = new HashMap<String, Object>();

            params.put("MATRIZES_E_NUMERO_RELATORIO", matrizesENumeroRelatorio);
            params.put("COLETA_ID", getModel().getId());
            params.put("PARAMETROS_MONITORAMENTO_ID", coletaParametroMonitoramentoSelecionado);
            params.put("INTERESSADO_ID", interessado.getPessoa().getId());
            params.put("OBSERVACOES", observacaoRelatorioEnsaio);

            String report = reportUtil.getCaminhoArquivo() + "/" + "ensaio.jasper";

            JasperPrint print = JasperFillManager.fillReport(report, params, conn);

            conn.close();

            byte[] relatorio = JasperUtil.export(print);
            if (relatorio.length < 1000) {
                return null;
            }
            return relatorio;
        } catch (SGIException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        } catch (JRException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, e.getMessage());

        }
        return null;
    }

    private void preencherColetaParametroMonitoramentoSelecionado(List<Integer> coletaParametroMonitoramentoSelecionado) {
        coletaParametrosMonitoramentoSelecionadosPorColeta = new ArrayList<>();
        for (ColetaParametroMonitoramento coletaParametroMonitoramento : coletaParametrosMonitoramentoSelecionados) {
            if (coletaParametroMonitoramento.getColeta().equals(model)) {
                coletaParametroMonitoramentoSelecionado.add(coletaParametroMonitoramento.getParametroMonitoramento().getId());
                coletaParametrosMonitoramentoSelecionadosPorColeta.add(coletaParametroMonitoramento);
            }
        }
    }

    private void preencherMatrizesNaColeta(List<Matriz> matrizes) {
        for (ColetaParametroMonitoramento coletaParametroMonitoramento : coletaParametrosMonitoramentoSelecionados) {
            if (coletaParametroMonitoramento.getColeta().equals(model)) {
                if (!matrizes.contains(coletaParametroMonitoramento.getMatriz())) {
                    matrizes.add(coletaParametroMonitoramento.getMatriz());
                }
            }
        }
    }

    private String getMatrizesENumeroRelatorio(Integer numeroRelatorio, Integer anoRelatorio, List<Matriz> matrizes) {
        String matriz = "";
        for (Matriz m : matrizes) {
            if (m.getNome().equals("ÁGUA SUPERFICIAL")) {
                matriz += "ÁGUAS BRUTAS SUPERFICIAIS/";
            } else {
                matriz += m.getNome() + "/";
            }
        }
        matriz = matriz.substring(0, matriz.length() - 1);

        return matriz + " - RE Nº " + numeroRelatorio + "/" + anoRelatorio;
    }

    public String getCaminhoRelatorio(Integer numeroRelatorio, Integer anoRelatorio, List<Integer> coletaParametroMonitoramentoSelecionado, Interessado interessado) {
        byte[] relatorio = buildRelatorio(numeroRelatorio, anoRelatorio, coletaParametroMonitoramentoSelecionado, interessado);
        if (relatorio != null) {
            try {

                if (model != null && model.getNumero() != null && interessado != null) {
                    String nome = interessado.getPessoa().getNomePessoa();
                    nomeRelatorio = "ensaio_" + numeroRelatorio + "/" + anoRelatorio + "_" + model.getNumero().concat("_").concat(nome).concat(".pdf");
                    nomeRelatorio = nomeRelatorio.replace(" ", "_");
                } else {
                    return null;
                }

                File caminho = new File(pathTemp, nomeRelatorio);
                if (!caminho.exists()) {
                    caminho.getParentFile().mkdirs();
                    caminho.createNewFile();
                } else {
                    caminho.delete();
                }
                FileOutputStream fos = new FileOutputStream(caminho);
                OutputStream stream = new BufferedOutputStream(fos);
                stream.write(relatorio);
                stream.close();

                return "/" + nomeRelatorio;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                facesUtil.addErrorMessage(null, "Não foi possível gravar o relatório de ensaio.");
            } catch (IOException e) {
                e.printStackTrace();
                facesUtil.addErrorMessage(null, "Ocorreu um erro ao gravar o relatório.");
            } catch (Exception e) {
                e.printStackTrace();
                facesUtil.addErrorMessage(null, "Ocorreu um erro ao recuperar o relatório.");
            }
        } else {
            relatorioQualihidroBO.atualizarSequence(numeroRelatorio);
            facesUtil.addErrorMessage(null, "O relatório gerou apenas páginas em branco para a coleta: " + getModel().getNumero() + " e o interessado: " + interessado.getPessoa().getNomePessoa() + " .");
        }

        return null;
    }

    public DefaultStreamedContent downloadRelatorioEnsaio(RelatorioEnsaioWrapper relatorio) {
        try {
            File file = new File(pathTemp + relatorio.getInteressado().getRelatorioQualiHidro().getCaminhoRelatorio());
            String nomeInteressado = relatorio.getInteressado().getPessoa().getNomePessoa() == null ? relatorio.getInteressado().getPessoa().getNomeRazao() : relatorio.getInteressado().getPessoa().getNomePessoa();
            return new DefaultStreamedContent(new FileInputStream(
                    file), "application/pdf",
                    relatorio.getInteressado().getRelatorioQualiHidro().getNumero() + "/" + relatorio.getInteressado().getRelatorioQualiHidro().getAno() + "_" + nomeInteressado + ".pdf");
        } catch (SGIException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "O relatório solicitado não foi localizado. Favor contatar o suporte técnico.");
            return null;
        }
    }

	@Override
	public String delete() {
		List<ColetaImagem> arquivos = model.getColetaImagems();
		String retorno = super.delete();
		//Caso tenha deletado com sucesso, remove os arquivos em anexo
		if(model == null){
			for (ColetaImagem item : arquivos) {
				uploadMB.removeFile(item.getArquivo());
			}
		}
		return retorno;
	}

	@Override
	public String save() {
		try {
			handleUpload();

			this.model.setDataHoraRealizacao(
					this.validateDataHoraRealizacao(this.getDataRealizacaoColeta(), this.getHoraRealizacaoColeta()));
			
			this.model.setColetaParametroMonitoramentos(coletaBO.atualizarValoresParametroColeta(this.model));
			
			PessoaFisica pessoaLogada = security.getLoggedIn().<PessoaFisica>self();
			
			coletaBO.save(model,pessoaLogada);
		} catch (SGIException e) {
            this.facesUtil.addErrorMessage(null,e.getMessage());
			return null;
		}
		return viewDefaultRedirect();
	}
	
	
	/**
	 * Método para salvar a edição da coleta mas validando se a coleta continua realizada ou valida
	 * @return viewDefaultRedirect();
	 */
	public String saveEdit() {
		try {
			this.model.setDataHoraRealizacao(
					this.validateDataHoraRealizacao(this.getDataRealizacaoColeta(), this.getHoraRealizacaoColeta()));

			handleUpload();
			
			PessoaFisica pessoaLogada = security.getLoggedIn().<PessoaFisica>self();
			this.model = coletaBO.validarRealizacaoColeta(this.model, pessoaLogada);
            if (SituacaoColeta.PENDENTE.equals(model.getSituacao())) {
				this.facesUtil.addErrorMessage(null, "Esta Coleta já foi realizada, portanto somente pode ser editada se todas as condições para torná-la realizada continuem sendo atendidas.");
				return null;
			} else {
				coletaBO.save(model);
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	@Override
	public void loadList() {
		list = coletaBO.findAllByPlanoAutorizado();
	}
	
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<Coleta>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<Coleta> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
				datasource = coletaBO.findAllBySituacao(SituacaoPlanoMonitoramento.AUTORIZADO, startingAt, maxPerPage, sortOrder.toString(), sortField);
				
				if (getRowCount() == 0) {
					setRowCount(coletaBO.getRowCountFindAllBySituacao(SituacaoPlanoMonitoramento.AUTORIZADO).intValue());
				}
				
				setPageSize(maxPerPage);
				
				return datasource;
			}
		};
	}

	/**
	 * Método para receber coleta
	 * @return String
	 */
	public String viewReceber() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
            if (SituacaoColeta.PENDENTE.equals(model.getSituacao())) {
				try {
					beginConversation();
					
					this.setVisibleParametroJutificativa(this.model);
					
					this.setRenderParametroMonitoramentoCampo(this.setVisibleParametroMonitoramentoCampo(this.model));
					
					this.setDataHoraRealizacaoColeta(this.model);
					
					this.model.setAmostras(coletaBO.getAmostras(model));
					
					this.model.setAmostras(coletaBO.setDisableAmostra(this.model));
					
					this.setHashColetaParametroMonitoramento(this.setHashMapColetaParametroMonitoramento(this.model));
					
					this.orderByColetaParametroMonitoramento(this.model);
					
					return "receber?faces-redirect=true";
				} catch (Exception e) {
					this.facesUtil.addErrorMessage(null, e.getMessage());
					return null;
				}
			} else {
				this.facesUtil.addWarningMessage(null, "Somente é possivel receber coleta com situação pendente.");
				return null;
			}
		}
	}
	
	/**
	 * Método para carregar o atributi visibleJustificativa de coletaParametroMonitoramento
	 * @param coleta
	 */
	public void setVisibleParametroJutificativa(Coleta coleta) {
		if (!coleta.getColetaParametroMonitoramentos().isEmpty() && coleta.getColetaParametroMonitoramentos().size() > 0) {
			for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
				if (coletaParametroMonitoramento.getJustificativa() != null && !coletaParametroMonitoramento.getJustificativa().equals("")) {
					coletaParametroMonitoramento.setVisibleJustificativa(true);
				}
			}
		}
	}
	
	/**
	 * Método para controle da visualização dos parametro de monitoramento na aba de parâmetro de monitoramento
	 * @param coleta
	 * @return true se existir parametro de monitoramento do tipo campo e false se nao existir nenhum paramtro do tipo campo
	 */
	public Boolean setVisibleParametroMonitoramentoCampo(Coleta coleta) {
		try {
			if (coleta != null && coleta.getColetaParametroMonitoramentos() != null 
					&& !coleta.getColetaParametroMonitoramentos().isEmpty() ) {
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
					if (coletaParametroMonitoramento.getParametroMonitoramento().getDeterminacaoValor().equals(DeterminacaoParametroMonitoramento.CAMPO)) {
						return true;
					}
				}
				return false;
			} else {
				return false;
			} 
		} catch (Exception e) {
			throw new SGIException("Não foi possível verificar se existe parametro de monitoramento de campo.", Level.ERROR);
		}
	}

	/**
	 * Método para carregar HashMap de utilização em parametros da coleta. 
	 * @param coleta
	 * @return HashMap<Integer, ColetaParametroMonitoramento>
	 */
	public HashMap<Integer, ColetaParametroMonitoramento> setHashMapColetaParametroMonitoramento(Coleta coleta) {
		HashMap<Integer, ColetaParametroMonitoramento> hashMap = new HashMap<Integer, ColetaParametroMonitoramento>();
		for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
			hashMap.put(coletaParametroMonitoramento.getId(), coletaParametroMonitoramento);
		} 
		return hashMap;
	}
	
	public String viewJustificar() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
        } else if (model.getSituacao() == null || !SituacaoColeta.PENDENTE.equals(model.getSituacao())) {
			this.facesUtil.addWarningMessage(null, "Só é permitido justificar coletas com situação Pendente.");
			return null;
		} else {
			beginConversation();
			return "justificar?faces-redirect=true";
		}
	}

	public String justificar() {
		try {
			PessoaFisica pessoaLogada = security.getLoggedIn().<PessoaFisica>self();
			model = coletaBO.justificar(model, pessoaLogada);
			super.save();
			return viewDefaultRedirect();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public void uploadImagens(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
	        event.setPhaseId(PhaseId.INVOKE_APPLICATION);
	        event.queue();
	    } else {
	    	ColetaImagem coletaImagem = new ColetaImagem();
	    	if(model.getDataHoraRealizacao() != null){
	    		coletaImagem.setDataImagem(model.getDataHoraRealizacao());
	    	}else{
	    		coletaImagem.setDataImagem(new Date());
	    	}
	    	coletaImagem.setArquivo(uploadMB.doUpload(event));
	    	coletaImagem.setColeta(model);
	    	model.getColetaImagems().add(coletaImagem);
	    }
    }
	
	public void removeUploadedImage() throws SGIException {
		if (imagemSelecionada != null && model.getColetaImagems().contains(imagemSelecionada)) {
			coletaBO.deleteColetaImagem(getModel(), imagemSelecionada);
			model.getColetaImagems().remove(imagemSelecionada);
			uploadMB.removeFile(imagemSelecionada.getArquivo());
		}
	}
	
	/**
	 * Método pra retornar a unidade coletora
	 * @return Retorna uma String com a Unidade Coletora
	 */
	public String getUnidadeColetora(){
		String unidadeColetora = null;
		if(model.getUnidadeColetora() != null){
			unidadeColetora = model.getUnidadeColetora().getNomeCompleto();
		} else {
			unidadeColetora = null;
		}
		return unidadeColetora;
	}
	
	public String viewResultado() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
            if (SituacaoColeta.REALIZADA.equals(model.getSituacao())) {
				beginConversation();
				
				this.model = coletaBO.calcularResultadoColetaParametroMonitoramento(this.model);
				
				this.orderByColetaParametroMonitoramento(this.model);
				
				return "resultado?faces-redirect=true";
			} else { 
				this.facesUtil.addWarningMessage(null, "Somente é possivel validar resultado de coletas realizadas.");
				return null;
			}
		}
	}
	
	public String viewAprovarResultados() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
				beginConversation();
				
				this.model = coletaBO.calcularResultadoColetaParametroMonitoramento(this.model);
				
				this.setCheckAll(true);
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : model.getColetaParametroMonitoramentos()) {
                    if (getContestacaoPendente(coletaParametroMonitoramento) == null) {
                        coletaParametroMonitoramento.setValidarResultado(true);
                    } else {
                        coletaParametroMonitoramento.setValidarResultado(false);
                    }
				}
				this.orderByColetaParametroMonitoramento(this.model);
				return "aprovacao?faces-redirect=true";
		}
	}
	
	/**
	 * Método para set o atributo transient validarResultado utilizado para validar ou aprova um parametro
	 * de coletaParametroMonitoramento
	 * @param coletaParametroMonitoramento
	 */
	public void setPropertyColetaParametro(ColetaParametroMonitoramento coletaParametroMonitoramento) {
		this.setColetaParametroMonitoramento(coletaParametroMonitoramento);
		
		if (!coletaParametroMonitoramento.getValidarResultado()) {
			this.setCheckAll(coletaParametroMonitoramento.getValidarResultado());
		}
	}
	
	/**
	 * Método para set todos os atributo transient validarResultado da coleção coletaParametroMonitoramento 
	 * utilizado para validar ou aprova um parametro
	 */
    public void checkAllSituacaoColetaParametro(Coleta coleta) {
        try {
            if (coleta != null && !coleta.getColetaParametroMonitoramentos().isEmpty()) {
                for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
                    coletaParametroMonitoramento.setValidarResultado(checkAll);
                }
            }
        } catch (Exception e) {
            log.error(e);
        }
    }
	
	public String refresh() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} 
		beginConversation();
		coletaBO.refreshModel(this.model);
		endConversation();
		return "default?faces-redirect=true";
	}
	
	/**
	 * Método para validar dos resultados do parametro de monitoramento da coleta
	 * @return viewDefault
	 */
	public String validarColetaParametroMonitoramento() {
		try {
			if (checkValidarResultado()) {
				this.model = coletaBO.validarColetaParametroMonitoramento(this.model);
				return super.save();
            } else {
                this.facesUtil.addWarningMessage(null, "Favor selecionar pelo menos um item para essa operação.");
                return null;
            }
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}
	
	/**
	 * Método para aprovar os resultados do parametro de monitoramento da coleta
	 * @return viewDefault
	 */
	public String aprovarColetaParametroMonitoramento() {
		try {
			if (checkValidarResultado()) {
				this.model = coletaBO.aprovarColetaParametroMonitoramento(this.model);
                return salvarERetornarValidarAprovar();
			} else{
				this.facesUtil.addWarningMessage(null, "Favor selecionar pelo menos um item para essa operação.");
				return null;
			}
			
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}

    private String salvarERetornarValidarAprovar() {
        if (isExisteContestacaoPendente()) {
            super.save();
            return facesUtil.redirectToPageWithMessage("default?faces-redirect=true", "Ainda existem Parâmetros com Solicitação de Correção Pendente nesta Coleta", Level.WARNING);
        } else {
            return super.save();
        }
    }

    /**
	 * Método para validação de Data e Hora da Realização 
	 * @param dataRealizacao
	 * @param horaRealizacao
	 * @return Data e hora da realização da coleta
	 */
	public Date validateDataHoraRealizacao(Date dataRealizacao, String horaRealizacao) throws SGIException {
		String[] timeRealizacao = horaRealizacao.split(":");

		if (Integer.parseInt(timeRealizacao[0]) > 23 || Integer.parseInt(timeRealizacao[1]) > 59 ) {
			throw new SGIErrorException("Hora da coleta inválida.");
		}
		
		if (dataRealizacao != null) {
			
			if(dataRealizacao.after(new Date())){
				throw new SGIErrorException("A data da coleta não pode ser maior que a data atual.");
			}
			
			Calendar calDataRealizacao = Calendar.getInstance();  
			calDataRealizacao.setTime(dataRealizacao) ;  				  
			calDataRealizacao.set(Calendar.HOUR_OF_DAY, Integer.parseInt(timeRealizacao[0]));  
			calDataRealizacao.set(Calendar.MINUTE, Integer.parseInt(timeRealizacao[1]));  
			calDataRealizacao.set(Calendar.SECOND, 0);  
			calDataRealizacao.set(Calendar.MILLISECOND, 0);
			
			return calDataRealizacao.getTime();
		} else {
			throw new SGIErrorException("Data da coleta inválida.");
		}
	}
	
	/**
	 * Método para carregar os valores de data e hora separadamente ao realizar ou editar um coleta
	 * @param coleta
	 */
	public void setDataHoraRealizacaoColeta(Coleta coleta) {
		if (coleta != null && coleta.getDataHoraRealizacao() != null) {
			SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");		
			this.setDataRealizacaoColeta(coleta.getDataHoraRealizacao());
			this.setHoraRealizacaoColeta(formatoHora.format(coleta.getDataHoraRealizacao()));
		}
	}
	

	/**
	 * Método para ordenar as lista de parametro de monitoramento e variaveis da coleta na lista de coleta parametro de monitoramento
	 * @param coleta
	 */
	public void orderByColetaParametroMonitoramento(Coleta coleta) {
		Collections.sort(coleta.getColetaParametroMonitoramentos(), new ComparableColetaParametroMonitoramento());
	}
	
	/**
	 * Método save para a retificação de amostra atualização do atributo data/hora
	 */
	public void saveEditAmostra() {
		try {
			if (this.amostra != null) {
                if (SituacaoAmostra.RECEBIDA.equals(amostra.getSituacao())) {
					this.amostra.setJustificativa(null);
					
				} else {
                    if (SituacaoAmostra.JUSTIFICADA.equals(amostra.getSituacao())) {
						this.amostra.setQuantidadeReplicasRecebidas(null);
					}
				}
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Não foi possível salvar a edição desta amostra. "+e.getMessage());
		}
	}

	
	/**
	 * Método para seta a data e hora da amostra ao solicitar a retificação.
	 */
	public void viewEditAmostra() {
		try {
			
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Não foi possível salvar a edição desta amostra. "+e.getMessage());
		}
	}

	/**
	 * Método para efetuar a validação de permissão quanto a alteração de parâmetro de monitoramento
	 * @param coletaParametroMonitoramento
	 */
	public void validarPermissaoParametro(ColetaParametroMonitoramento coletaParametroMonitoramento) {
		if (coletaParametroMonitoramento.getSituacao() != null) {

           if (existeContestacaoPendente(coletaParametroMonitoramento) && isTecnicoResponsavel()) {
                return;
            }
            switch (coletaParametroMonitoramento.getSituacao()){
                case APROVADO:
                case VALIDADO:
                    if(!securityMB.hasUserPermissionInModule("MOD_COLETA",false,"UPDATEPARAMETROMONITORAMENTOVALIDADO")) {
                        this.facesUtil.addWarningMessage(null, "Seu usuário não possui permissão para retificação de Coletas já "+coletaParametroMonitoramento.getSituacao().getValor()+".");
                        return;
                    }
            }

		} else {
			this.setColetaParametroMonitoramento(coletaParametroMonitoramento);
			this.coletaParametroMonitoramento.setVisibleJustificativa((this.coletaParametroMonitoramento.getJustificativa() != null));
		}
	}
	
	/**
	 * 
	 * @param coletaParametroMonitoramento
	 */
	public void saveEditParametro(ColetaParametroMonitoramento coletaParametroMonitoramento) {
		if (coletaParametroMonitoramento.getVisibleJustificativa()) {
			if (coletaParametroMonitoramento.getJustificativa() != null && !coletaParametroMonitoramento.getJustificativa().trim().isEmpty()) {
//				setar valores nulos quando ao parametro de monitoramento for justificado
				if (!coletaParametroMonitoramento.getVariavelColetaParametros().isEmpty()) {
					coletaParametroMonitoramento.setValor(null);
					for (VariavelColetaParametro variavelColetaParametro : coletaParametroMonitoramento.getVariavelColetaParametros()) {
						variavelColetaParametro.setValorVariavel(null);
					}
				}
                ColetaParametroMonitoramentoContestacao coletaParametroMonitoramentoContestacao = getContestacaoPendente(coletaParametroMonitoramento);
                if(coletaParametroMonitoramentoContestacao != null) {
                    coletaParametroMonitoramentoContestacao.setSituacaoContestacaoColeta(SituacaoContestacaoColeta.CORRIGIDA);
                }
            } else {
				this.facesUtil.addErrorMessage("modalDialogParametro", "Justificativa - Preenchimento obrigatório.");
			}
		} else {
			if (coletaParametroMonitoramento.getValor() == null || coletaParametroMonitoramento.getValor().trim().isEmpty()) {
				this.facesUtil.addErrorMessage("modalDialogParametro", "Valor do parâmetro - Preenchimento obrigatório.");
			} else {
                ColetaParametroMonitoramentoContestacao coletaParametroMonitoramentoContestacao = getContestacaoPendente(coletaParametroMonitoramento);
                if(coletaParametroMonitoramentoContestacao != null) {
                    coletaParametroMonitoramentoContestacao.setSituacaoContestacaoColeta(SituacaoContestacaoColeta.CORRIGIDA);
                }
				coletaParametroMonitoramento = coletaBO.atualizarColetaParametroMonitoramento(coletaParametroMonitoramento);
				coletaParametroMonitoramento.setJustificativa(null);
			}
		}
	}
	
	
	public List<VariavelAnalise> getVariaveisAnalise(ColetaParametroMonitoramento coletaParametroMonitoramento) {
		try {
			return coletaBO.getVariaveisAnalise(coletaParametroMonitoramento);
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		}
		
	}
	
	/**
	 * @return the fichaDigitalizada
	 */
	public UploadedFile getFichaDigitalizada() {
		return fichaDigitalizada;
	}

	/**
	 * @param fichaDigitalizada the fichaDigitalizada to set
	 */
	public void setFichaDigitalizada(UploadedFile fichaDigitalizada) {
		this.fichaDigitalizada = fichaDigitalizada;
	}

	/**
	 * @return the imagemSelecionada
	 */
	public ColetaImagem getImagemSelecionada() {
		return imagemSelecionada;
	}

	/**
	 * @param imagemSelecionada the imagemSelecionada to set
	 */
	public void setImagemSelecionada(ColetaImagem imagemSelecionada) {
		this.imagemSelecionada = imagemSelecionada;
	}

	/**
	 * @return the renderParametroMonitoramentoCampo
	 */
	public Boolean getRenderParametroMonitoramentoCampo() {
		return renderParametroMonitoramentoCampo;
	}

	/**
	 * @param renderParametroMonitoramentoCampo the renderParametroMonitoramentoCampo to set
	 */
	public void setRenderParametroMonitoramentoCampo(
			Boolean renderParametroMonitoramentoCampo) {
		this.renderParametroMonitoramentoCampo = renderParametroMonitoramentoCampo;
	}

	/**
	 * @return the dataRealizacaoColeta
	 */
	public Date getDataRealizacaoColeta() {
		return dataRealizacaoColeta;
	}

	/**
	 * @param dataRealizacaoColeta the dataRealizacaoColeta to set
	 */
	public void setDataRealizacaoColeta(Date dataRealizacaoColeta) {
		this.dataRealizacaoColeta = dataRealizacaoColeta;
	}

	/**
	 * @return the horaRealizacaoColeta
	 */
	public String getHoraRealizacaoColeta() {
		return horaRealizacaoColeta;
	}

	/**
	 * @param horaRealizacaoColeta the horaRealizacaoColeta to set
	 */
	public void setHoraRealizacaoColeta(String horaRealizacaoColeta) {
		this.horaRealizacaoColeta = horaRealizacaoColeta;
	}

	/**
	 * @return the hashColetaParametroMonitoramento
	 */
	public HashMap<Integer, ColetaParametroMonitoramento> getHashColetaParametroMonitoramento() {
		return hashColetaParametroMonitoramento;
	}

	/**
	 * @param hashColetaParametroMonitoramento the hashColetaParametroMonitoramento to set
	 */
	public void setHashColetaParametroMonitoramento(
			HashMap<Integer, ColetaParametroMonitoramento> hashColetaParametroMonitoramento) {
		this.hashColetaParametroMonitoramento = hashColetaParametroMonitoramento;
	}

	/**
	 * @return the listaColetaParametroMonitoramento
	 */
	public List<ColetaParametroMonitoramento> getListaColetaParametroMonitoramento() {
		return listaColetaParametroMonitoramento;
	}

	/**
	 * @param listaColetaParametroMonitoramento the listaColetaParametroMonitoramento to set
	 */
	public void setListaColetaParametroMonitoramento(
			List<ColetaParametroMonitoramento> listaColetaParametroMonitoramento) {
		this.listaColetaParametroMonitoramento = listaColetaParametroMonitoramento;
	}

	/**
	 * @return the coletaParametroMonitoramento
	 */
	public ColetaParametroMonitoramento getColetaParametroMonitoramento() {
		return coletaParametroMonitoramento;
	}

	/**
	 * @param coletaParametroMonitoramento the coletaParametroMonitoramento to set
	 */
	public void setColetaParametroMonitoramento(
			ColetaParametroMonitoramento coletaParametroMonitoramento) {
		this.coletaParametroMonitoramento = coletaParametroMonitoramento;
	}

	/**
	 * @return the amostra
	 */
	public Amostra getAmostra() {
		return amostra;
	}

	/**
	 * @param amostra the amostra to set
	 */
	public void setAmostra(Amostra amostra) {
		this.amostra = amostra;
	}

	/**
	 * @return the checkAll
	 */
	public boolean isCheckAll() {
		return checkAll;
	}

	/**
	 * @param checkAll the checkAll to set
	 */
	public void setCheckAll(boolean checkAll) {
		this.checkAll = checkAll;
	}

    public boolean isCheckAllParametroRelatorioEnsaio() {
        return checkAllParametroRelatorioEnsaio;
    }

    public void setCheckAllParametroRelatorioEnsaio(boolean checkAllParametroRelatorioEnsaio) {
        this.checkAllParametroRelatorioEnsaio = checkAllParametroRelatorioEnsaio;
    }

    private boolean checkValidarResultado(){
		for (ColetaParametroMonitoramento coletaParametroMonitoramento : model.getColetaParametroMonitoramentos()) {
			if(coletaParametroMonitoramento.getValidarResultado()){
				return true;
			}
		}
		return false;
		
	}

	@Override
	public String lazySearch() {
		if(pontoMonitoramentosDualList != null && pontoMonitoramentosDualList.getTarget().size() > 0){
			filters.put("pontoMonitoramento", pontoMonitoramentosDualList.getTarget());
		}
		return super.lazySearch();
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(Coleta.class, coletaBO, filters);
		}
	}

	@Override
	public void clearFilters() {
		if(filtersPontoMonitoramento != null){
			filtersPontoMonitoramento.clear();
		}
		if(pontoMonitoramentosDualList != null){
			pontoMonitoramentoTargetList = new ArrayList<PontoMonitoramento>();
			pontoMonitoramentosDualList.setTarget(pontoMonitoramentoTargetList);
		}
		super.clearFilters();
	}

	/**
	 * @return the pontoMonitoramentos
	 */
	public DualListModel<PontoMonitoramento> getPontoMonitoramentosDualList() {
		try {

			if (!FiltersUtil.isValid(filtersPontoMonitoramento)) {
				pontoMonitoramentoSourceList = pontoMonitoramentoBO.findAll(PontoMonitoramento.class);
			} else {
				pontoMonitoramentoSourceList = pontoMonitoramentoBO.findAllFilter(PontoMonitoramento.class, filtersPontoMonitoramento);
			}

			pontoMonitoramentoSourceList.removeAll(pontoMonitoramentoTargetList);

			pontoMonitoramentosDualList.setSource(pontoMonitoramentoSourceList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return pontoMonitoramentosDualList;
	}
	
	public void clearPontoMonitoramentos() {
		filtersPontoMonitoramento.clear();
		getPontoMonitoramentosDualList();
	}
	
	public void onTransferPontoMonitoramento(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!pontoMonitoramentoTargetList.contains(item)) {
				pontoMonitoramentoTargetList.add((PontoMonitoramento) item);
			} else {
				pontoMonitoramentoTargetList.remove((PontoMonitoramento) item);
			}
        }

		pontoMonitoramentosDualList.setTarget(pontoMonitoramentoTargetList);
    }
	
	public void handleSelectUnidadeColetadora(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			filters.put("unidadeColetora", (Pessoa) event.getObject());
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar responsavel técnico.");
		}
	}
	
	public void handleSelectResponsavelColeta(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			filters.put("responsavelColeta", (PessoaFisica) event.getObject());
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar responsavel técnico.");
		}
	}
	
	public void setPontoMonitoramentosDualList(DualListModel<PontoMonitoramento> pontoMonitoramentosDualList) {
		this.pontoMonitoramentosDualList = pontoMonitoramentosDualList;
	}
	
	public Map<String, Object> getFiltersPontoMonitoramento() {
		return filtersPontoMonitoramento;
	}

	public void setFiltersPontoMonitoramento(Map<String, Object> filtersPontoMonitoramento) {
		this.filtersPontoMonitoramento = filtersPontoMonitoramento;
	}
	
	/**
	 * @return the responsavelColetas
	 */
	public String getResponsavelColetas() {
		return responsavelColetas;
	}

	/**
	 * @param responsavelColetas the responsavelColetas to set
	 */
	public void setResponsavelColetas(String responsavelColetas) {
		this.responsavelColetas = responsavelColetas;
		if(responsavelColetas.equals("TERCEIROS")){
			filters.remove("tecnicoResponsavel");
		}else{
			filters.remove("unidadeColetora");
			filters.remove("responsavelColeta");
		}
	}

	/**
	 * @return the tipoUnidadeColedora
	 */
	public String getTipoUnidadeColedora() {
		return tipoUnidadeColedora;
	}

	/**
	 * @param tipoUnidadeColedora the tipoUnidadeColedora to set
	 */
	public void setTipoUnidadeColedora(String tipoUnidadeColedora) {
		this.tipoUnidadeColedora = tipoUnidadeColedora;
	}

    public ColetaParametroMonitoramentoContestacao getColetaParametroMonitoramentoContestacao() {
        return coletaParametroMonitoramentoContestacao;
    }

    public void setColetaParametroMonitoramentoContestacao(ColetaParametroMonitoramentoContestacao coletaParametroMonitoramentoContestacao) {
        this.coletaParametroMonitoramentoContestacao = coletaParametroMonitoramentoContestacao;
    }

    private boolean opcaoResultadoIsValidar(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        return SituacaoColeta.REALIZADA.equals(coletaParametroMonitoramento.getColeta().getSituacao());
    }

    private boolean opcaoResultadoIsAprovar(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        return SituacaoColeta.VALIDADA.equals(coletaParametroMonitoramento.getColeta().getSituacao());
    }

    public boolean isPodeInserirContestacaoValidar(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        return //!isExisteContestacaoPendente(coletaParametroMonitoramento);
                (coletaParametroMonitoramento != null
                        && ((opcaoResultadoIsValidar(coletaParametroMonitoramento) && !SituacaoParametroMonitoramento.VALIDADO.equals(coletaParametroMonitoramento.getSituacao()))
                        || opcaoResultadoIsAprovar(coletaParametroMonitoramento) && !SituacaoParametroMonitoramento.APROVADO.equals(coletaParametroMonitoramento.getSituacao()))
                        && !isExisteContestacaoPendente(coletaParametroMonitoramento)
                        && ((coletaParametroMonitoramento.getValor() != null && !coletaParametroMonitoramento.getValor().isEmpty()) || validaValorNulo(coletaParametroMonitoramento)));
    }

    public boolean isPodeInserirContestacaoAprovar(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        return //!isExisteContestacaoPendente(coletaParametroMonitoramento);
                (coletaParametroMonitoramento != null
                        && ((opcaoResultadoIsValidar(coletaParametroMonitoramento) && SituacaoParametroMonitoramento.VALIDADO.equals(coletaParametroMonitoramento.getSituacao()))
                        || opcaoResultadoIsAprovar(coletaParametroMonitoramento) && !SituacaoParametroMonitoramento.APROVADO.equals(coletaParametroMonitoramento.getSituacao()))
                        && !isExisteContestacaoPendente(coletaParametroMonitoramento)
                        && ((coletaParametroMonitoramento.getValor() != null && !coletaParametroMonitoramento.getValor().isEmpty()) || validaValorNulo(coletaParametroMonitoramento)));
    }

    private boolean validaValorNulo(ColetaParametroMonitoramento coletaParametroMonitoramento) {
	    if(coletaParametroMonitoramento.getValor() == null) {
	        if(coletaParametroMonitoramento.getJustificativa() != null) {
	            return true;
            }
        }
        return false;
    }

    public boolean isTemContestacao(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        return existeContestacaoPendente(coletaParametroMonitoramento);
    }

    public boolean isPodeExcluirContestacao(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        return isTemContestacao(coletaParametroMonitoramento);
    }

    public void contestar(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        try {
            if (coletaParametroMonitoramento != null) {
                coletaParametroMonitoramentoContestacao = new ColetaParametroMonitoramentoContestacao(coletaParametroMonitoramento);
                return;
            }
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
        }
    }

    public void gravarContestacao() {
        try {
            Coleta coleta;
            ColetaParametroMonitoramento coletaParametroMonitoramento;
            if (this.coletaParametroMonitoramentoContestacao != null && this.coletaParametroMonitoramentoContestacao.getDescricao() != null) {
                if (coletaParametroMonitoramentoContestacao.getDescricao().trim().length() > 500) {
                    this.facesUtil.addErrorMessage(null, "Favor informar a Descrição com um limite máximo de 500 caracteres");
                    return;
                } else if (coletaParametroMonitoramentoContestacao.getDescricao().trim().length() < 3) {
                    this.facesUtil.addErrorMessage(null, "Favor informar a Descrição com um limite mínimo de 3 caracteres");
                    return;
                }
                PessoaFisica pessoaLogada = security.getLoggedIn().<PessoaFisica>self();
                if (this.coletaParametroMonitoramentoContestacao.isPersistent()) {
                    this.coletaParametroMonitoramentoContestacao.setDataAlteracaoContestacao(new Date());
                    this.coletaParametroMonitoramentoContestacao.setResponsavelAlteracaoContestacao(pessoaLogada);
                } else {
                    this.coletaParametroMonitoramentoContestacao.setResponsavelContestacao(pessoaLogada);
                    this.coletaParametroMonitoramentoContestacao.setDataContestacao(new Date());
                    this.coletaParametroMonitoramentoContestacao.setValorContestado(this.coletaParametroMonitoramentoContestacao.getColetaParametroMonitoramento().getValor());
                    this.coletaParametroMonitoramentoContestacao.setSituacaoContestacaoColeta(SituacaoContestacaoColeta.PENDENTE);
                }
                this.coletaParametroMonitoramentoContestacao = coletaParametroMonitoramentoContestacaoBO.save(this.coletaParametroMonitoramentoContestacao);
                this.coletaParametroMonitoramentoContestacao.getColetaParametroMonitoramento().setValidarResultado(false);
                int indexParametro = model.getColetaParametroMonitoramentos().indexOf(this.coletaParametroMonitoramentoContestacao.getColetaParametroMonitoramento());
                int indexContestacao = model.getColetaParametroMonitoramentos().get(indexParametro).getColetaParametroMonitoramentoContestacoes().indexOf(this.coletaParametroMonitoramentoContestacao);
                if (indexContestacao >= 0) {
                    model.getColetaParametroMonitoramentos().get(indexParametro).getColetaParametroMonitoramentoContestacoes().remove(indexContestacao);
                    model.getColetaParametroMonitoramentos().get(indexParametro).getColetaParametroMonitoramentoContestacoes().add(indexContestacao, this.coletaParametroMonitoramentoContestacao);
                } else {
                    model.getColetaParametroMonitoramentos().get(indexParametro).getColetaParametroMonitoramentoContestacoes().add(this.coletaParametroMonitoramentoContestacao);
                }
                this.facesUtil.addInfoMessage(null, "Solicitação de Correção salva com sucesso.");
            } else {
                if (this.coletaParametroMonitoramentoContestacao.getDescricao() == null) {
                    this.facesUtil.addErrorMessage(null, "Favor informar a Descrição da Solicitação de Correção");
                }
            }
        } catch (SGIException e) {
            this.facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public void removerContestacao(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        try {
            setarContestacao(coletaParametroMonitoramento);
            if (this.coletaParametroMonitoramentoContestacao != null && this.coletaParametroMonitoramentoContestacao.getDescricao() != null) {
                this.coletaParametroMonitoramentoContestacao.setSituacaoContestacaoColeta(SituacaoContestacaoColeta.EXCLUIDA);
                this.coletaParametroMonitoramentoContestacao = coletaParametroMonitoramentoContestacaoBO.save(this.coletaParametroMonitoramentoContestacao);
                this.coletaParametroMonitoramentoContestacao.getColetaParametroMonitoramento().getColetaParametroMonitoramentoContestacoes().remove(this.coletaParametroMonitoramentoContestacao);
                coletaParametroMonitoramento.setColetaParametroMonitoramentoContestacoes(coletaParametroMonitoramentoContestacaoBO.findAllByColetaParametroMonitoramento(coletaParametroMonitoramento));
                this.facesUtil.addInfoMessage(null, "Solicitação de Correção removida com sucesso.");
            } else {
                this.facesUtil.addErrorMessage(null, "Favor selecionar uma Solicitação de Correção antes de excluir.");
            }
        } catch (SGIException e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao remover uma solicitação de Correção, favor contactar o nosso suporte");
        }
    }

    public void setarContestacao(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        coletaParametroMonitoramentoContestacao = getContestacaoPendente(coletaParametroMonitoramento);
        coletaParametroMonitoramentoContestacao = coletaParametroMonitoramentoContestacaoBO.findById(ColetaParametroMonitoramentoContestacao.class, coletaParametroMonitoramentoContestacao.getId());
    }

    private boolean isExisteContestacaoPendente(ColetaParametroMonitoramento coletaParametroMonitoramento) {
	    coletaParametroMonitoramento.setColetaParametroMonitoramentoContestacoes(coletaParametroMonitoramentoContestacaoBO.findAllPendentesByColetaParametroMonitoramento(coletaParametroMonitoramento));
        for (ColetaParametroMonitoramentoContestacao coletaParametroMonitoramentoContestacao : coletaParametroMonitoramento.getColetaParametroMonitoramentoContestacoes()) {
            if (SituacaoContestacaoColeta.PENDENTE.equals(coletaParametroMonitoramentoContestacao.getSituacaoContestacaoColeta())) {
                return true;
            }
        }
        return false;
    }

    private boolean isExisteContestacaoPendente() {
        for (ColetaParametroMonitoramento coletaParametroMonitoramento : model.getColetaParametroMonitoramentos()) {
            if (isExisteContestacaoPendente(coletaParametroMonitoramento)) {
                return true;
            }
        }
        return false;
    }

    private ColetaParametroMonitoramentoContestacao getContestacaoPendente(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        if (coletaParametroMonitoramento == null) return null;
        return getContestacaoPendente(coletaParametroMonitoramento.getColetaParametroMonitoramentoContestacoes());
    }

    public ColetaParametroMonitoramentoContestacao getContestacaoPendente(List<ColetaParametroMonitoramentoContestacao> coletaParametroMonitoramentoContestacoes) {
        if (coletaParametroMonitoramentoContestacoes == null) return null;
        for (ColetaParametroMonitoramentoContestacao coletaParametroMonitoramentoContestacao : coletaParametroMonitoramentoContestacoes) {
            if (SituacaoContestacaoColeta.PENDENTE.equals(coletaParametroMonitoramentoContestacao.getSituacaoContestacaoColeta())) {
                return coletaParametroMonitoramentoContestacao;
            }
        }
        return null;
    }

    public List<ColetaParametroMonitoramentoContestacao> getContestacaoPendentes(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        if (coletaParametroMonitoramento == null) return null;
        List<ColetaParametroMonitoramentoContestacao> contestacoes = new ArrayList<>();
        for (ColetaParametroMonitoramentoContestacao contestacao : coletaParametroMonitoramento.getColetaParametroMonitoramentoContestacoes()) {
            if (SituacaoContestacaoColeta.PENDENTE.equals(contestacao.getSituacaoContestacaoColeta())) {
                contestacoes.add(contestacao);
            }
        }
        return contestacoes;
    }

    public String getDescricaoContestacaoPendente(List<ColetaParametroMonitoramentoContestacao> coletaParametroMonitoramentoContestacoes) {
        ColetaParametroMonitoramentoContestacao coletaParametroMonitoramentoContestacao = getContestacaoPendente(coletaParametroMonitoramentoContestacoes);
        if (coletaParametroMonitoramentoContestacao != null) {
            return coletaParametroMonitoramentoContestacao.getDescricao();
        }
        return "";
    }

    public boolean showJustificativaContestacao(List<ColetaParametroMonitoramentoContestacao> coletaParametroMonitoramentoContestacoes) {
        return getContestacaoPendente(coletaParametroMonitoramentoContestacoes) != null && existemContestacoesPendentes();
    }

    public boolean esteParametroPodeSerRetificado(ColetaParametroMonitoramento coletaParametroMonitoramento) {
	    if(SituacaoColeta.REALIZADA.equals(model.getSituacao())) {
	        if(SituacaoParametroMonitoramento.VALIDADO.equals(coletaParametroMonitoramento.getSituacao()) && !isTemContestacao(coletaParametroMonitoramento)) {
	            return false;
            }
            return true;
        }
        if (coletaParametroMonitoramento.getSituacao() == null && isTecnicoResponsavelAndExisteContestacaoPendente(coletaParametroMonitoramento)) {
            return true;
        } else if (coletaParametroMonitoramento.getSituacao() == null){
            return false;
        }
        switch (coletaParametroMonitoramento.getSituacao()) {
            case VALIDADO:
                if (isTecnicoResponsavelAndExisteContestacaoPendente(coletaParametroMonitoramento)) {
                    return true;
                }
                return securityMB.hasUserPermissionInModule(securityMB.getCodigo(), false, "UPDATEPARAMETROMONITORAMENTOVALIDADO");
            case APROVADO:
                if (isTecnicoResponsavelAndExisteContestacaoPendente(coletaParametroMonitoramento)) {
                    return true;
                }
                return securityMB.hasUserPermissionInModule(securityMB.getCodigo(), false, "UPDATEPARAMETROMONITORAMENTOAPROVADO");
            default:
                if (coletaParametroMonitoramento.getSituacao() == null)
                    return securityMB.hasUserPermissionInModule(securityMB.getCodigo(), false, "UPDATE");
        }
        return false;
    }

    private boolean isTecnicoResponsavelAndExisteContestacaoPendente(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        if (isTecnicoResponsavel() && isTemContestacao(coletaParametroMonitoramento)) {
            return true;
        }
        return false;
    }

    public boolean showParametro(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        return coletaParametroMonitoramento.getParametroMonitoramento().getDeterminacaoValor().getId().equals(0);
    }

    public boolean estaColetaPodeSerRetificada() {
        boolean validada = SituacaoColeta.VALIDADA.equals(model.getSituacao());
        boolean aprovada = SituacaoColeta.APROVADA.equals(model.getSituacao());
        boolean existemContestacoesPendentes = existemContestacoesPendentes();

        if ((validada || aprovada) && existemContestacoesPendentes) {
            if (isTecnicoResponsavel()) {
                return true;
            }
        }
        return false;
    }

    private int indexView;

    public int getIndexView() {
        return estaColetaPodeSerRetificada() ? 1 : indexView;
    }

    public void setIndexView(int indexView) {
        this.indexView = indexView;
    }

    public int getNextAba() {
        return indexView;
    }

    public List<Coleta> getColetasSelecionadas() {
        return coletasSelecionadas;
    }

    public void setColetasSelecionadas(List<Coleta> coletasSelecionadas) {
        this.coletasSelecionadas = coletasSelecionadas;
    }

    public List<ColetaParametroMonitoramento> getColetaParametrosMonitoramentoSelecionados() {
        return coletaParametrosMonitoramentoSelecionados;
    }

    public void setColetaParametrosMonitoramentoSelecionados(List<ColetaParametroMonitoramento> coletaParametrosMonitoramentoSelecionados) {
        this.coletaParametrosMonitoramentoSelecionados = coletaParametrosMonitoramentoSelecionados;
    }

    public String getObservacaoRelatorioEnsaio() {
        return observacaoRelatorioEnsaio;
    }

    public void setObservacaoRelatorioEnsaio(String observacaoRelatorioEnsaio) {
        this.observacaoRelatorioEnsaio = observacaoRelatorioEnsaio;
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

    public List<RelatorioEnsaio> getRelatorios() {
        return relatorios;
    }

    public void setRelatorios(List<RelatorioEnsaio> relatorios) {
        this.relatorios = relatorios;
    }

    public List<Interessado> getInteressados() {
        return interessados;
    }

    public void setInteressados(List<Interessado> interessados) {
        this.interessados = interessados;
    }

    public Interessado getInteressado() {
        return interessado;
    }

    public void setInteressado(Interessado interessado) {
        this.interessado = interessado;
    }

    public void setIndexViewRelatorio(int indexViewRelatorio) {
        this.indexViewRelatorio = indexViewRelatorio;
    }

    public int getIndexViewRelatorio() {
        if(abaSelecionada() == -1) {
            if (relatoriosWrapper != null) {
                if (relatoriosWrapper.size() > 0) {
                    return 3;
                }
            }
        }
        return indexViewRelatorio;
    }

    private int abaSelecionada(){
        if(selecionarAba > -1)
            indexViewRelatorio = selecionarAba;
        selecionarAba = -1;
        return indexViewRelatorio;
    }

    public int nextAbaRelatorioEnsaio(org.primefaces.event.TabChangeEvent event) {
        int index = ((TabView) event.getComponent()).getActiveIndex();
        setIndexViewRelatorio(index);
        return getIndexViewRelatorio();
    }

    private void limparListasRelatorioEnsaio() {
        if (coletasSelecionadas != null && !coletasSelecionadas.isEmpty()) coletasSelecionadas.clear();
        if (interessados != null && !interessados.isEmpty()) interessados.clear();
        if (coletaParametrosMonitoramentoSelecionados != null && !coletaParametrosMonitoramentoSelecionados.isEmpty()) coletaParametrosMonitoramentoSelecionados.clear();
        if (coletaParametrosMonitoramentoSelecionadosPorColeta != null && !coletaParametrosMonitoramentoSelecionadosPorColeta.isEmpty()) coletaParametrosMonitoramentoSelecionadosPorColeta.clear();
    }

    public String cancelarGerarRelatorioEnsaio() {
        limparListasRelatorioEnsaio();
        return "/qualihidro/coleta/default?faces-redirect=true";
    }

    public void checkAllParametrosRelatorioEnsaio(Coleta coleta) {
        if (coletaParametrosMonitoramentoSelecionados == null) {
            coletaParametrosMonitoramentoSelecionados = new ArrayList<>();
        }
        if (coleta != null && !coleta.getColetaParametroMonitoramentos().isEmpty()) {
            for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
                coletaParametroMonitoramento.setParametroMonitoramentoSelecionado(this.checkAllParametroRelatorioEnsaio);
                if (this.checkAllParametroRelatorioEnsaio) {
                    if (!coletaParametrosMonitoramentoSelecionados.contains(coletaParametroMonitoramento)){
                        coletaParametrosMonitoramentoSelecionados.add(coletaParametroMonitoramento);
                    }
                } else {
                    coletaParametrosMonitoramentoSelecionados.remove(coletaParametroMonitoramento);
                }
            }
        }
    }

    public List<RelatorioEnsaioWrapper> getRelatoriosWrapper() {
        return relatoriosWrapper;
    }

    public void setRelatoriosWrapper(List<RelatorioEnsaioWrapper> relatoriosWrapper) {
        this.relatoriosWrapper = relatoriosWrapper;
    }

    public List<RelatorioEnsaioWrapper> getRelatoriosEnsaioWrapperByColeta(Coleta coleta) {
        List<RelatorioEnsaioWrapper> relatoriosEnsaioWrapper = new ArrayList<>();
        for (RelatorioEnsaioWrapper relatorioEnsaioWrapper : getRelatoriosWrapper()) {
            if (coleta.equals(relatorioEnsaioWrapper.getColeta())) {
                relatoriosEnsaioWrapper.add(relatorioEnsaioWrapper);
            }
        }
        return relatoriosEnsaioWrapper;
    }

}