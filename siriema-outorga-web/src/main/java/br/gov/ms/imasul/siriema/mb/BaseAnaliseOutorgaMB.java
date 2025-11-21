package br.gov.ms.imasul.siriema.mb;

import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.chart.HistoricoDeclaracaoUsoChart;
import br.gov.ms.imasul.siriema.client.imp.OutorgaServiceClientImp;
import br.gov.ms.imasul.siriema.consumer.ConsumerTransparenciaPortariaOutorga;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.DisponibilidadeHidricaWrapper;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.PreferenciaMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import com.lowagie.text.DocumentException;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.TabChangeEvent;
import org.primefaces.event.TabCloseEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.DualListModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.chart.CartesianChartModel;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.naming.NamingException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
import java.util.Map.Entry;

import static br.gov.ms.imasul.siriema.util.cdi.CDIServiceLocator.getBeanManager;


@Named
public abstract class BaseAnaliseOutorgaMB extends BaseMB<Outorga> {

    private String defaultPackage;

    private static final long serialVersionUID = 1L;

    private static final long CONVERSATION_TIMEOUT = 3600000;

    @EJB IProcessoOutorgaBO processoOutorgaBO;
    @EJB IAnaliseOutorgaBO analiseOutorgaBO;
    @EJB IDeclaracaoUsoBO declaracaoUsoBO;
    @EJB IProcessoAdministrativoBO processoAdministrativoBO;
    @EJB ITipoProcessoOutorgaBO tipoProcessoOutorgaBO;
    @EJB IEtapaBO etapaBO;
    @EJB ITecnicoBO tecnicoBO;
    @EJB IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;
    @EJB ISequenciaBO sequenciaBO;
    @EJB IOficioPendenciaBO oficioPendenciaBO;
    @EJB IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO ;
    @EJB IModeloPendenciaBO modeloPendenciaBO;
    @EJB IProcessoAdministrativoParticipeBO processoAdministrativoParticipeBO;
    @EJB ICorpoDaguaBO corpoDaguaBO;
    @EJB IPessoaDocumentoBO pessoaDocumentoBO;
    @EJB IBaseBO<ParecerProcessoAdministrativo> parecerProcessoAdministrativoBO;
    @EJB IBaseBO<MemoriaCalculoEmpreendimento> memoriaCalculoEmpreendimentoBO;
    @EJB IBaseBO<MemoriaCalculoCaptacaoSubterranea> memoriaCalculoCaptacaoSubterraneaBO;
    @EJB IBaseBO<MemoriaCalculoLancamento> baseBOMemoriaCalculoLancamento;
    @EJB IBaseBO<MemoriaCalculoCaptacaoSuperficial> memoriaCalculoCaptacaoSuperficialBO;
    @EJB IPortariaOutorgaBO portariaOutorgaBO;
    @EJB IDocumentoBO documentoBO;
    @EJB IBaseBO<PadraoQualidade> padraoQualidadeBO;

    @Inject ProjecaoBO projecaoBO;
    @Inject SecurityMB security;
    @Inject MunicipioBO municipioBO;
    @Inject PreferenciaMB preferencias;
    @Inject UploadMB uploadMB;
    @Inject DeclaracaoUsoMB	declaracaoUsoMB;
    @Inject ProcessoOutorgaMB processoOutorgaMB;
    @Inject MemoriaCalculoLancamentoBO memoriaCalculoLancamentoBO;
    @Inject ConsumerTransparenciaPortariaOutorga consumerTransparenciaPortariaOutorga;

    private List<String> paginas = new ArrayList<String>();

    private List<String> breadCrumb = new ArrayList<String>();

    private int indice;

    private Integer id;

    private String paginaAtual;

    private DeclaracaoUso declaracaoUsoAtual;

    private EtapaAnaliseTecnicaOutorga etapaAtualAnalise = null;

    private ProcessoAdministrativoParticipe responsavelTecnico = new ProcessoAdministrativoParticipe();

    private ProcessoAdministrativoParticipe requerente = new ProcessoAdministrativoParticipe();

    private List<ProcessoAdministrativoParticipe> listParticipantes = new ArrayList<ProcessoAdministrativoParticipe>();

    private List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumento = new ArrayList<ProcessoAdministrativoDocumento>();

    private List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumentoRenovacao = new ArrayList<ProcessoAdministrativoDocumento>();

    private List<OficioPendencia> listOficioPendencia = new ArrayList<>();
    private Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapPapDocumento
            = new HashMap<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>();

    private Map<DeclaracaoUso, Boolean> isEditMemoriaCalculo = new HashMap<DeclaracaoUso, Boolean>();

    private Boleto boleto = new Boleto();

    private String posse;

    private String caminhoArquivoVisualizador;

    private String includeDetailPonto;

    private ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();

    private Integer visaoAtual;

    OutorgaServiceClientImp outorgaServiceClient = new OutorgaServiceClientImp();

    private byte[] pdf;

    @Resource(lookup = "java:app/data/temp")
    private String path = null;

    private String caminhoRelatorio;

    private Integer prazoVigencia;
    private boolean isEditPrazoVigencia;

    private Tramitacao tramitacao = new Tramitacao();

    private TipoIdentificacaoPessoa tipoPessoa;

    private OficioPendencia oficioPendenciaSelecionado = new OficioPendencia();

    private DualListModel<Etapa> etapaDualList;
    private List<Etapa> etapaSource = new ArrayList<Etapa>();
    private List<Etapa> etapaTarget = new ArrayList<Etapa>();

    private DualListModel<SituacaoOutorga> situacaoOutorgaDualList;
    private List<SituacaoOutorga> situacaoOutorgaSource = new ArrayList<SituacaoOutorga>();
    private List<SituacaoOutorga> situacaoOutorgaTarget = new ArrayList<SituacaoOutorga>();

    private DualListModel<Municipio> municipioDualList;
    private List<Municipio> municipioSource = new ArrayList<Municipio>();
    private List<Municipio> municipioTarget = new ArrayList<Municipio>();

    private List<DeclaracaoUso> listDeclaracaoUsos = new ArrayList<DeclaracaoUso>();
    private DualListModel<TipoPontoInterferencia> tipoPontoInterferenciaDualList;
    private List<TipoPontoInterferencia> tipoPontoInterferenciaSource = new ArrayList<TipoPontoInterferencia>();
    private List<TipoPontoInterferencia> tipoPontoInterferenciaTarget = new ArrayList<TipoPontoInterferencia>();

    private DualListModel<TipoFinalidadeUso> tipoFinalidadeUsoDualList;
    private List<TipoFinalidadeUso> tipoFinalidadeUsoSource = new ArrayList<TipoFinalidadeUso>();
    private List<TipoFinalidadeUso> tipoFinalidadeUsoTarget = new ArrayList<TipoFinalidadeUso>();

    private DualListModel<CorpoDagua> subBaciaDualList;
    private List<CorpoDagua> subBaciaSource = new ArrayList<CorpoDagua>();
    private List<CorpoDagua> subBaciaTarget = new ArrayList<CorpoDagua>();

    private DualListModel<CorpoDagua> sistemaAquiferoDualList;
    private List<CorpoDagua> sistemaAquiferoSource = new ArrayList<CorpoDagua>();
    private List<CorpoDagua> sistemaAquiferoTarget = new ArrayList<CorpoDagua>();

    private List<PessoaFisica> listTecnicosCI = new ArrayList<PessoaFisica>();

    @Inject
    @PessoaLoggedIn
    IPessoa pessoaLoggedIn;

    private BaseLazyDataModel<Outorga> lazyListVisao;

    private boolean isSearch;

    private CoordenadaDMS coordenadaPesquisa = new CoordenadaDMS();

    private Boolean possuiPortariaEmitidaLocalizar;

    private Boolean processoFormalizadoLocalizar;

    private String motivoRecusaFormar;
    private CentroInformacao setorSelected;

    private Pessoa pessoaRequerente;

    private AnaliseTecnicaOutorga analiseTecnica;

    private Boolean etapaDeferida;

    private Map<Pessoa, List<ProcessoAdministrativoDocumento>> mapPessoaProcessoDocumento = new HashMap<Pessoa, List<ProcessoAdministrativoDocumento>>();

    private Documento modeloDocumentoComplementar = new Documento();
    private List<ProcessoAdministrativoDocumento> listModelosDocumentosComplementares = new ArrayList<ProcessoAdministrativoDocumento>();
    private List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos = new ArrayList<ProcessoAdministrativoDocumento>();

    private ProcessoAdministrativoDocumento processoAdministrativoDocumento;

    private List<ModeloPendencia> filteredModelosPendencia;

    private boolean editarPendencia;

    private PendenciaAnaliseTecnicaOutorga pendenciaAnaliseTecnicaEdit;

    private ProcessoAdministrativoCondicionanteEspecifica condicionanteEspecifica = new ProcessoAdministrativoCondicionanteEspecifica();

    private Outorga outorgaTransferencia;

    private Outorga outorgaRenovacao;

    private Boolean possuiPortariaAssinadaDigitalmente;

    @EJB
    IBaseBO<CondicionanteEspecificaAnaliseTecnicaOutorga> condicionanteEspecificaAnaliseTecnicaOutorgaBO;
    private static final int MINHA_PAUTA = 1;
    private static final int PAUTA_GERAL = 2;
    private static final int PRE_PROCESSO = 3;
    private static final int PESQUISA = 4;
    private static final int PENDENTEAR = 5;
    private static final int PENDENTE_RELATORIO = 6;

    /*Constantes que definem os botões da analise de tramitações*/
    private static final String ACEITO = "0";
    private static final String PENDENTE = "1";
    private static final String RECUSADO = "2";
    private static final String RETIDO = "3";

    private static final String FLUXO_TRANSFERENCIA = "Analise de Processo de Transferência de Outorga";

    private List<String> botoesTramitacao = new ArrayList<>();
    List<Tramitacao> listTramitacao = new ArrayList<>();

    private ParecerProcessoAdministrativo parecer = new ParecerProcessoAdministrativo();
    private List<ParecerProcessoAdministrativo> listPareceres = new ArrayList<ParecerProcessoAdministrativo>();
    private boolean editar;
    private String arquivoParecer;

    private Map<DeclaracaoUso, MemoriaCalculoEmpreendimento> memoriaCalculoEmpreendimentoMap = new HashMap<DeclaracaoUso, MemoriaCalculoEmpreendimento>();
    private Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoDisponibilidadeHidricaMap = new HashMap<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea>();

    private Map<DeclaracaoUso, MemoriaCalculoCaptacaoSuperficial> memoriaCalculoCaptacaoSuperficialMap = new HashMap<DeclaracaoUso, MemoriaCalculoCaptacaoSuperficial>();

    private Map<DeclaracaoUso, MemoriaCalculoBarramento> memoriaCalculoBarramentoMap = new HashMap<DeclaracaoUso, MemoriaCalculoBarramento>();

    private Map<DeclaracaoUso, MemoriaCalculoLancamento> memoriaCalculoLancamentoMap = new HashMap<DeclaracaoUso, MemoriaCalculoLancamento>();

    private int indiceAnaliseEmpreendimento = -1;

    private List<ProcessoOutorgaDeclaracaoUso> listaHistoricoDURHs;

    private double reservaExplotavelSistemaAquifero;

    private CartesianChartModel graficoHistoricoAquifero;

    private PortariaOutorga portariaOutorga = new PortariaOutorga();

    private MemoriaCalculoCaptacaoSuperficial memoriaReprovarCS = new MemoriaCalculoCaptacaoSuperficial();

    private MemoriaCalculoBarramento memoriaReprovarBarramento = new MemoriaCalculoBarramento();

    private MemoriaCalculoLancamento memoriaReprovarLancamento = new MemoriaCalculoLancamento();

    private List<ProcessoAdministrativoDocumento> listDocumentosComplementares = new ArrayList<ProcessoAdministrativoDocumento>();

    private List<ProcessoAdministrativoPendencia> notificacoesPendencia = new ArrayList<ProcessoAdministrativoPendencia>();

    private List<HistoricoBlockchain> listHistoricoBlockchainAnaliseTecnicaOutorga;
    private List<HistoricoBlockchain> listHistoricoBlockchainProcessoOutorga;
    private List<HistoricoBlockchain> listHistoricoBlockchainProcessoOutorgaDocumento;
    private String urlBlockchainQRCode;

    private ProcessoAdministrativoPendencia pendenciaSelected = new ProcessoAdministrativoPendencia();

    private FormularioOutorgaCNAR40 formularioCNAR40 = new FormularioOutorgaCNAR40();

    private List<Outorga> transferenciasOutorga = new ArrayList<Outorga>();

    private boolean barramentoInsuficienteParaEnergiaHidreletrica = false;

    private String justificativaDeferimentoTelaDetalhes;

    public BaseAnaliseOutorgaMB() {
        this.situacaoOutorgaDualList = new DualListModel<SituacaoOutorga>(this.situacaoOutorgaSource, this.situacaoOutorgaTarget);
        this.etapaDualList = new DualListModel<Etapa>(this.etapaSource, this.etapaTarget);
        this.municipioDualList = new DualListModel<Municipio>(this.municipioSource, this.municipioTarget);
        this.tipoPontoInterferenciaDualList = new DualListModel<TipoPontoInterferencia>(this.tipoPontoInterferenciaSource, this.tipoPontoInterferenciaTarget);
        this.tipoFinalidadeUsoDualList = new DualListModel<TipoFinalidadeUso>(this.tipoFinalidadeUsoSource, this.tipoFinalidadeUsoTarget);
        this.subBaciaDualList = new DualListModel<CorpoDagua>(this.subBaciaSource, this.subBaciaTarget);
        this.sistemaAquiferoDualList = new DualListModel<CorpoDagua>(this.sistemaAquiferoSource, this.sistemaAquiferoTarget);
    }

    public abstract void populaListaDePaginas();

    public abstract void populaBreadCrumb();

    public String getPaginaAtual() {
        populaListaDePaginas();
        if (indice >= (paginas.size() - 1)) {
            paginaAtual = paginas.get(paginas.size() - 1);
        } else {
            paginaAtual = paginas.get(indice);
        }

        return paginaAtual;
    }

    public String avancar() {
        if (paginas.isEmpty() || (indice >= paginas.size() - 1)) {
            indice = paginas.size() - 1;
        } else {
            indice++;
        }
        criarAnaliseTecnicaSeNaoExistir();
        if (etapaAtualAnalise.equals(EtapaAnaliseTecnicaOutorga.CONCLUSAO) && existeEtapaNaoConcluida()) {
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addErrorMessage(null, "A tela de conclusão somente estará disponível após a conclusão de todas as etapas.");
            indice--;
            return viewAnalise();
        }
        return FacesUtil.getViewId() + "?faces-redirect=true";
    }

    public String voltar() {
        if (indice <= 0) {
            indice = 0;
        } else {
            indice--;
        }
        criarAnaliseTecnicaSeNaoExistir();
        return FacesUtil.getViewId() + "?faces-redirect=true";
    }

    public String analisarProcesso() {
        if (model == null) {
            facesUtil.addWarningMessage(null, "Favor selecionar um processo para esta operação.");
            return null;
        }

        if (!SituacaoProcesso.ATIVO.equals(model.getSituacaoProcesso()) && !SituacaoOutorga.CRIADO.equals(model.getSituacaoOutorga())) {
            facesUtil.addWarningMessage(null, "Somente Processos de Outorga ativos e com situação igual a Criado podem ser analisados.");
            return null;
        }

        if (!model.getTramitacaoAtual().getTecnico().equals(security.getLoggedIn())) {
            facesUtil.addWarningMessage(null, "Somente o Técnico responsável atualmente pelo Processo pode analisá-lo.");
            return null;
        }
        beginConversation(CONVERSATION_TIMEOUT);


        return viewAnalise();
    }

    public String viewDadosProcesso() {
        tramitacao = new Tramitacao();
        return getDefaultPackage() + "dadosprocesso?faces-redirect=true";
    }

    public abstract String viewAnalise();

    protected void populaMapMemoriaCalculoEmpreendimento() {
        List<MemoriaCalculoEmpreendimento> mceList = this.analiseOutorgaBO.getMemoriaCalculoEmpreendimentoOutorgas(model);
        List<DeclaracaoUso> listaDeclaracoes = getListDeclaracaoUsos();

        for (MemoriaCalculoEmpreendimento mce : mceList) {
            memoriaCalculoEmpreendimentoMap.put(mce.getDeclaracaoUso(), mce);
        }

        for (DeclaracaoUso declaracaoUso : listaDeclaracoes) {

            if (memoriaCalculoEmpreendimentoMap.get(declaracaoUso) == null) {
                memoriaCalculoEmpreendimentoMap.put(declaracaoUso, new MemoriaCalculoEmpreendimento());
            }

            if (memoriaEmpreendimentoEhEditavel(declaracaoUso)) {
                isEditMemoriaCalculo.put(declaracaoUso, true);
            } else {
                isEditMemoriaCalculo.put(declaracaoUso, false);
            }
        }
    }

    private boolean memoriaEmpreendimentoEhEditavel(DeclaracaoUso declaracaoUso) {
        return !memoriaCalculoEmpreendimentoMap.get(declaracaoUso).isPersistent() ||
                (memoriaCalculoEmpreendimentoMap.get(declaracaoUso).getPlanilha() == null
                        || memoriaCalculoEmpreendimentoMap.get(declaracaoUso).getDescricao() == null);
    }

    protected void populaMapMemoriaCalculoDisponibilidadeHidrica() {
        List<DeclaracaoUso> duList = getListDeclaracaoUsos();
        List<ProcessoOutorgaDeclaracaoUso> poduList = analiseOutorgaBO.findProcessoOutorgaDeclaracaoUsosByProcessoOutorga(model);
        for (ProcessoOutorgaDeclaracaoUso podu : poduList) {
            if (podu.getDeclaracaoUso().getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
                memoriaCalculoDisponibilidadeHidricaMap.put(podu.getDeclaracaoUso(), (MemoriaCalculoCaptacaoSubterranea) podu.getMemoriaCalculoDisponibilidadeHidrica());
            }
        }

        for (DeclaracaoUso declaracaoUso : duList) {
            if (declaracaoUso.getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
                if (memoriaCalculoDisponibilidadeHidricaMap.get(declaracaoUso) == null) {
                    MemoriaCalculoCaptacaoSubterranea mcdh = new MemoriaCalculoCaptacaoSubterranea();
                    memoriaCalculoDisponibilidadeHidricaMap.put(declaracaoUso, mcdh);
                }
            }
        }
    }

    protected void populaMapMemoriaCalculoCaptacaoSuperficial() {
        MemoriaCalculoCaptacaoSuperficial memoriaCalculoCaptacaoSuperficial = new MemoriaCalculoCaptacaoSuperficial();


        for (ProcessoOutorgaDeclaracaoUso podu : model.getOutorgaDeclaracoesUso()) {
            if (podu.getDeclaracaoUso().getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUPERFICIAL)) {
                if (podu.isPersistent()) {
                    analiseOutorgaBO.refreshProcessoOutorgaDeclaracaoUso(podu);
                }
                memoriaCalculoCaptacaoSuperficial = (MemoriaCalculoCaptacaoSuperficial) podu.getMemoriaCalculoDisponibilidadeHidrica();

                if (memoriaCalculoCaptacaoSuperficial != null && memoriaCalculoCaptacaoSuperficial.getMemoriaCalculoReprovada() == null) {
                    memoriaCalculoCaptacaoSuperficial.setMemoriaCalculoReprovada(false);
                }

                memoriaCalculoCaptacaoSuperficialMap.put(podu.getDeclaracaoUso(), memoriaCalculoCaptacaoSuperficial);
            }
        }

        for (DeclaracaoUso declaracaoUso : getListDeclaracaoUsos()) {
            if (declaracaoUso.getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUPERFICIAL)) {
                if (memoriaCalculoCaptacaoSuperficialMap.get(declaracaoUso) == null) {
                    MemoriaCalculoCaptacaoSuperficial mccs = new MemoriaCalculoCaptacaoSuperficial();
                    mccs.setMemoriaCalculoReprovada(false);
                    memoriaCalculoCaptacaoSuperficialMap.put(declaracaoUso, mccs);
                }
            }
        }
    }

    protected void populaMapMemoriaCalculoBarramento() {
        MemoriaCalculoBarramento memoriaCalculoBarramento = new MemoriaCalculoBarramento();


        for (ProcessoOutorgaDeclaracaoUso podu : model.getOutorgaDeclaracoesUso()) {
            if (podu.getDeclaracaoUso().getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO)) {

                if (podu.isPersistent()) {
                    analiseOutorgaBO.refreshProcessoOutorgaDeclaracaoUso(podu);
                }

                memoriaCalculoBarramento = (MemoriaCalculoBarramento) podu.getMemoriaCalculoDisponibilidadeHidrica();

                if (memoriaCalculoBarramento != null && memoriaCalculoBarramento.getMemoriaCalculoReprovada() == null) {
                    memoriaCalculoBarramento.setMemoriaCalculoReprovada(false);
                }

                memoriaCalculoBarramentoMap.put(podu.getDeclaracaoUso(), memoriaCalculoBarramento);
            }
        }

        for (DeclaracaoUso declaracaoUso : getListDeclaracaoUsos()) {
            if (declaracaoUso.getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO)) {
                if (memoriaCalculoBarramentoMap.get(declaracaoUso) == null) {
                    MemoriaCalculoBarramento mcb = new MemoriaCalculoBarramento();
                    mcb.setMemoriaCalculoReprovada(false);
                    memoriaCalculoBarramentoMap.put(declaracaoUso, mcb);
                }
            }
        }
    }

    protected void populaMapMemoriaCalculoLancamento() {

        MemoriaCalculoLancamento memoriaCalculoLancamento = new MemoriaCalculoLancamento();

        for (ProcessoOutorgaDeclaracaoUso podu : model.getOutorgaDeclaracoesUso()) {
            if (podu.getDeclaracaoUso().getTipoPontoInterferencia().equals(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)) {
                if (podu.isPersistent()) {
                    analiseOutorgaBO.refreshProcessoOutorgaDeclaracaoUso(podu);
                }
                if (podu.getMemoriaCalculoDisponibilidadeHidrica() != null) {
                    memoriaCalculoLancamento = podu
                            .getMemoriaCalculoDisponibilidadeHidrica()
                            .<MemoriaCalculoLancamento>self();
                    if (memoriaCalculoLancamento != null
                            && memoriaCalculoLancamento
                            .getMemoriaCalculoReprovada() == null) {
                        memoriaCalculoLancamento
                                .setMemoriaCalculoReprovada(false);
                    }
                }
                memoriaCalculoLancamentoMap.put(podu.getDeclaracaoUso(), memoriaCalculoLancamento);
            }
        }

        for (DeclaracaoUso declaracaoUso : getListDeclaracaoUsos()) {
            if (declaracaoUso.getTipoPontoInterferencia().equals(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)) {
                if (memoriaCalculoLancamentoMap.get(declaracaoUso) == null) {
                    MemoriaCalculoLancamento mcl = new MemoriaCalculoLancamento();
                    mcl.setMemoriaCalculoReprovada(false);
                    memoriaCalculoLancamentoMap.put(declaracaoUso, mcl);
                }
            }
        }
    }

    public String viewAnaliseDetail() {
        if (etapaAtualAnalise == null) {
            return viewAnalise();
        } else {
            return viewDadosProcesso();
        }
    }


    public String viewInserirDocumentosComplementares() {
        if (model == null) {
            facesUtil.addWarningMessage(null, "Favor selecionar um processo para esta operação.");
            return null;
        }
        listProcessoOutorgaDocumentos = processoOutorgaBO.getProcessoOutorgaDocumentos(model);
        return "inserirdocumentos?faces-redirect=true";
    }

    protected String getViewDetail() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        } else {
            carregaDocumentosExigidosProcessoRenovacao();
            beginConversation();
            return getDefaultPackage() + "detail?faces-redirect=true";
        }
    }

    public List<ProcessoAdministrativoDocumento> findProcessoAdministrativoDocumentosOutorgaPreventiva() {
        return processoAdministrativoDocumentoBO
                .findAllByProcessoAdministrativoAndExistsDocumentos(this.model.getProcessoOutorgaPreventiva(),
                        EnumSet.of(DocumentoReferente.PROCESSO));
    }

    public List<ProcessoAdministrativoDocumento> findProcessoAdministrativoDocumentosSubstituidoDaOutorgaAnterior() {
        return processoAdministrativoDocumentoBO
                .findAllByProcessoAdministrativoAndExistsDocumentos(this.model,
                        EnumSet.of(DocumentoReferente.PROCESSO), true, true);
    }

    protected void carregaDocumentosProcesso(List<ProcessoAdministrativoDocumento> listDocumentosComplementares) {
        listProcessoAdministrativoDocumento = processoAdministrativoDocumentoBO
                .findAllByProcessoAdministrativoAndExistsDocumentos(this.model,
                        EnumSet.of(DocumentoReferente.PROCESSO));
        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : listDocumentosComplementares) {
            if (listProcessoAdministrativoDocumento.contains(processoAdministrativoDocumento)) {
                listProcessoAdministrativoDocumento.remove(processoAdministrativoDocumento);
            }
        }
    }

    protected void carregaDocumentosComplementares() {
        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : model.getProcessoAdministrativoDocumentos() ) {
            if (!listDocumentosComplementares.contains(processoAdministrativoDocumento)
                    && processoAdministrativoDocumento.getTipoDocumentoComplementar() != null) {
                listDocumentosComplementares.add(processoAdministrativoDocumento);
            }
        }
    }

    public void carregaDocumentosExigidosProcessoRenovacao() {
        if (model.getProcessoOutorgaRenovacao() !=  null) {
            List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga = new ArrayList<>();

            List<TipoProcessoOutorgaDocumento> documentosTipoPreRequisitoOutorga = ((TipoProcessoOutorga) model.getTipoProcesso()).getTipoProcessoOutorgaDocumentos();
            if (documentosTipoPreRequisitoOutorga != null) {
                documentosTipoProcessoOutorga.addAll(documentosTipoPreRequisitoOutorga);
            }

            //Adiciona os Documentos de Tipo Processo
            for (TipoProcessoOutorgaDocumento tipoProcessoOutorgaDocumento : documentosTipoProcessoOutorga) {
                //Verifica se o documento ja esta adicionado
                documentAdd(tipoProcessoOutorgaDocumento.getDocumento());
            }
        }
    }

    private void documentAdd(Documento doc) {
        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : model.getProcessoAdministrativoDocumentos()) {
            if (processoAdministrativoDocumento.getDocumento().equals(doc)
                 && !listProcessoAdministrativoDocumentoRenovacao.contains(processoAdministrativoDocumento)) {
                listProcessoAdministrativoDocumentoRenovacao.add(processoAdministrativoDocumento);
            }
        }
    }

    protected void carregaTransferenciasProcessoOutorga() {
        setTransferenciasOutorga(analiseOutorgaBO.findProcessosTransferenciaDeferidoByNumeroProcessoTransferido(model));
    }

    public boolean hasShape() {
        return true;
    }

    public boolean isShapeProcessado() {
        return true;
    }


    @Override
    public String viewDefault() {
        if (isSearch) {
            return getDefaultPage();
        }
        try {
            endConversation();
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
        }
        return getDefaultPage();
    }

    public void cancelarProcesso() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }

            validacaoUtil.assertRequired(model.getJustificativaCancelamento(), "Justificativa - Preenchimento obrigatório.");

            if (!validacaoUtil.isValid()) {
                return;
            }

            Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
            if (!tramitacaoAtual.getTecnico().equals(getTecnico())) {
                facesUtil.addWarningMessage(null, "Você não é o responsável pelo processo.");
                return;
            }

            if (SituacaoOutorga.CANCELADO.equals(model.getSituacaoOutorga())) {
                facesUtil.addWarningMessage(null, "Esse processo já se encontra com a situação cancelado.");
                return;
            }

            model.setResponsavelCancelamento(getTecnico());

            model = analiseOutorgaBO.cancelar(model);

            notificarCancelamentoOutorga();

            FacesUtil.getFlash().setKeepMessages(true);

            facesUtil.addInfoMessage(null, "Operação realizada com sucesso");
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    private void notificarCancelamentoOutorga() {
        try {
            analiseOutorgaBO.notificaCancelamentoOutorga(model);
        } catch (SGIErrorException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public boolean possuiJustificativaDeferimento() {
        if(analiseTecnica != null) {
            if(SituacaoAnaliseTecnicaOutorga.DEFERIDA.equals(analiseTecnica.getSituacao())) {
                if (analiseTecnica.getJustificativaDeferimento() != null && !analiseTecnica.getJustificativaDeferimento().isEmpty()) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean verificarFinalidadeOutorga() {
        if (etapaDeferida != null && etapaDeferida) {
            if ("disponibilidadehidrica".equals(getPaginaAtual())) {
                return barramentoInsuficienteParaEnergiaHidreletrica;
            }
        }
        return false;
    }

    public String concluirEtapa() {
        boolean concluirEtapa = true;

        if (etapaDeferida == null) {
            facesUtil.addErrorMessage(null, "Favor informar se a etapa foi DEFERIDA ou INDEFERIDA.");
            return null;
        }

        if (analiseOutorgaBO.existePendenciaNaEtapa(analiseTecnica)) {
            facesUtil.addErrorMessage(null, "Não é possível concluir essa etapa, pois ela ainda possui pendências em aberto vinculadas.");
            concluirEtapa = false;
        }

        if (getPaginaAtual().equals("disponibilidadehidrica")) {
            //salvarMemoriaCalculoDisponibilidadeHidricas();
            //analiseOutorgaBO.saveMemoriasCalculoCaptacaoSuperficial(this.memoriaCalculoCaptacaoSuperficialMap, model, security.getLoggedIn());
            //analiseOutorgaBO.saveMemoriasCalculoBarramento(this.memoriaCalculoBarramentoMap, model, security.getLoggedIn());

            if (etapaDeferida) {
                if (barramentoInsuficienteParaEnergiaHidreletrica) {
                    if (analiseTecnica.getJustificativaDeferimento() == null || analiseTecnica.getJustificativaDeferimento().equals("")) {
                        facesUtil.addErrorMessage(null, "Favor preencher justificativa de deferimento");
                        return null;
                    }
                }
            }
        }

       saveAnaliseTecnica(concluirEtapa);

        if (concluirEtapa) {
            analiseTecnica = new AnaliseTecnicaOutorga();
            etapaAtualAnalise = null;
            etapaDeferida = null;
            barramentoInsuficienteParaEnergiaHidreletrica = false;
            return avancar();
        }

        return null;
    }

    private void saveAnaliseTecnica(boolean concluirEtapa) {
       analiseTecnica.setTecnicoResponsavel(getTecnico());
       analiseOutorgaBO.saveAnaliseTecnica(analiseTecnica, concluirEtapa, etapaDeferida);
    }

    public boolean isProcessoTransferido() {
        if (model != null && model.isPersistent()) {
            outorgaTransferencia = analiseOutorgaBO.findProcessoTransferenciaDeferidoByNumeroProcessoTransferido(model);
            outorgaRenovacao = processoOutorgaBO.findProcessoPreRequisitoRenovacao(model);
            if(outorgaRenovacao  != null && outorgaTransferencia != null){
                if(outorgaTransferencia.getDataCriacao().after(outorgaRenovacao.getDataCriacao())) {
                    return true;
                }
            }
        }
        return outorgaTransferencia != null;
    }

    public boolean isProcessoRenovacao() {
        if (model != null && model.isPersistent()) {
            outorgaRenovacao = processoOutorgaBO.findProcessoPreRequisitoRenovacao(model);
            outorgaTransferencia = analiseOutorgaBO.findProcessoTransferenciaDeferidoByNumeroProcessoTransferido(model);
            if(outorgaRenovacao  != null && outorgaTransferencia != null){
                if(outorgaRenovacao.getDataCriacao().after(outorgaTransferencia.getDataCriacao())) {
                    return true;
                }
            }
        }
        return outorgaRenovacao != null;
    }

    public void validaEmissaoPortariaOutorga() {
        if (model == null) {
            facesUtil.addWarningMessage(null, "Favor selecionar um processo para esta operação.");
            return;
        }

        if(model.getProcessoOutorgaTransferido() != null){
            facesUtil.addWarningMessage(null, "Não é possível emitir portaria para um processo de transferência de outorga.");
            return;
        }

        if(model.getProcessoOutorgaRenovacao() != null){
            facesUtil.addWarningMessage(null, "Não é possível emitir portaria para um processo de Renovação de outorga.");
            return;
        }

        if (!this.model.getSituacaoOutorga().equals(SituacaoOutorga.DEFERIDO)
                && !this.model.getSituacaoOutorga().equals(SituacaoOutorga.INDEFERIDO)) {
            facesUtil.addWarningMessage(null, "Somente Processos de Outorga que tiveram sua análise concluída podem ser autorizados para emissão da Portaria de Outorga.");
            return;
        }

        portariaOutorga = portariaOutorgaBO.findBySituacaoAndProcessoOutorga(model, SituacaoPortariaOutorga.RASCUNHO);

        if (portariaOutorga != null) {
            portariaOutorga.setDataEmissao(new Date());
        } else {
            if (isProcessoTransferido()) {

                portariaOutorga = ObjectUtil.firstNonNull(
                        portariaOutorgaBO.findBySituacaoAndProcessoOutorga(model, SituacaoPortariaOutorga.EMITIDA),
                        portariaOutorgaBO.findLastPortariaByOutorgaAndSituacao(model, SituacaoPortariaOutorga.REVOGADA)
                );
                return;

            }
            if(isProcessoRenovacao()) {
                portariaOutorga = ObjectUtil.firstNonNull(
                portariaOutorgaBO.findBySituacaoAndProcessoOutorga(model, SituacaoPortariaOutorga.EMITIDA),
                        portariaOutorgaBO.findLastPortariaByOutorgaAndSituacao(model, SituacaoPortariaOutorga.REVOGADA)
                );
                portariaOutorga.setDataEmissao(new Date());
                return;
            }
            portariaOutorga = new PortariaOutorga();
            facesUtil.addWarningMessage(null, "Esse processo já possui uma Portaria Emitida, para visualizá-la acesse a página de Detalhes.");
            return;
        }
    }

    public void validaEmitirPortariaOutorga() {
        if (this.portariaOutorga.getDataEmissao() == null) {
            facesUtil.addWarningMessage("portariaOutorga", "Data de Emissão - Preenchimento Obrigatório");
            return;
        }
    }

    public void viewReprovarDHBarramento(DeclaracaoUso declaracaoUso) {
        MemoriaCalculoBarramento mcb = this.memoriaCalculoBarramentoMap.get(declaracaoUso);

        if (mcb.getMemoriaCalculoReprovada()) {
            memoriaReprovarBarramento = (MemoriaCalculoBarramento) mcb.getMemoriaCalculoManual();
        } else {
            memoriaReprovarBarramento = new MemoriaCalculoBarramento();
        }
    }

    public void viewReprovarDHCapSuperficial(DeclaracaoUso declaracaoUso) {
        MemoriaCalculoCaptacaoSuperficial mccs = this.memoriaCalculoCaptacaoSuperficialMap.get(declaracaoUso);

        if (mccs.getMemoriaCalculoReprovada()) {
            memoriaReprovarCS = (MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual();
        } else {
            memoriaReprovarCS = new MemoriaCalculoCaptacaoSuperficial();
        }
    }

    public void viewReprovarLancamento(DeclaracaoUso declaracaoUso) {
        MemoriaCalculoLancamento mcLancamento = this.memoriaCalculoLancamentoMap.get(declaracaoUso);

        if (mcLancamento.getMemoriaCalculoReprovada()) {
            memoriaReprovarLancamento = (MemoriaCalculoLancamento) mcLancamento.getMemoriaCalculoManual();
        } else {
            memoriaReprovarLancamento = new MemoriaCalculoLancamento(getTecnico());
        }
    }

    public void saveReprovarDHCapSuperficial(DeclaracaoUso declaracaoUso) {
        try {
            MemoriaCalculoCaptacaoSuperficial mccs = this.memoriaCalculoCaptacaoSuperficialMap.get(declaracaoUso);
            String idDialog = "reprovar" + declaracaoUso.getNumero();

            if (memoriaReprovarCS.getMetodologiaCalculo() == null) {
                facesUtil.addErrorMessage(idDialog, "Metodologia de Cáculo - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarCS.getConsideracoes() == null) {
                facesUtil.addErrorMessage(idDialog, "Considerações - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarCS.getPlanilhaCalculo() == null) {
                facesUtil.addErrorMessage(idDialog, "Planilha de Cálculo - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarCS.getVazaoReferencia() == null) {
                facesUtil.addErrorMessage(idDialog, "Vazão de Referência (Q95) - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarCS.getComprometimentoIndividual() == null) {
                facesUtil.addErrorMessage(idDialog, "Comprometimento Individual (%) - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarCS.getComprometimentoColetivoQuantitativo() == null) {
                facesUtil.addErrorMessage(idDialog, "Comprometimento Coletivo (%) - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarCS.getVazaoRemanescente() == null) {
                facesUtil.addErrorMessage(idDialog, "Vazão Remanescente (Qrem) - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarCS.getVazaoIndisponivel() == null) {
                facesUtil.addErrorMessage(idDialog, "Vazão Indisponível total (L/s) - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarCS.getComprometimentoColetivoQuantitativo() == null) {
                facesUtil.addErrorMessage(idDialog, "Índice Quantitativo (%) - Preenchimento Obrigatório");
                return;
            }

            memoriaReprovarCS.setVazaoRequerida(memoriaCalculoCaptacaoSuperficialMap.get(declaracaoUso).getVazaoRequerida());
            memoriaReprovarCS.setSomaVazaoIndisponivelMontante(memoriaReprovarCS.getVazaoIndisponivel());
            mccs.setMemoriaCalculoManual(memoriaReprovarCS);
            mccs.setMemoriaCalculoReprovada(true);

            mccs = analiseOutorgaBO.saveMemoriaCalculoCaptacaoSuperficial(mccs, this.model, security.getLoggedIn(), declaracaoUso, false);
            this.memoriaCalculoCaptacaoSuperficialMap.put(declaracaoUso, mccs);
            RequestContext.getCurrentInstance().update("panelDHCS" + declaracaoUso.getNumero());
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
            return;
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao reprovar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            return;
        }
    }

    public void saveReprovarDHBarramento(DeclaracaoUso declaracaoUso) {
        try {
            MemoriaCalculoBarramento mcb = this.memoriaCalculoBarramentoMap.get(declaracaoUso);
            String idDialog = "reprovar-barramento-" + declaracaoUso.getNumero();

            if (memoriaReprovarBarramento.getMetodologiaCalculo() == null) {
                facesUtil.addErrorMessage(idDialog, "Metodologia de Cáculo - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarBarramento.getConsideracoes() == null) {
                facesUtil.addErrorMessage(idDialog, "Considerações - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarBarramento.getPlanilhaCalculo() == null) {
                facesUtil.addErrorMessage(idDialog, "Planilha de Cálculo - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarBarramento.getAreaDrenagem() == null) {
                facesUtil.addErrorMessage(idDialog, "Área de Drenagem (Km2) - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarBarramento.getVazaoMediaLongoPeriodoPonto() == null) {
                facesUtil.addErrorMessage(idDialog, "Vazão média de longo período no ponto(qMLP) - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarBarramento.getVazaoMediaLongoPeriodo() == null) {
                facesUtil.addErrorMessage(idDialog, "Vazao média de longo período (QMLP) - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarBarramento.getVazaoReferenciaNoPonto() == null) {
                facesUtil.addErrorMessage(idDialog, "Valor de referência no ponto (q95) - Preenchimento Obrigatório");
                return;
            }

            if (memoriaReprovarBarramento.getVazaoReferencia() == null) {
                facesUtil.addErrorMessage(idDialog, "Vazão de Referência (Q95) - Preenchimento Obrigatório");
                return;
            }

            memoriaReprovarBarramento.setVazaoTrechoReduzido(mcb.getVazaoTrechoReduzido());
            memoriaReprovarBarramento.setVazaoDefluenteMedia(mcb.getVazaoDefluenteMedia());

            mcb.setMemoriaCalculoManual(memoriaReprovarBarramento);
            mcb.setMemoriaCalculoReprovada(true);

            mcb = analiseOutorgaBO.saveMemoriaCalculoBarramento(mcb, this.model, security.getLoggedIn(), declaracaoUso,false);
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
            return;
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao reprovar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            return;
        }
    }

    public void saveReprovarLancamento(DeclaracaoUso declaracaoUso) {
        MemoriaCalculoLancamento mcl = this.memoriaCalculoLancamentoMap.get(declaracaoUso);
        String idDialog = "reprovar-lancamento-" + declaracaoUso.getNumero();

        if (memoriaReprovarLancamento.getMetodologiaCalculo() == null) {
            facesUtil.addErrorMessage(idDialog, "Metodologia de Cáculo - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getConsideracoes() == null) {
            facesUtil.addErrorMessage(idDialog, "Considerações - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getPlanilhaCalculo() == null) {
            facesUtil.addErrorMessage(idDialog, "Planilha de Cálculo - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getVazaoReferencia() == null) {
            facesUtil.addErrorMessage(idDialog, "Vazão de Referência (Q95) - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getCnat() == null) {
            facesUtil.addErrorMessage(idDialog, "Cnat (mg/L) - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getCeperm() == null) {
            facesUtil.addErrorMessage(idDialog, "Cperm - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getVazaoDiluicaoDBO() == null) {
            facesUtil.addErrorMessage(idDialog, "Vazão de Diluição (DBO) - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getVazaoDiluicaoTemperatura() == null) {
            facesUtil.addErrorMessage(idDialog, "Vazão de Diluição (Temperatura) - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getComprometimentoIndividual() == null) {
            facesUtil.addErrorMessage(idDialog, "Comprometimento Individual (%) - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getVazaoRemanescente() == null) {
            facesUtil.addErrorMessage(idDialog, "Vazão Remanescente (Qrem) - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getVazaoIndisponivel() == null) {
            facesUtil.addErrorMessage(idDialog, "Vazão Indisponível total (L/s) - Preenchimento Obrigatório");
            return;
        }

        if (memoriaReprovarLancamento.getComprometimentoColetivoQuantitativo() == null) {
            facesUtil.addErrorMessage(idDialog, "Índice Quantitativo (%) - Preenchimento Obrigatório");
            return;
        }

        mcl.setMemoriaCalculoManual(memoriaReprovarLancamento);
        mcl.setMemoriaCalculoReprovada(true);
        try {
            mcl = analiseOutorgaBO.saveMemoriaCalculoLancamento(mcl, model, security.getLoggedIn(), declaracaoUso, false);
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
            return;
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao reprovar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            return;
        }

        this.memoriaCalculoLancamentoMap.put(declaracaoUso, mcl);
        RequestContext.getCurrentInstance().update("panelDHL" + declaracaoUso.getNumero());
    }

    public void emitirPortariaOutorga() {
        if (isProcessoTransferido()){
            emitirPortariaOutorgaTransferida();
        } else if (isProcessoRenovacao()) {
            if (("OP").equalsIgnoreCase(model.getTipoProcesso().getSigla())) {
                this.prazoVigencia = this.portariaOutorga.getPrazoVigencia();
            }

            if (this.prazoVigencia == null) {
                facesUtil.addErrorMessage(null, "Prazo de Validade da Outorga (anos) - Preenchimento Obrigatório");
                return;
            } else {
                emitirPortariaOutorgaRenovacao();
            }
        } else {
            emitirPortaria();
        }
        imprimirPortariaOutorga(isPortariaIndeferida());
    }

    private boolean possuiPortariaRevogada() {
        return portariaOutorgaBO.findLastPortariaByOutorgaAndSituacao(model, SituacaoPortariaOutorga.REVOGADA) != null;
    }

    private void emitirPortariaOutorgaRenovacao() {
        this.portariaOutorga = portariaOutorgaBO.snapshotPortariaOutorgaComPrazoVigencia(model, this.prazoVigencia, this.portariaOutorga, security.getLoggedIn());
    }

    private void emitirPortariaOutorgaTransferida() {
        this.portariaOutorga = portariaOutorgaBO.snapshotPortariaOutorga(this.portariaOutorga, security.getLoggedIn());
        this.portariaOutorga.setCodigoSeguranca(null);
        this.portariaOutorga = portariaOutorgaBO.updateEmissaoPortariaOutorga(this.portariaOutorga, security.getLoggedIn());
    }

    private void emitirPortaria() {
        this.portariaOutorga = portariaOutorgaBO.updateEmissaoPortariaOutorga(this.portariaOutorga, security.getLoggedIn());
    }

    public void cancelarPortariaOutorga(PortariaOutorga portariaOutorga) {
        portariaOutorgaBO.cancelarPortariaOutorga(portariaOutorga);
    }

    protected abstract List<String> getEtapas();

    protected abstract List<String> getEtapasValues();

    protected abstract EnumSet<EtapaAnaliseTecnicaOutorga> getEtapasValuesSet();

    protected abstract EtapaAnaliseTecnicaOutorga[] getEtapasValuesArray();

    protected abstract EnumSet<EtapaAnaliseTecnicaOutorga> getEtapasAnaliseTecnicaValuesSet();

    private boolean isPortariaIndeferida() {
        List<AnaliseTecnicaOutorga> listAnaliseTecnicaOutorgas = analiseOutorgaBO.findAnalisesTecnicaByOutorgaAndEtapas(model, getEtapasValuesSet());
        boolean portariaIndeferida = false;
        for (AnaliseTecnicaOutorga analiseTecnicaOutorga : listAnaliseTecnicaOutorgas) {
            if (analiseTecnicaOutorga.getSituacao().equals(SituacaoAnaliseTecnicaOutorga.INDEFERIDA)) {
                portariaIndeferida = true;
            }
        }
        return portariaIndeferida;
    }

    public void imprimirPortariaOutorga(boolean portariaIndeferida) {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = portariaOutorgaBO.geraParametrosPortaria(security.getUserName() ,portariaOutorga, getServeletRequest(), isPortariaIndeferida(), getModel());
            params.put("SERVER_NAME_TRANSPARENCIA", consumerTransparenciaPortariaOutorga.createServerName());
            String report = null;
            if (portariaOutorgaBO.isRelatorioPortaria(getModel())) {
                report = reportUtil.getCaminhoArquivo() + "/" + (portariaIndeferida ? "portariaOutorgaIndeferida.jasper" : "portariaOutorga.jasper");
            } else {
                report = reportUtil.getCaminhoArquivo() + "/" + "desativacaoDePoco.jasper";
            }

            JasperPrint print = JasperFillManager.fillReport(report, params, conn);
            reportUtil.viewRelatorioRtf("application/rtf", print, model.getNumero());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        } catch (JRException e) {
            e.printStackTrace();
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage(null, e.getMessage());
            }
        }
    }

    public void validaRegistroPendencia() {
        List<OficioPendencia> oficios = oficioPendenciaBO.findAllByProcessoAdministrativoAndSituacao(this.model, SituacaoOficioPendencia.RESPONDIDO);
        if (!oficios.isEmpty()) {
            facesUtil.addWarningMessage(null, "Para registrar novas Pendências é necessário encerrar o Ofício em aberto.");
            return;
        }
    }

    public void validaCancelar() {
        if (model == null) {
            facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return;
        }

        if (SituacaoOutorga.CANCELADO.equals(model.getSituacaoOutorga())) {
            facesUtil.addWarningMessage(null, "Esse processo já se encontra com a situação cancelado.");
            return;
        }
    }

    public void registrarNovaPendencia() {
        try {
            if (this.pendencia.getDescricao() == null || this.pendencia.getDescricao() == "") {
                this.facesUtil.addErrorMessage("novaPendencia", "Descrição - Preenchimento Obrigatório.");
                return;
            }

            criarAnaliseTecnicaSeNaoExistir();
            analiseOutorgaBO.saveAnaliseTecnica(analiseTecnica, false, null);
            analiseOutorgaBO.registrarPendenciaAnalise(model, pendencia, analiseTecnica, getTecnico());
            pendencia = new ProcessoAdministrativoPendencia();

        } catch (SGIException e) {
            this.facesUtil.addWarningMessage("novaPendencia", e.getMessage());
            return;
        } catch (Exception e) {
            this.facesUtil.addErrorMessage("novaPendencia", e.getMessage());
            return;
        }
    }

    public void updatePendencia() {
        try {
            this.editarPendencia = false;
            pendenciaAnaliseTecnicaEdit = analiseOutorgaBO.updatePendenciaAnalise(pendenciaAnaliseTecnicaEdit);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void cancelEditPendencia() {
        this.editarPendencia = false;
    }

    public void viewEditPendencia(PendenciaAnaliseTecnicaOutorga pendencia) {
        if (!SituacaoOficioPendencia.ABERTO.equals(pendencia.getPendencia().getOficio().getSituacao())) {
            editarPendencia = false;
            facesUtil.addWarningMessage("dialogVerPendenciaMensagem", "Não é possível editar essa Pendência, pois o Ofício associado a ela possui situação diferente de Aberto.");
            return;
        }

        if (!getTecnico().equals(pendencia.getPendencia().getResponsavelCriacao())) {
            facesUtil.addWarningMessage("dialogVerPendenciaMensagem", "Somente o autor dessa Pendência pode edita-la.");
            return;
        }

        this.editarPendencia = true;
        this.setPendenciaAnaliseTecnicaEdit(pendencia);
    }

    public void registrarModeloDePendencia(ModeloPendencia modeloPendencia) {
        try {
            for (PendenciaAnaliseTecnicaOutorga pendencia : this.listPendenciaAnaliseTecnicas()) {
                if (pendencia.getPendencia().getDescricao().equals(modeloPendencia.getDescricao())) {
                    facesUtil.addErrorMessage("pendenciaModelo", "Esse modelo de pendência já foi adicionado a esse ofício, favor selecionar um outro modelo para adicionar.");
                    return;
                }
            }

            this.pendencia.setDescricao(modeloPendencia.getDescricao());

            criarAnaliseTecnicaSeNaoExistir();
            analiseOutorgaBO.saveAnaliseTecnica(analiseTecnica, false, null);
            analiseOutorgaBO.registrarPendenciaAnalise(model, pendencia, analiseTecnica, getTecnico());
            pendencia = new ProcessoAdministrativoPendencia();

            facesUtil.addInfoMessage("pendenciaModelo", "O modelo foi adicionado com sucesso.");
        } catch (SGIException e) {
            this.facesUtil.addWarningMessage("pendenciaModelo", e.getMessage());
            return;
        } catch (Exception e) {
            e.getMessage();
        }
    }


    public void deletePendenciaAnaliseTecnica(PendenciaAnaliseTecnicaOutorga pendenciaAnaliseTecnica) {
        try {
            OficioPendencia oficioPendencia = pendenciaAnaliseTecnica.getPendencia().getOficio();
            if (oficioPendencia != null && !oficioPendencia.getSituacao().equals(SituacaoOficioPendencia.ABERTO)) {
                facesUtil.addWarningMessage("dialogVerPendenciaMensagem", "Somente é possível remover Pendências que ainda não foram enviadas aos responsáveis pelo Processo de Outorga através de Ofício.");
                return;
            }

            if (!getTecnico().equals(pendenciaAnaliseTecnica.getPendencia().getResponsavelCriacao())) {
                facesUtil.addWarningMessage("dialogVerPendenciaMensagem", "Somente o autor dessa Pendência pode apaga-la.");
                return;
            }

            analiseOutorgaBO.deletePendenciaAnaliseTecnica(pendenciaAnaliseTecnica);
            oficioPendenciaBO.getOrdem(pendenciaAnaliseTecnica.getPendencia().getOficio());

            facesUtil.addInfoMessage("dialogVerPendenciaMensagem", "Operação realizada com sucesso.");
        } catch (SGIException e) {
            facesUtil.addErrorMessage("dialogVerPendenciaMensagem", "Essa pendência não pode ser excluída..");
        }
    }

    public List<PendenciaAnaliseTecnicaOutorga> listPendenciaAnaliseTecnicas() {
        return analiseOutorgaBO.findPendenciasAnaliseTecnica(analiseTecnica);
    }

    public boolean validaDeferimento() {
        List<AnaliseTecnicaOutorga> list = getAnaliseTecnicaOutorgas(model);
        boolean deferido = true;
        for (AnaliseTecnicaOutorga analiseTecnicaOutorga : list) {
            if (analiseTecnicaOutorga.getSituacao().equals(SituacaoAnaliseTecnicaOutorga.INDEFERIDA))
                deferido = false;
        }
        return deferido;
    }

    public abstract String concluirAnaliseDeOutorga();

    public void registrarNovaCondicionante() {
        validacaoUtil.assertRequired(condicionanteEspecifica.getDescricao(), "Descrição - Preenchimento Obrigatório.", "novaCondicionante");

        if (!validacaoUtil.isValid()) {
            return;
        }
        condicionanteEspecifica.setResponsavelCriacao((PessoaFisica) security.getLoggedIn());
        analiseOutorgaBO.saveCondicionanteEspecifica(analiseTecnica, condicionanteEspecifica);
        processoAdministrativoBO.getNumeroCondicionanteEspecifica(model);
        condicionanteEspecifica = new ProcessoAdministrativoCondicionanteEspecifica();
    }

    public void deletarCondicionante(CondicionanteEspecificaAnaliseTecnicaOutorga especificaAnaliseTecnicaOutorga) {
        if (!getTecnico().equals(especificaAnaliseTecnicaOutorga.getProcessoAdministrativoCondicionanteEspecifica().getResponsavelCriacao())) {
            facesUtil.addErrorMessage("dialogVercondicionanteMensagem", "Somente o técnico responsável pela criação da Condicionante pode exclui-la.");
            return;
        }

        analiseOutorgaBO.deletarCondicionante(especificaAnaliseTecnicaOutorga);
        processoAdministrativoBO.getNumeroCondicionanteEspecifica(model);
        condicionanteEspecifica = new ProcessoAdministrativoCondicionanteEspecifica();
        facesUtil.addInfoMessage("dialogVercondicionanteMensagem", "Operação realizada com sucesso.");
    }

    public void resetCondicionante() {
        condicionanteEspecifica = new ProcessoAdministrativoCondicionanteEspecifica();
    }

    public boolean podeConcluirEtapaAtual() throws SGIException, ClassNotFoundException {
        if (getPaginaAtual().equals("analisedoempreendimento")) {
            for (DeclaracaoUso declaracaoUso : getListDeclaracaoUsos()) {
                MemoriaCalculoEmpreendimento mce = getMemoriaCalculoEmpreendimentoMap().get(declaracaoUso);
                if (mce == null || mce.getId() == null) {
                    return false;
                }
            }
            return true;
        } else if (getPaginaAtual().equals("disponibilidadehidrica")) {

            for (DeclaracaoUso declaracaoUso : getListDeclaracaoUsos()) {
                if (declaracaoUso.getTipoPontoInterferencia() == TipoPontoInterferencia.CAPTACAOSUBTERRANEA) {
                    MemoriaCalculoCaptacaoSubterranea mcdh = getMemoriaCalculoDisponibilidadeHidricaMap().get(declaracaoUso);

                    if (mcdh == null || declaracaoUso.getAquiferoSemMunicipio() || mcdh.getAquifero() == null || mcdh.getTipoOcorrenciaAquifero() == null) {
                        return false;
                    }
                } else if (declaracaoUso.getTipoPontoInterferencia() == TipoPontoInterferencia.CAPTACAOSUPERFICIAL) {
                    MemoriaCalculoCaptacaoSuperficial mccs = this.memoriaCalculoCaptacaoSuperficialMap.get(declaracaoUso);

                    if (mccs == null || mccs.getAreaDrenagem() == null || mccs.getVazaoReferenciaNoPonto() == null
                            || mccs.getVazaoReferencia() == null || mccs.getVazaoRequerida() == null || mccs.getVazaoDisponivelIndividual() == null
                            || mccs.getComprometimentoIndividual() == null) {
                        return false;
                    }
                } else if (declaracaoUso.getTipoPontoInterferencia() == TipoPontoInterferencia.BARRAMENTO) {
                    MemoriaCalculoBarramento mcb = this.memoriaCalculoBarramentoMap.get(declaracaoUso);

                    if (mcb == null || mcb.getAreaDrenagem() == null || mcb.getVazaoReferenciaNoPonto() == null
                            || mcb.getVazaoReferencia() == null || mcb.getVazaoMediaLongoPeriodo() == null || mcb.getVazaoMediaLongoPeriodoPonto() == null
                            || mcb.getVazaoDefluenteMedia() == null) {
                        return false;
                    }
                }
            }
            return true;
        }
        return true;
    }

    public void validaDeferimentoDisponibilidadeHidrica() {
        if (this.etapaAtualAnalise.equals(EtapaAnaliseTecnicaOutorga.DISPONIBILIDADE_HIDRICA) && getVazaoInsuficiente()) {
            this.etapaDeferida = false;
        } else {
            this.etapaDeferida = null;
        }
    }

    public void salvarMemoriaCalculoDisponibilidadeHidricas() {
        try {
            for (DeclaracaoUso declaracaoUso : getListDeclaracaoUsos()) {
                if (declaracaoUso.getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
                    MemoriaCalculoCaptacaoSubterranea mcdh = this.memoriaCalculoDisponibilidadeHidricaMap.get(declaracaoUso);
                    mcdh.setTecnico((PessoaFisica) pessoaLoggedIn);
                    mcdh = (MemoriaCalculoCaptacaoSubterranea) analiseOutorgaBO.saveMemoriaCalculoDisponibilidadeHidrica(this.model, declaracaoUso, mcdh);
                }
            }
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            return;
        }
    }

    public boolean podeConcluirAnalise() {
        try {
            List<AnaliseTecnicaOutorga> listAnaliseTecnica = analiseOutorgaBO.getListAnaliseTecnicaByOutorga(model);
            if (listAnaliseTecnica != null
                    && ObjectUtil.containsValue(listAnaliseTecnica, "concluida", false)
                    && !((AnaliseTecnicaOutorga) ObjectUtil.getObjectFromValue(listAnaliseTecnica, "concluida", false)).getEtapa().equals(EtapaAnaliseTecnicaOutorga.CONCLUSAO)) {
                return false;
            } else if (listAnaliseTecnica == null || listAnaliseTecnica.isEmpty() || existeEtapaNaoConcluida()) {
                return false;
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return false;
        }
        return true;
    }

    private boolean existeEtapaNaoConcluida() {
        List<AnaliseTecnicaOutorga> listAnaliseTecnicaOutorgas = analiseOutorgaBO.findAnalisesTecnicaByOutorgaAndEtapas(model, getEtapasValuesSet());


        if (listAnaliseTecnicaOutorgas != null && (listAnaliseTecnicaOutorgas.size() < (getEtapasValuesArray().length - 1))) {
            return true;
        } else {
            for (AnaliseTecnicaOutorga analiseTecnicaOutorga : listAnaliseTecnicaOutorgas) {
                if (!analiseTecnicaOutorga.getEtapa().equals(EtapaAnaliseTecnicaOutorga.CONCLUSAO) && !analiseTecnicaOutorga.getConcluida()) {
                    return true;
                }
            }
        }

        return false;
    }

    public List<ModeloPendencia> getListModeloPendenciaOutorga() {
        try {
            return modeloPendenciaBO.findAllByCategoria(CategoriaProcessoAdministrativo.OUTORGA);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void uploadMemoriaCalculo(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            String numero = (String) event.getComponent().getAttributes().get("uploadAttribute");
            if ((declaracaoUsoAtual == null) || (declaracaoUsoAtual.getNumero() != numero)) {
                declaracaoUsoAtual = declaracaoUsoBO.findDeclaracaoUsoByNumero(numero).get(0);
            }
            if (this.memoriaCalculoEmpreendimentoMap.get(declaracaoUsoAtual) != null) {
                String path = this.memoriaCalculoEmpreendimentoMap.get(declaracaoUsoAtual).getPlanilha();
                if (path != null) {
                    path = uploadMB.doUploadWithReplace(event, path);
                } else {
                    path = uploadMB.doUpload(event);
                }
                this.memoriaCalculoEmpreendimentoMap.get(declaracaoUsoAtual).setPlanilha(path);
            }
        }
    }

    public void uploadArquivoAreaDrenagem(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            String numero = (String) event.getComponent().getAttributes().get("uploadAttribute");

            declaracaoUsoAtual = analiseOutorgaBO.getDeclaracaoUsoByProcessoVinculado(numero, model);

            switch (declaracaoUsoAtual.getTipoPontoInterferencia()) {
                case CAPTACAOSUPERFICIAL:
                    if (this.memoriaCalculoCaptacaoSuperficialMap.get(declaracaoUsoAtual) != null) {
                        String path = this.memoriaCalculoCaptacaoSuperficialMap.get(declaracaoUsoAtual).getArquivoAreaDrenagem();
                        if (path != null) {
                            path = uploadMB.doUploadWithReplace(event, path);
                        } else {
                            path = uploadMB.doUpload(event);
                        }
                        this.memoriaCalculoCaptacaoSuperficialMap.get(declaracaoUsoAtual).setArquivoAreaDrenagem(path);
                    }
                    break;

                case BARRAMENTO:
                    if (this.memoriaCalculoBarramentoMap.get(declaracaoUsoAtual) != null) {
                        String path = this.memoriaCalculoBarramentoMap.get(declaracaoUsoAtual).getArquivoAreaDrenagem();
                        if (path != null) {
                            path = uploadMB.doUploadWithReplace(event, path);
                        } else {
                            path = uploadMB.doUpload(event);
                        }
                        this.memoriaCalculoBarramentoMap.get(declaracaoUsoAtual).setArquivoAreaDrenagem(path);
                    }
                    break;
                case LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES:
                    if (this.memoriaCalculoLancamentoMap.get(declaracaoUsoAtual) != null) {
                        String path = this.memoriaCalculoLancamentoMap.get(declaracaoUsoAtual).getArquivoAreaDrenagem();
                        if (path != null) {
                            path = uploadMB.doUploadWithReplace(event, path);
                        } else {
                            path = uploadMB.doUpload(event);
                        }
                        this.memoriaCalculoLancamentoMap.get(declaracaoUsoAtual).setArquivoAreaDrenagem(path);
                    }
                    break;
                default:
                    break;
            }
        }
    }

    public void uploadPlanilhaCalculoCaptacaoSuperficial(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            String path = this.memoriaReprovarCS.getPlanilhaCalculo();
            if (path != null) {
                path = uploadMB.doUploadWithReplace(event, path);
            } else {
                path = uploadMB.doUpload(event);
            }

            this.memoriaReprovarCS.setPlanilhaCalculo(path);
        }
    }

    public void uploadPlanilhaCalculoBarramento(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            String path = this.memoriaReprovarBarramento.getPlanilhaCalculo();
            if (path != null) {
                path = uploadMB.doUploadWithReplace(event, path);
            } else {
                path = uploadMB.doUpload(event);
            }

            this.memoriaReprovarBarramento.setPlanilhaCalculo(path);
        }
    }

    public void uploadPlanilhaCalculoLancamento(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            String path = this.memoriaReprovarLancamento.getPlanilhaCalculo();
            if (path != null) {
                path = uploadMB.doUploadWithReplace(event, path);
            } else {
                path = uploadMB.doUpload(event);
            }

            this.memoriaReprovarLancamento.setPlanilhaCalculo(path);
        }
    }

    public boolean validarAnexarPortariaDigitalizada() {
        if (getTramitacao().getEtapa() != null &&
                "Entrega".equals(model.getTramitacaoAtual().getEtapa().getNome()) &&
                ("Deferido".equals(getTramitacao().getEtapa().getNome()) ||
                 "Indeferido".equals(getTramitacao().getEtapa().getNome()))) {
            return true;
        } else {
            return false;
        }
    }

    public PortariaOutorga getPortariaEmitida() {
        return getPortariaEmitida(model);
    }

    public PortariaOutorga getPortariaEmitida(Outorga outorga) {
        return portariaOutorgaBO.findBySituacaoAndProcessoOutorga(outorga, SituacaoPortariaOutorga.EMITIDA);
    }

    public String getArquivoPortariaDigitalizada() {
        PortariaOutorga portariaEmitida = getPortariaEmitida();
        if (portariaEmitida != null && portariaEmitida.getArquivo() != null) {
            return portariaEmitida.getArquivo();
        }
        return null;
    }

    public void uploadPortariaAssinadaDigitalizada(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            PortariaOutorga portariaEmitida = getPortariaEmitida();
            uploadPortariaAssinadaDigitalizada(event, portariaEmitida);
        }
    }

    public void uploadPortariaAssinadaDigitalizada(FileUploadEvent event, PortariaOutorga portariaEmitida) {
        if (portariaEmitida == null) {
            throw new SGIWarnException("Não foi possível encontrar Portaria de Outorga em situação  \"Emitida\" neste Processo, favor verificar!");
        }

        String path = portariaEmitida.getArquivo();
        if (path != null) {
            path = uploadMB.doUploadWithReplace(event, path);
        } else {
            path = uploadMB.doUpload(event);
        }

        portariaEmitida.setArquivo(path);
        portariaOutorgaBO.save(portariaEmitida);
    }

    public boolean podeAlterarMemoriaCalculo() {
        if (pessoaLoggedIn.equals(this.memoriaCalculoEmpreendimentoMap.get(declaracaoUsoAtual).getTecnico())) {
            return true;
        }
        return !getAnaliseTecnica().getConcluida();
    }

    public void salvarMemoriaCalculo() {
        MemoriaCalculoEmpreendimento mce = this.memoriaCalculoEmpreendimentoMap.get(declaracaoUsoAtual);
        isEditMemoriaCalculo.put(declaracaoUsoAtual, false);
        mce.setOutorga(this.model);
        mce.setDeclaracaoUso(declaracaoUsoAtual);
        mce.setTecnico((PessoaFisica) pessoaLoggedIn);
        mce = memoriaCalculoEmpreendimentoBO.save(mce);
        this.memoriaCalculoEmpreendimentoMap.put(declaracaoUsoAtual, mce);

    }

    public boolean possuiJustificativaDeferimentoTelaDetalhes() {
        AnaliseTecnicaOutorga analiseTecnicaOutourga = analiseOutorgaBO.findJustificativaDeferimentoByNumero(model);
        if (analiseTecnicaOutourga != null) {
            if(SituacaoAnaliseTecnicaOutorga.DEFERIDA.equals(analiseTecnicaOutourga.getSituacao())) {
                if (analiseTecnicaOutourga.getJustificativaDeferimento() != null &&
                        !analiseTecnicaOutourga.getJustificativaDeferimento().equals("")) {
                    justificativaDeferimentoTelaDetalhes = analiseTecnicaOutourga.getJustificativaDeferimento();
                    return true;
                }
            }
        }

        return false;
    }

    public boolean isIndiceFinal() {
        return indice == paginas.size() - 1;
    }

    public int getIndice() {
        return indice;
    }

    public void setIndice(int indice) {
        this.indice = indice;
        criarAnaliseTecnicaSeNaoExistir();
    }

    private void criarAnaliseTecnicaSeNaoExistir() {
        criarEtapaAnaliseTecnica(indice);
        setAnaliseTecnica(analiseOutorgaBO.criarAnaliseTecnicaSeNaoExistir(model, etapaAtualAnalise, indice));

        if (indice == EtapaAnaliseTecnicaOutorga.ANALISE_DO_EMPREENDIMENTO.ordinal()) {
            populaMapMemoriaCalculoEmpreendimento();
        }
    }

    protected abstract void criarEtapaAnaliseTecnica(int indice);

    public List<String> getListBreadCrumb() {
        populaBreadCrumb();
        if (indice == 0) {
            return Arrays.asList("Documentação");
        }

        if (indice >= (breadCrumb.size() - 1)) {
            return breadCrumb.subList(0, breadCrumb.size());
        }

        return breadCrumb.subList(0, indice + 1);
    }

    public int getIndiceDaPagina(String pagina) {
        return paginas.indexOf(pagina);
    }

    public void setPaginaAtual(int index) {
        indice = index;
        criarEtapaAnaliseTecnica(index);
        analiseTecnica.setEtapa(etapaAtualAnalise);
        criarAnaliseTecnicaSeNaoExistir();
    }

    public void setPosse(String posse) {
        this.posse = posse;
    }

    public List<String> getPaginas() {
        populaListaDePaginas();
        return paginas;
    }

    public void setPaginas(List<String> paginas) {
        this.paginas = paginas;
    }

    public List<String> getBreadCrumb() {
        return breadCrumb;
    }

    public void setBreadCrumb(List<String> breadCrumb) {
        this.breadCrumb = breadCrumb;
    }

    public ProcessoAdministrativoParticipe getResponsavelTecnico() {
        return responsavelTecnico;
    }

    public void setResponsavelTecnico(
            ProcessoAdministrativoParticipe responsavelTecnico) {
        this.responsavelTecnico = responsavelTecnico;
    }

    public List<ProcessoAdministrativoParticipe> getListParticipantes() {
        return listParticipantes;
    }

    public void setListParticipantes(
            List<ProcessoAdministrativoParticipe> listParticipantes) {
        this.listParticipantes = listParticipantes;
    }

    public Boleto getBoleto() {
        return boleto;
    }

    public void setBoleto(Boleto boleto) {
        this.boleto = boleto;
    }

    public String getPosse() {
        return posse;
    }

    public PessoaFisica getTecnico() {
        return (PessoaFisica) security.getLoggedIn();
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public ProcessoAdministrativoPendencia getPendencia() {
        return pendencia;
    }

    public void setPendencia(ProcessoAdministrativoPendencia pendencia) {
        this.pendencia = pendencia;
    }


    public void validaAssumirProcesso() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }
/*
			Iterator<Outorga> it = lazyListVisao.iterator();
			while (it.hasNext()) {
				if(DateUtil.compare(it.next().getDataFormacao(), this.model.getDataFormacao()) < 0) {
					facesUtil.addWarningMessage(null, "Só é possível assumir o primeiro Processo da fila.");
					return;
				}
			}*/

            analiseOutorgaBO.validaAssumir(this.model, getTecnico());
        } catch (SGIException e) {
            facesUtil.addWarningMessage(null, e.getMessage());
        }
    }

    public void assumirProcesso() {
        try {
            analiseOutorgaBO.assumir(this.model, getTecnico());
            facesUtil.addInfoMessage(null, "O processo foi assumido com sucesso e pode ser acessado na visão Minha Pauta.");
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public String validaReterProcesso() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }

            analiseOutorgaBO.validaReter(this.model, getTecnico());
            tramitacao = new Tramitacao();
            return "reter?faces-redirect=true";
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    public String reterProcesso() {
        try {
            validacaoUtil.assertRequired(this.tramitacao.getComentario(), "Texto - Preenchimento Obrigatório.");
            validacaoUtil.assertRequired(this.tramitacao.getPublico(), "Deseja exibir o seu Parecer para os Partícipes do Processo? - Preenchimento Obrigatório.");
            if (!validacaoUtil.isValid()) {
                return null;
            }
            analiseOutorgaBO.reter(this.tramitacao, this.model, getTecnico());
            return viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    public String validaTramitarProcesso() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }
            analiseOutorgaBO.validaTramitar(this.model, getTecnico());
            tramitacao = new Tramitacao();
            return "tramitar?faces-redirect=true";
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    protected abstract String tramitarProcesso();

    protected boolean vencerProcessoPreRequisito(Outorga model){
        PortariaOutorga portariaOutorgaProcessoRenovado = portariaOutorgaBO.findLastPortariaByOutorgaAndSituacao(model.getProcessoOutorgaRenovacao(), SituacaoPortariaOutorga.EMITIDA);

        if(portariaOutorgaProcessoRenovado != null && portariaOutorgaProcessoRenovado.getDataValidade().before(new Date())){
            portariaOutorgaProcessoRenovado.setSituacao(SituacaoPortariaOutorga.VENCIDA);
            model.getProcessoOutorgaRenovacao().setSituacaoOutorga(SituacaoOutorga.VENCIDA);
            if(CollectionUtils.isNotEmpty(model.
                    getProcessoOutorgaRenovacao().getOutorgaDeclaracoesUso())){
                for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : model.
                        getProcessoOutorgaRenovacao().getOutorgaDeclaracoesUso()){
                    processoOutorgaDeclaracaoUso.getDeclaracaoUso().setSituacao(SituacaoDeclaracaoUso.CANCELADA);
                    declaracaoUsoBO.save(processoOutorgaDeclaracaoUso.getDeclaracaoUso());
                }
            }
            portariaOutorgaBO.save(portariaOutorgaProcessoRenovado);
            processoOutorgaBO.save(model.getProcessoOutorgaRenovacao());
            return true;
        }
        return false;
    }

    protected boolean validaVoltarProcessoTransferidoParaValidacaoGerencial() {
        boolean transferenciaVoltouParaValidacaoGerencial;
        if (transferenciaVoltouParaValidacaoGerencial = model.getProcessoOutorgaTransferido() != null
                && tramitacao.getAntecessora() != null && "Validação Gerencial".equals(tramitacao.getAntecessora().getEtapa().getNome())
                && "Deferido".equals(tramitacao.getEtapa().getNome())) {
            analiseOutorgaBO.concluirAnaliseProcessoTransferido(model, security.getLoggedIn());
        }
        return transferenciaVoltouParaValidacaoGerencial;
    }

    protected boolean validaVoltarProcessoRenovadoParaValidacaoGerencial() {
        boolean renovacaoVoltouParaValidacaoGerencial;
        if (renovacaoVoltouParaValidacaoGerencial = model.getProcessoOutorgaRenovacao() != null
                && SituacaoOutorga.DEFERIDO.equals(model.getSituacaoOutorga())
                && "Deferido".equals(tramitacao.getEtapa().getNome())) {
            analiseOutorgaBO.concluirAnaliseProcessoRenovado(model, security.getLoggedIn());
        }
        return renovacaoVoltouParaValidacaoGerencial;
    }

    protected void validarSaldoAquiferoEntrega() throws Exception {
        if (model.getProcessoOutorgaPreventiva() != null) {
            if ("Assinatura".equals(tramitacao.getAntecessora().getEtapa().getNome()) && "Entrega".equals(tramitacao.getEtapa().getNome())) {
                if (memoriaCalculoDisponibilidadeHidricaMap == null || memoriaCalculoDisponibilidadeHidricaMap.isEmpty())
                    this.populaMapMemoriaCalculoDisponibilidadeHidrica();
                analiseOutorgaBO.validarSaldoAquifero(model, memoriaCalculoDisponibilidadeHidricaMap);
            }
        }
    }

    public String validaViewFormarProcesso() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }

            if (!this.model.getSituacaoPagamentoProcesso().equals(SituacaoPagamentoProcesso.ISENTO) && !this.model.getSituacaoPagamentoProcesso().equals(SituacaoPagamentoProcesso.PAGO)) {
                facesUtil.addWarningMessage(null, "O Processo de Outorga que ainda não tenha seu boleto com situação igual a pago, não pode ser formado.");
                return null;
            }

            analiseOutorgaBO.validaFormar(this.model);
            tramitacao = new Tramitacao();
            setorSelected = new CentroInformacao();
            this.populaMapPessoaProcessoDocumento();
            carregaDocumentosProcesso(listDocumentosComplementares);
            this.mapPapDocumento.clear();
            setupMapParticipesDocumento();
            carregaDocumentosExigidosProcessoRenovacao();


            return getDefaultPackage() + "formar?faces-redirect=true";
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    public void validaFormarProcesso() {
        try {
            for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
                if (!pad.getSituacao().equals(SituacaoProcessoAdministrativoDocumento.ACEITO)) {
                    facesUtil.addWarningMessage(null, "Somente é possível formalizar o Processo quando todos os seus Documentos forem aceitos");
                    return;
                }
            }

            for (ProcessoAdministrativoParticipe key : this.mapPapDocumento.keySet()) {
                for (ProcessoAdministrativoDocumento pad : this.mapPapDocumento.get(key)) {
                    if (!pad.getSituacao().equals(SituacaoProcessoAdministrativoDocumento.ACEITO)) {
                        facesUtil.addWarningMessage(null, "Somente é possível formalizar o Processo quando todos os seus Documentos forem aceitos");
                        return;
                    }
                }
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return;
        }
    }

    public void setupInformacoesAnalise() {
        carregaDocumentosExigidosProcessoRenovacao();

        for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
            pad.setTecnicoResponsavelAnalise((PessoaFisica) security.getLoggedIn());
            pad.setDataAnalise(new Date());
        }

        for (ProcessoAdministrativoParticipe key : this.mapPapDocumento.keySet()) {
            for (ProcessoAdministrativoDocumento pad : this.mapPapDocumento.get(key)) {
                pad.setTecnicoResponsavelAnalise((PessoaFisica) security.getLoggedIn());
                pad.setDataAnalise(new Date());
                pad.setPessoa(key.getPessoa());
            }
        }
    }

    public void formarProcesso() {
        try {
            setupInformacoesAnalise();
            analiseOutorgaBO.formar(this.model, setorSelected, getTecnico(), getEtapa(),
                    this.listProcessoAdministrativoDocumento, this.mapPapDocumento);
            FacesUtil.getNavigationHandler().performNavigation(viewDefaultRedirect());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return;
        }
    }

    public String recusarFormarProcesso() {
        try {
            validacaoUtil.assertRequired(this.motivoRecusaFormar, "Motivo da Recusa - Preenchimento Obrigatório");
            if (!validacaoUtil.isValid()) {
                return null;
            }
            analiseOutorgaBO.recusarFormar(this.model, motivoRecusaFormar, getTecnico());
            return viewDefaultRedirect();
        } catch(FalhaEnvioEmailException e){
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
            return viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    public void setupMapParticipesDocumento() {
        listParticipantes = processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model);

        List<Pessoa> listPessoasDistinct = new ArrayList<Pessoa>();

        for (ProcessoAdministrativoParticipe pap : listParticipantes) {
            if (!listPessoasDistinct.contains(pap.getPessoa())) {
                listPessoasDistinct.add(pap.getPessoa());
                mapPapDocumento.put(pap, geraProcessoAdministrativoDocumentoByPessoa(pap.getPessoa()));
            }
        }
    }

    public List<ProcessoAdministrativoDocumento> geraProcessoAdministrativoDocumentoByPessoa(Pessoa pessoa) {
        List<ProcessoAdministrativoDocumento> documentos = new ArrayList<ProcessoAdministrativoDocumento>();

        for (ProcessoAdministrativoDocumento documento : listProcessoAdministrativoDocumento) {
            if (documento.getPessoa() != null && documento.getPessoa().equals(pessoa)) {
                documentos.add(documento);
            }
        }

        return documentos;
    }

    public String viewReceberAR() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }
            if (!model.getSituacaoOutorga().equals(SituacaoOutorga.CANCELADO)) {
                oficioPendenciaSelecionado = oficioPendenciaBO.findOneByProcessoAdministrativoAndSituacao(this.model, SituacaoOficioPendencia.ENVIADO);
                if (oficioPendenciaSelecionado == null) {
                    facesUtil.addWarningMessage(null, "Não é possível identificar o recebimento de AR de um Ofício que não foi enviado para os Partícipes.");
                    return null;
                }
                if (!oficioPendenciaSelecionado.getSituacao().equals(SituacaoOficioPendencia.ENVIADO)) {
                    facesUtil.addWarningMessage(null, "Não é possível identificar o recebimento de AR de um Ofício que não foi enviado para os Partícipes.");
                    return null;
                }
            }
            return "receberar?faces-redirect=true";
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    public String receberAR() {
        try {
            if (model.getSituacaoOutorga().equals(SituacaoOutorga.PENDENTE)) {
                validacaoUtil.assertRequired(oficioPendenciaSelecionado.getNumeroCorreio(), "Número do objeto - Preenchimento Obrigatório");
                validacaoUtil.assertRequired(oficioPendenciaSelecionado.getDataRecebimentoAR(), "Data de recebimento - Preenchimento Obrigatório");
                validacaoUtil.assertRequired(oficioPendenciaSelecionado.getArquivoARDigitalizado(), "AR Digitalizado - Preenchimento Obrigatório");
                if (!validacaoUtil.isValid()) {
                    return null;
                }
                analiseOutorgaBO.receberAR(oficioPendenciaSelecionado, getTecnico());
            } else if (model.getSituacaoOutorga().equals(SituacaoOutorga.CANCELADO)) {
                validacaoUtil.assertRequired(model.getNumeroCorreio(), "Número do objeto - Preenchimento Obrigatório");
                validacaoUtil.assertRequired(model.getDataRecebimentoAR(), "Data de recebimento - Preenchimento Obrigatório");
                validacaoUtil.assertRequired(model.getArquivoARDigitalizado(), "AR Digitalizado - Preenchimento Obrigatório");
                if (!validacaoUtil.isValid()) {
                    return null;
                }
                model.setResponsavelAR(getTecnico());
                model.setDataConfirmacaoCancelamento(new Date());
                model = analiseOutorgaBO.save(model);
            }

            FacesUtil.getFlash().setKeepMessages(true);

            facesUtil.addInfoMessage(null, "Operação realizada com sucesso");

            return super.viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao salvar as informações.");
            return null;
        }
    }

    public List<String> getArquivosProcessosAdministrativos() {
        List<String> arquivos = new ArrayList<>();
        for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
            arquivos.add(pad.getArquivo());
        }

        for (ProcessoAdministrativoParticipe key : this.mapPapDocumento.keySet()) {
            for (ProcessoAdministrativoDocumento pad : this.mapPapDocumento.get(key)) {
                arquivos.add(pad.getArquivo());
            }
        }

        return arquivos;
    }

    public List<ProcessoAdministrativoDocumento> getArquivosFromGaleriaFormar() {
        List<ProcessoAdministrativoDocumento> arquivos = new ArrayList<ProcessoAdministrativoDocumento>();
        for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
            arquivos.add(pad);
        }

        return arquivos;
    }

    public List<ProcessoAdministrativoDocumento> getArquivosEtapaDocumentacao() {
        List<ProcessoAdministrativoDocumento> arquivos = processoAdministrativoDocumentoBO
                .findAllByProcessoAdministrativo(this.model,
                        new DefaultSorting(), new DefaultPaging());

        return arquivos;
    }

    public void onTabChange(TabChangeEvent event) {
        String numero = event.getTab().getTitle().substring(0, 10);
        String id = event.getTab().getTitletip();
        if (id != null) {
            declaracaoUsoAtual = declaracaoUsoBO.findById(DeclaracaoUso.class, Integer.parseInt(id));
        } else {
            declaracaoUsoAtual = declaracaoUsoBO.findDeclaracaoUsoByNumero(numero).get(0);
        }
    }

    public void onTabClose(TabCloseEvent event) {
        //FacesMessage msg = new FacesMessage("Tab Closed", "Closed tab: " + event.getTab().getTitle());
        //FacesContext.getCurrentInstance().addMessage(null, msg);
    }

    public List<CentroInformacao> getSetores() {
        return etapaBO.getCentroInformacoes(getEtapa());
    }

    public Etapa getEtapa() {
        Map<String, Object> filters = new HashMap<>();
        filters.put("fluxo", model.getTipoProcesso().getFluxo());
        filters.put("tipo", TipoEtapa.PRE_PROCESSO);
        return processoAdministrativoBO.getEtapaByFluxoAndTipo(filters);
    }

    public void aceitarDocumento(ProcessoAdministrativoDocumento documento) {
        documento.setSituacao(SituacaoProcessoAdministrativoDocumento.ACEITO);
        processoAdministrativoDocumentoBO.save(documento);
    }

    public void recusarDocumento(ProcessoAdministrativoDocumento documento) {
        documento.setSituacao(SituacaoProcessoAdministrativoDocumento.RECUSADO);
        processoAdministrativoDocumentoBO.save(documento);
    }

    public void aceitarTodosDocumentos() {
        for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
            pad.setSituacao(SituacaoProcessoAdministrativoDocumento.ACEITO);
        }

        for (ProcessoAdministrativoParticipe key : this.mapPapDocumento.keySet()) {
            for (ProcessoAdministrativoDocumento pad : this.mapPapDocumento.get(key)) {
                pad.setSituacao(SituacaoProcessoAdministrativoDocumento.ACEITO);
            }
        }
    }

    public void recusarTodosDocumentos() {
        for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
            pad.setSituacao(SituacaoProcessoAdministrativoDocumento.RECUSADO);
        }

        for (ProcessoAdministrativoParticipe key : this.mapPapDocumento.keySet()) {
            for (ProcessoAdministrativoDocumento pad : this.mapPapDocumento.get(key)) {
                pad.setSituacao(SituacaoProcessoAdministrativoDocumento.RECUSADO);
            }
        }
    }

    public String getVisaoSelecionada() {
        switch (this.getVisaoAtual()) {
            case MINHA_PAUTA:
                this.visaoAtual = MINHA_PAUTA;
                return "Minha Pauta";

            case PAUTA_GERAL:
                this.visaoAtual = PAUTA_GERAL;
                return "Pauta Geral";

            case PRE_PROCESSO:
                this.visaoAtual = PRE_PROCESSO;
                return "Pré-Processo";

            case PESQUISA:
                this.visaoAtual = PESQUISA;
                return "Pesquisa";

            case PENDENTEAR:
                this.visaoAtual = PENDENTEAR;
                return "Pendente de AR";

            case PENDENTE_RELATORIO:
                this.visaoAtual = PENDENTE_RELATORIO;
                return "Pendente de Relatório Fotográfico";

            default:
                return "---";
        }
    }

    public void atualizaVisaoAtual(Integer visao) {
        this.visaoAtual = visao;
        preferencias.put("visao", visao);

        if (visao == PESQUISA) {
            isSearch = false;
            populaDualListEtapa();
            populaDualListSituacaoOutorga();
            populaDualListMunicipio();
            populaDualListTipoPontoInterferencia();
            populaDualListTipoFinalidadeUso();
            populaDualListSubBacia();
            populaDualListSistemaAquifero();
        }
    }

    @Override
    public void clearFilters() {
        super.clearFilters();
        coordenadaPesquisa = new CoordenadaDMS();

        this.etapaSource = new ArrayList<Etapa>();
        this.etapaTarget = new ArrayList<Etapa>();
        this.etapaDualList = new DualListModel<Etapa>();

        this.situacaoOutorgaSource = new ArrayList<SituacaoOutorga>();
        this.situacaoOutorgaTarget = new ArrayList<SituacaoOutorga>();
        this.situacaoOutorgaDualList = new DualListModel<SituacaoOutorga>();

        this.tipoPontoInterferenciaSource = new ArrayList<TipoPontoInterferencia>();
        this.tipoPontoInterferenciaTarget = new ArrayList<TipoPontoInterferencia>();
        this.tipoPontoInterferenciaDualList = new DualListModel<TipoPontoInterferencia>();

        this.tipoFinalidadeUsoSource = new ArrayList<TipoFinalidadeUso>();
        this.tipoFinalidadeUsoTarget = new ArrayList<TipoFinalidadeUso>();
        this.tipoFinalidadeUsoDualList = new DualListModel<TipoFinalidadeUso>();

        this.municipioSource = new ArrayList<Municipio>();
        this.municipioTarget = new ArrayList<Municipio>();
        this.municipioDualList = new DualListModel<Municipio>();

        this.subBaciaSource = new ArrayList<CorpoDagua>();
        this.subBaciaTarget = new ArrayList<CorpoDagua>();
        this.subBaciaDualList = new DualListModel<CorpoDagua>();

        this.sistemaAquiferoSource = new ArrayList<CorpoDagua>();
        this.sistemaAquiferoTarget = new ArrayList<CorpoDagua>();
        this.sistemaAquiferoDualList = new DualListModel<CorpoDagua>();
        this.possuiPortariaAssinadaDigitalmente = null;
        atualizaVisaoAtual(PESQUISA);
    }


    @SuppressWarnings("unchecked")
    public void populaDualListSituacaoOutorga() {
        try {
            if (this.filters.containsKey("situacaoOutorga")) {
                this.situacaoOutorgaTarget = (ArrayList<SituacaoOutorga>) this.filters.get("situacaoOutorga");
            }
            this.situacaoOutorgaDualList.setTarget(this.situacaoOutorgaTarget);
            this.situacaoOutorgaSource = new ArrayList<SituacaoOutorga>(Arrays.asList(SituacaoOutorga.values()));
            this.situacaoOutorgaSource.removeAll(this.situacaoOutorgaTarget);
            this.situacaoOutorgaDualList.setSource(this.situacaoOutorgaSource);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void populaDualListEtapa() {
        if (this.filters.containsKey("tramitacaoAtual.etapa")) {
            atualizaFilterEtapa();
            this.etapaTarget = (List<Etapa>) this.filters.get("tramitacaoAtual.etapa");
        }
        this.etapaDualList.setTarget(this.etapaTarget);
        this.etapaSource = this.getListEtapas();
        this.etapaSource.removeAll(this.etapaTarget);
        this.etapaDualList.setSource(this.etapaSource);
    }

    @SuppressWarnings("unchecked")
    public void populaDualListMunicipio() {
        if (this.filters.containsKey("imovel.municipio")) {
            this.municipioTarget = (List<Municipio>) this.filters.get("imovel.municipio");
        }
        this.municipioDualList.setTarget(this.municipioTarget);
        this.municipioSource = municipioBO.findAllByEstadoUf("ms");
        this.municipioSource.removeAll(this.municipioTarget);
        this.municipioDualList.setSource(this.municipioSource);
    }

    public List<AnaliseTecnicaOutorga> listaEtapasProcessoOutorga() {
        List<AnaliseTecnicaOutorga> listAnaliseTecnicaOutorgas = analiseOutorgaBO.findAnalisesTecnicaByOutorgaAndEtapas(model, getEtapasAnaliseTecnicaValuesSet());
        return listAnaliseTecnicaOutorgas;

    }

    @SuppressWarnings("unchecked")
    public void populaDualListTipoPontoInterferencia() {
        if (this.filters.containsKey("tipoPontoInterferencia")) {
            this.tipoPontoInterferenciaTarget = (List<TipoPontoInterferencia>) this.filters.get("tipoPontoInterferencia");
        }
        this.tipoPontoInterferenciaDualList.setTarget(this.tipoPontoInterferenciaTarget);
        this.tipoPontoInterferenciaSource = new ArrayList<TipoPontoInterferencia>(Arrays.asList(TipoPontoInterferencia.values()));
        this.tipoPontoInterferenciaSource.removeAll(this.tipoPontoInterferenciaTarget);
        this.tipoPontoInterferenciaDualList.setSource(this.tipoPontoInterferenciaSource);
    }

    @SuppressWarnings("unchecked")
    public void populaDualListTipoFinalidadeUso() {
        if (this.filters.containsKey("tipoFinalidadeUso")) {
            this.tipoFinalidadeUsoTarget = (List<TipoFinalidadeUso>) this.filters.get("tipoFinalidadeUso");
        }
        this.tipoFinalidadeUsoDualList.setTarget(this.tipoFinalidadeUsoTarget);
        this.tipoFinalidadeUsoSource = new ArrayList<TipoFinalidadeUso>(Arrays.asList(TipoFinalidadeUso.values()));
        this.tipoFinalidadeUsoSource.removeAll(this.tipoFinalidadeUsoTarget);
        this.tipoFinalidadeUsoDualList.setSource(this.tipoFinalidadeUsoSource);
    }

    @SuppressWarnings("unchecked")
    public void populaDualListSubBacia() {
        if (this.filters.containsKey("subBacia")) {
            this.subBaciaTarget = (List<CorpoDagua>) this.filters.get("subBacia");
        }
        this.subBaciaDualList.setTarget(this.subBaciaTarget);
        this.subBaciaSource = corpoDaguaBO.findAllSubBacias();
        this.subBaciaSource.removeAll(this.subBaciaTarget);
        this.subBaciaDualList.setSource(this.subBaciaSource);
    }

    @SuppressWarnings("unchecked")
    public void populaDualListSistemaAquifero() {
        if (this.filters.containsKey("sistemaAquifero")) {
            this.sistemaAquiferoTarget = (List<CorpoDagua>) this.filters.get("sistemaAquifero");
        }
        this.sistemaAquiferoDualList.setTarget(this.sistemaAquiferoTarget);
        this.sistemaAquiferoSource = corpoDaguaBO.findAllAquiferos();
        this.sistemaAquiferoSource.removeAll(this.sistemaAquiferoTarget);
        this.sistemaAquiferoDualList.setSource(this.sistemaAquiferoSource);
    }

    private List<Etapa> getListEtapas() {
        List<Fluxo> listFluxos = analiseOutorgaBO.findFluxos();

        Iterator<Fluxo> iterator = listFluxos.iterator();
        while (iterator.hasNext()) {
            Fluxo fluxo = iterator.next();
            if (FLUXO_TRANSFERENCIA.equals(fluxo.getNome())) {
                iterator.remove();
            }
        }

        return etapaBO.findEtapasByFluxos(listFluxos);
    }

    private List<Etapa> getListEtapasTransferencia() {
        List<Fluxo> listFluxos = analiseOutorgaBO.findFluxos();

        Iterator<Fluxo> iterator = listFluxos.iterator();
        while (iterator.hasNext()) {
            Fluxo fluxo = iterator.next();
            if (!FLUXO_TRANSFERENCIA.equals(fluxo.getNome())) {
                iterator.remove();
            }
        }

        return etapaBO.findEtapasByFluxos(listFluxos);
    }

    @Override
    public void loadLazyList() throws Exception {
        lazyList = new BaseLazyDataModel<Outorga>() {

            private static final long serialVersionUID = 1L;

            @SuppressWarnings("deprecation")
            @Override
            public List<Outorga> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filterss) {
                try {
                    datasource = analiseOutorgaBO.findFiltered(Outorga.class, startingAt, maxPerPage, filters, getSortOrder(sortOrder), sortField);
                    if (getRowCount() == 0) {
                        setRowCount(analiseOutorgaBO.getRowCountFiltered(filters, Outorga.class).intValue());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                setPageSize(maxPerPage);

                return datasource;
            }
        };
    }

    public void populaTecnicosCI() {
        listTecnicosCI.clear();
        listTecnicosCI.addAll(tecnicoBO.getAllByCentroInformacao((CentroInformacao) this.filters.get("tramitacaoAtual.centroInformacao")));
    }

    @Override
    public String lazySearch() {
        isSearch = true;

        resetResponsavelAtualPesquisa();

        if (this.possuiPortariaEmitidaLocalizar != null && this.possuiPortariaEmitidaLocalizar) {
            filters.put("tramitacaoAtual.etapa.tipo", TipoEtapa.ARQUIVO_DEFERIDO);
        } else if (this.possuiPortariaEmitidaLocalizar != null && !this.possuiPortariaEmitidaLocalizar) {
            filters.put("tramitacaoAtual.etapa.tipo", TipoEtapa.ARQUIVO_INDEFERIDO);
        }

        if (this.processoFormalizadoLocalizar != null && this.processoFormalizadoLocalizar) {
            filters.put("situacaoProcesso", SituacaoProcesso.ATIVO);
        } else if (this.processoFormalizadoLocalizar != null && !this.processoFormalizadoLocalizar) {
            filters.put("situacaoProcesso", SituacaoProcesso.PRE_PROCESSO);
        }

        if (coordenadaPesquisa.isValid()) {
            filters.put("coordenadaPonto", coordenadaPesquisa);
        }

        if (!this.etapaDualList.getTarget().isEmpty()) {
            filters.put("tramitacaoAtual.etapa", getEtapasTargetSearch());
        }

        if (!this.situacaoOutorgaDualList.getTarget().isEmpty()) {
            filters.put("situacaoOutorga", this.situacaoOutorgaDualList.getTarget());
        } else {
            ArrayList<SituacaoOutorga> situacaoOutorgas = new ArrayList<SituacaoOutorga>(Arrays.asList(SituacaoOutorga.values()));
            situacaoOutorgas.remove(SituacaoOutorga.INCOMPLETO);
            filters.put("situacaoOutorga", situacaoOutorgas);
        }

        if (!this.municipioDualList.getTarget().isEmpty()) {
            filters.put("declaracaoUso.pontoInterferencia.municipioPonto", this.municipioDualList.getTarget());
        }

        if (!this.tipoPontoInterferenciaDualList.getTarget().isEmpty()) {
            filters.put("declaracaoUso.tipoPontoInterferencia", this.tipoPontoInterferenciaDualList.getTarget());
        }

        if (!this.tipoFinalidadeUsoDualList.getTarget().isEmpty()) {
            filters.put("declaracaoUso.tipoFinalidadeUso", this.tipoFinalidadeUsoDualList.getTarget());
        }

        if (!this.subBaciaDualList.getTarget().isEmpty()) {
            filters.put("declaracaoUso.pontoInterferencia.subBacia", this.subBaciaDualList.getTarget());
        }

        if (!this.sistemaAquiferoDualList.getTarget().isEmpty()) {
            filters.put("declaracaoUso.pontoInterferencia.corpoDagua", this.sistemaAquiferoDualList.getTarget());
        }
        if (this.possuiPortariaAssinadaDigitalmente != null) {
            filters.put("possuiPortariaAssinadaDigitalmente", this.possuiPortariaAssinadaDigitalmente.booleanValue());
        }
        return super.lazySearch();
    }

    private void atualizaFilterEtapa() {
        if (!etapaDualList.getTarget().isEmpty()) {
            List<Etapa> etapasFilter = (List<Etapa>) filters.get("tramitacaoAtual.etapa");
            List<Etapa> etapasTransf = getListEtapasTransferencia();
            Iterator<Etapa> iterator = etapasFilter.iterator();
            while (iterator.hasNext()) {
                Etapa etapa = iterator.next();
                if (etapasTransf.contains(etapa)) {
                    iterator.remove();
                }
            }
        }
    }

    private List<Etapa> getEtapasTargetSearch() {
        List<Etapa> etapasTarget = new ArrayList<Etapa>(this.etapaDualList.getTarget());
        Map<String, Etapa> mapEtapasTarget = new HashMap<String, Etapa>();
        for (Etapa etapaTarget : etapasTarget) {
            mapEtapasTarget.put(etapaTarget.getNome(), etapaTarget);
        }
        List<Etapa> etapasTransf = getListEtapasTransferencia();
        for (Etapa etapaTransf : etapasTransf) {
            if (mapEtapasTarget.containsKey(etapaTransf.getNome())) {
                etapasTarget.add(etapaTransf);
            }
        }
        return etapasTarget;
    }

    @Override
    public void lazySearchList() throws Exception {
        if (!filters.isEmpty()) {
            lazyList = new FilteredLazyDataModel<Outorga>(Outorga.class, analiseOutorgaBO, filters) {
                private static final long serialVersionUID = 1L;

                @Override
                public List<Outorga> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filtersNaoUtilizar) {
                    try {
                        datasource = analiseOutorgaBO.findFiltered(clazz, filters, new DefaultSorting().sort(sortField, sortOrder.name()), new DefaultPaging(startingAt, maxPerPage));
                        if(CollectionUtils.isNotEmpty(datasource)){
                            for (Outorga outorga: datasource) {
                                outorga.setTemLicencaAssinada(portariaOutorgaBO.temPortariaAssinadaEmitidaPorOutorga(outorga));
                            }
                        }

                        if (getRowCount() == 0) {
                            setRowCount(bo.getRowCountFiltered(filters, clazz).intValue());
                        }

                        setPageSize(maxPerPage);

                    } catch (ClassNotFoundException e) {
                        throw new SGIErrorException("Erro ao executar a consulta. O tipo informado não foi encontrado.");
                    }

                    return datasource;
                }
            };
        }
    }

    public void populaMapPessoaProcessoDocumento() {
        List<Pessoa> participesProcesso = processoAdministrativoBO.getPessoas(model);
        mapPessoaProcessoDocumento.clear();
        for (Pessoa pessoa : participesProcesso) {
            List<ProcessoAdministrativoDocumento> listDocumentos = processoAdministrativoDocumentoBO.findAllByProcessoAndPessoa(model, pessoa);
            if (listDocumentos != null && !listDocumentos.isEmpty()) {
                mapPessoaProcessoDocumento.put(pessoa, listDocumentos);
            }
        }
    }

    public void populaMapPessoaProcessoDocumentoProcessoRenovacao() {
        mapPessoaProcessoDocumento.clear();
        List<ProcessoAdministrativoDocumento> listDocumentos;

        for (ProcessoAdministrativoParticipe participe: model.getProcessoAdministrativoParticipes()) {
             listDocumentos = new ArrayList<>();
            for (ProcessoAdministrativoDocumento documento : model.getProcessoAdministrativoDocumentos()) {
                if (documento.tipoDocumentoComplementar == null) {
                    if (participe.getPessoa().isFisica()) {
                        if (documento.getPessoa().equals(participe.getPessoa())
                                && !listDocumentos.contains(documento)
                                && DocumentoReferente.PESSOA.equals(documento.getDocumento().getReferenciaDocumentos().get(0).getDocumentoReferente())) {
                            listDocumentos.add(documento);
                        }
                    } else if (participe.getPessoa().isJuridica()){
                        if (documento.getPessoa().equals(participe.getPessoa())
                                && !listDocumentos.contains(documento)
                                && documento.getDocumento().getReferenciaDocumentos().size() > 0) {
                            if (DocumentoReferente.PESSOA.equals(documento.getDocumento().getReferenciaDocumentos().get(0).getDocumentoReferente())) {
                                listDocumentos.add(documento);
                            }
                        }
                    }
                }
            }
            mapPessoaProcessoDocumento.put(participe.getPessoa(), listDocumentos);
        }
    }

    public abstract String getPapeisOfPessoaFromProcesso(Pessoa participe);

    public int getMinhaPauta() {
        return MINHA_PAUTA;
    }

    public int getPautaGeral() {
        return PAUTA_GERAL;
    }

    public int getPreProcesso() {
        return PRE_PROCESSO;
    }

    public int getPesquisa() {
        return PESQUISA;
    }

    public int getPendenteAR() {
        return PENDENTEAR;
    }

    public int getPendenteRelatorio() {
        return PENDENTE_RELATORIO;
    }

    public Integer getVisaoAtual() {
        if (this.visaoAtual == null) {
            if (preferencias.contains("visao")) {
                atualizaVisaoAtual((Integer) preferencias.get("visao"));
            } else {
                if (security.hasUserPermissionInModule(security.getCodigo(), false, "MINHAPAUTA_PROCESSO")) {
                    atualizaVisaoAtual(MINHA_PAUTA);
                } else {
                    atualizaVisaoAtual(PESQUISA);
                }
            }
        }
        return visaoAtual;
    }

    public void setVisaoAtual(Integer visaoAtual) {
        this.visaoAtual = visaoAtual;
    }

    public DualListModel<Etapa> getEtapaDualList() {
        return etapaDualList;
    }

    public void setEtapaDualList(DualListModel<Etapa> etapaDualList) {
        this.etapaDualList = etapaDualList;
    }

    public DualListModel<Municipio> getMunicipioDualList() {
        return municipioDualList;
    }

    public void setMunicipioDualList(DualListModel<Municipio> municipioDualList) {
        this.municipioDualList = municipioDualList;
    }

    public List<PessoaFisica> getListTecnicosCI() {
        return listTecnicosCI;
    }

    public void setListTecnicosCI(List<PessoaFisica> listTecnicosCI) {
        this.listTecnicosCI = listTecnicosCI;
    }

    public BaseLazyDataModel<Outorga> getLazyListVisao() {
        beginConversation();

        if (lazyListVisao == null) {
            lazyListVisao = new BaseLazyDataModel<Outorga>() {

                /**
                 *
                 */
                private static final long serialVersionUID = 1L;

                @Override
                public List<Outorga> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
                    PessoaFisica tecnico = (PessoaFisica) security.getLoggedIn();
                    CentroInformacao centroInformacao = tecnico.getPropriedadesTecnico().getCentroInformacao();
                    boolean permissaoPortaria = security.hasUserPermissionInModule("MOD_ANALISE_OUTORGA", false, "EMITIR_PORTARIA_OUTORGA");

                    switch (getVisaoAtual()) {
                        case MINHA_PAUTA:
                            datasource = analiseOutorgaBO.findMinhaPauta(security.getLoggedIn(), permissaoPortaria,
                                    new DefaultSorting().sort(sortField, sortOrder.name()),
                                    new DefaultPaging(startingAt, maxPerPage));

                            setRowCount(analiseOutorgaBO.getRowCountMinhaPauta(tecnico, permissaoPortaria).intValue());
                            break;

                        case PAUTA_GERAL:
                            datasource = analiseOutorgaBO.findPautaGeral(tecnico, tecnico.getPropriedadesTecnico().getCentroInformacao(),
                                    new DefaultSorting().sort(sortField, sortOrder.name()),
                                    new DefaultPaging(startingAt, maxPerPage));

                            setRowCount(analiseOutorgaBO.getRowCountPautaGeral(centroInformacao).intValue());
                            break;

                        case PRE_PROCESSO:
                            datasource = analiseOutorgaBO.findPreProcesso(new DefaultSorting().sort(sortField, sortOrder.name()),
                                    new DefaultPaging(startingAt, maxPerPage));

                            setRowCount(analiseOutorgaBO.getRowCountPreProcesso().intValue());
                            break;

                        case PENDENTEAR:
                            datasource = analiseOutorgaBO.findPendenteAR(startingAt, maxPerPage);

                            setRowCount(analiseOutorgaBO.findPendenteAR(0, Integer.MAX_VALUE).size());

                            break;
                        case PENDENTE_RELATORIO:
                            datasource = analiseOutorgaBO.findPendenteRelatorio(startingAt, maxPerPage);

                            setRowCount(analiseOutorgaBO.findPendenteRelatorio(0, Integer.MAX_VALUE).size());

                            break;

                        default:
                            break;
                    }

                    setPageSize(maxPerPage);

                    return datasource;
                }
            };
        }

        return lazyListVisao;
    }

    public void setLazyListVisao(BaseLazyDataModel<Outorga> lazyListVisao) {
        this.lazyListVisao = lazyListVisao;
    }

    public boolean getIsSearch() {
        return isSearch;
    }

    public void setIsSearch(boolean isSearch) {
        this.isSearch = isSearch;
    }


    public Tramitacao getTramitacao() {
        return tramitacao;
    }

    public void setTramitacao(Tramitacao tramitacao) {
        this.tramitacao = tramitacao;
    }

    public String getTypeButton(String index) {
        EtapaAnaliseTecnicaOutorga etapa = getEtapasValuesArray()[Integer.valueOf(index)];
        List<AnaliseTecnicaOutorga> analisesTecnica = analiseOutorgaBO.findAnalisesTecnicaByOutorgaAndEtapas(model, EnumSet.of(etapa));
        if (analisesTecnica == null || analisesTecnica.isEmpty()) {
            return "default";
        } else if (analisesTecnica.get(0).getConcluida()) {
            return "success";
        } else if (analiseOutorgaBO.existePendenciaNaEtapa(analisesTecnica.get(0))) {
            return "warning";
        } else {
            return "default";
        }
    }

    public List<Tramitacao> getListTramitacoes() {
        return processoAdministrativoBO.getTramitacoes(model);
    }

    public List<Tramitacao> getListTramitacao() {
        try {
            List<Tramitacao> listTramitacao = new ArrayList<>();
            if (botoesTramitacao != null) {
                for (String botao : botoesTramitacao) {
                    if (botao == ACEITO) {
                        listTramitacao.addAll(processoAdministrativoBO.findAllProcessosAceitoNaTramitacao(model));
                        ordenaListaPorDataAceite(listTramitacao);
                    } else if (botao == PENDENTE) {
                        listTramitacao.addAll(processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model));
                        ordenaListaPorDataSaida(listTramitacao);
                    } else if (botao == RECUSADO) {
                        listTramitacao.addAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
                        ordenaListaPorDataParecerRecusa(listTramitacao);
                    } else if (botao == RETIDO) {
                        listTramitacao.addAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
                        ordenaListaPorDataRetencao(listTramitacao);
                    }
                }
                removeElementosDoBotaoNaoMarcado(listTramitacao);
            }

            return listTramitacao;
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao recuperar a Lista de Tramitação.");
        }
        return null;
    }

    private void removeElementosDoBotaoNaoMarcado(
            List<Tramitacao> listTramitacao) {
        if (!botoesTramitacao.contains(ACEITO)) {
            listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosAceitoNaTramitacao(model));
        }

        if (!botoesTramitacao.contains(PENDENTE)) {
            listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model));
        }

        if (!botoesTramitacao.contains(RECUSADO)) {
            listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
        }

        if (!botoesTramitacao.contains(RETIDO)) {
            listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
        }
    }

    private void ordenaListaPorDataParecerRecusa(List<Tramitacao> listTramitacao) {
        Collections.sort(listTramitacao, new Comparator<Tramitacao>() {
            @Override
            public int compare(Tramitacao o1, Tramitacao o2) {
                return o1.getParecerRecusa().compareTo(o2.getParecerRecusa());
            }
        });
    }

    private void ordenaListaPorDataRetencao(List<Tramitacao> listTramitacao) {
        Collections.sort(listTramitacao, new Comparator<Tramitacao>() {
            @Override
            public int compare(Tramitacao o1, Tramitacao o2) {
                return o1.getDataRetencao().compareTo(o2.getDataRetencao());
            }
        });
    }

    private void ordenaListaPorDataSaida(List<Tramitacao> listTramitacao) {
        Collections.sort(listTramitacao, new Comparator<Tramitacao>() {
            @Override
            public int compare(Tramitacao o1, Tramitacao o2) {
                return o1.getDataSaida().compareTo(o2.getDataSaida());
            }
        });
    }

    private void ordenaListaPorDataAceite(List<Tramitacao> listTramitacao) {
        Collections.sort(listTramitacao, new Comparator<Tramitacao>() {
            @Override
            public int compare(Tramitacao o1, Tramitacao o2) {
                return o1.getDataAceite().compareTo(o2.getDataAceite());
            }
        });
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoAdministrativoDocumento() {
        return listProcessoAdministrativoDocumento;
    }

    public void setListProcessoAdministrativoDocumento(
            List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumento) {
        this.listProcessoAdministrativoDocumento = listProcessoAdministrativoDocumento;
    }

    public String getMotivoRecusaFormar() {
        return motivoRecusaFormar;
    }

    public void setMotivoRecusaFormar(String motivoRecusaFormar) {
        this.motivoRecusaFormar = motivoRecusaFormar;
    }

    public CentroInformacao getSetorSelected() {
        return setorSelected;
    }

    public void setSetorSelected(CentroInformacao setorSelected) {
        this.setorSelected = setorSelected;
    }

    public String getDescricaoPendencia(String descricao) {
        if (StringUtils.isEmpty(descricao)) {
            return descricao;
        }

        return descricao.length() > 50 ? descricao.substring(0, 50).concat("...") : descricao;
    }

    public void uploadAR(FileUploadEvent event) throws SGIException {
        if (model.getSituacaoOutorga().equals(SituacaoOutorga.PENDENTE)) {
            if (oficioPendenciaSelecionado != null) {
                String path = oficioPendenciaSelecionado.getArquivoARDigitalizado();
                oficioPendenciaSelecionado.setArquivoARDigitalizado(upload(event, path));
            }
        } else if (model.getSituacaoOutorga().equals(SituacaoOutorga.CANCELADO)) {
            String path = model.getArquivoARDigitalizado();
            model.setArquivoARDigitalizado(upload(event, path));
        }
    }

    public String styleClassDisponibilidadeHidrica(DeclaracaoUso durh) {
        if (!durh.getTipoPontoInterferencia().equals(
                TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
            return "";
        }
        boolean test = testDisponibilidadeHidrica(durh);
        if (test) {
            return "existDisponibilidadeHidrica";
        }
        if (!test) {
            return "notExistDisponibilidadeHidrica";
        }
        return "none";
    }

    public boolean testDisponibilidadeHidrica(DeclaracaoUso durh) {
        if (!durh.getTipoPontoInterferencia().equals(
                TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
            return false;
        }
        boolean test = false;
        try {
            MemoriaCalculoCaptacaoSubterranea calculoCaptacaoSubterranea = (MemoriaCalculoCaptacaoSubterranea) this.memoriaCalculoDisponibilidadeHidricaMap.get(durh);

            if (calculoCaptacaoSubterranea.getTipoOcorrenciaAquifero().equals(TipoOcorrenciaAquifero.AFLORANTE)) {
                test = this.analiseOutorgaBO.validaVolumeAtualSistemaAquifero(calculoCaptacaoSubterranea);
            } else {
                test = this.analiseOutorgaBO.validaVolumeAtualMunicipiosAquifero(calculoCaptacaoSubterranea);
            }
        } catch (Exception e) {
            return false;
        }
        return test;
    }

    public String styleClassDisponibilidadeHidricaMunicipio(DeclaracaoUso durh) {
        if (!durh.getTipoPontoInterferencia().equals(
                TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
            return "";
        }
        boolean test = testDisponibilidadeHidricaMunicipio(durh);
        if (test) {
            return "existDisponibilidadeHidrica";
        }
        if (!test) {
            return "notExistDisponibilidadeHidrica";
        }
        return "none";
    }

    public boolean testDisponibilidadeHidricaMunicipio(DeclaracaoUso durh) {
        if (!durh.getTipoPontoInterferencia().equals(
                TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
            return false;
        }
        boolean test = false;
        try {
            MemoriaCalculoCaptacaoSubterranea calculoCaptacaoSubterranea = (MemoriaCalculoCaptacaoSubterranea) this.memoriaCalculoDisponibilidadeHidricaMap.get(durh);

            if (calculoCaptacaoSubterranea.getTipoOcorrenciaAquifero().equals(TipoOcorrenciaAquifero.AFLORANTE)) {
                test = this.analiseOutorgaBO.validaVolumeAtualSistemaAquiferoMunicipio(calculoCaptacaoSubterranea, durh.getPontoInterferencia().getMunicipioPonto());
            }
        } catch (Exception e) {
            return false;
        }
        return test;
    }

    public String styleClassDHCaptacaoSuperficial(MemoriaCalculoCaptacaoSuperficial mccs) {
        if (vazaoSuficienteCaptacaoSuperficial(mccs)) {
            return "vazaoSuficienteBarramento";
        } else if (!vazaoSuficienteCaptacaoSuperficial(mccs)) {
            return "vazaoInsuficienteBarramento";
        } else {
            return "none";
        }
    }

    public String styleClassDHCaptacaoSuperficialDetail(MemoriaCalculoCaptacaoSuperficial mccs) {
        if (vazaoSuficienteCaptacaoSuperficialDetail(mccs)) {
            return "vazaoSuficienteBarramento";
        } else if (!vazaoSuficienteCaptacaoSuperficialDetail(mccs)) {
            return "vazaoInsuficienteBarramento";
        } else {
            return "none";
        }
    }

    public String styleClassDHBarramento(MemoriaCalculoBarramento mcb) {
        if (vazaoSufucienteBarramento(mcb)) {
            return "vazaoSuficienteBarramento";
        } else if (!vazaoSufucienteBarramento(mcb)) {
            return "vazaoInsuficienteBarramento";
        } else {
            return "none";
        }
    }

    public String styleClassDHTrechoReduzidoBarramento(MemoriaCalculoBarramento mcb) {
        if (vazaoSuficienteTrechoReduzidoBarramento(mcb)) {
            return "vazaoSuficienteBarramento";
        } else if (!vazaoSuficienteTrechoReduzidoBarramento(mcb)) {
            return "vazaoInsuficienteBarramento";
        } else {
            return "none";
        }
    }

    public String styleClassDHBarramentoDetail(MemoriaCalculoBarramento mcb) {
        if (vazaoSufucienteBarramentoDetail(mcb)) {
            return "vazaoSuficienteBarramento";
        } else if (!vazaoSufucienteBarramentoDetail(mcb)) {
            return "vazaoInsuficienteBarramento";
        } else {
            return "none";
        }
    }

    public String styleClassDHTrechoReduzidoBarramentoDetail(MemoriaCalculoBarramento mcb) {
        if (vazaoSuficienteTrechoReduzidoBarramentoDetail(mcb)) {
            return "vazaoSuficienteBarramento";
        } else if (!vazaoSuficienteTrechoReduzidoBarramentoDetail(mcb)) {
            return "vazaoInsuficienteBarramento";
        } else {
            return "none";
        }
    }

    public OficioPendencia getOficioPendenciaSelecionado() {
        return oficioPendenciaSelecionado;
    }

    public void setOficioPendenciaSelecionado(OficioPendencia oficioPendenciaSelecionado) {
        this.oficioPendenciaSelecionado = oficioPendenciaSelecionado;
    }

    public List<String> getDocumentos() {
        return new ArrayList<String>();
    }

    public ProcessoAdministrativoParticipe getRequerente() {
        return requerente;
    }

    public void setRequerente(ProcessoAdministrativoParticipe requerente) {
        this.requerente = requerente;
    }

    public String getRequerenteNome(Outorga outorga) {
        Pessoa requerenteProcesso = outorga.getRequerenteTransferencia() != null ? outorga.getRequerenteTransferencia() : outorga.getRequerente();
        return requerenteProcesso.getNomeCompleto();
    }


    public Pessoa getPessoaRequerente() {
        return pessoaRequerente;
    }

    public void setPessoaRequerente(Pessoa pessoaRequerente) {
        this.pessoaRequerente = pessoaRequerente;
    }

    public AnaliseTecnicaOutorga getAnaliseTecnica() {
        return analiseTecnica;
    }

    public void setAnaliseTecnica(AnaliseTecnicaOutorga analiseTecnica) {
        this.analiseTecnica = analiseTecnica;
    }

    public EtapaAnaliseTecnicaOutorga getEtapaAtualAnalise() {
        return etapaAtualAnalise;
    }

    public void setEtapaAtualAnalise(
            EtapaAnaliseTecnicaOutorga etapaAtualAnalise) {
        this.etapaAtualAnalise = etapaAtualAnalise;
    }

    public Boolean getEtapaDeferida() {
        return etapaDeferida;
    }

    public void setEtapaDeferida(Boolean etapaDeferida) {
        this.etapaDeferida = etapaDeferida;
    }

    public void resetResponsavelAtualPesquisa() {
        if (this.filters.get("incluirTecnicos") != null && this.filters.get("incluirTecnicos").equals(true)) {
            this.filters.remove("tramitacaoAtual.tecnico");
        }
    }

    public Boolean getMostraResponsavelAtualPesquisa() {
        if (this.filters.get("incluirTecnicos") != null && this.filters.get("incluirTecnicos").equals(true)) {
            return false;
        } else {
            return true;
        }
    }

    public List<Entry<Pessoa, List<ProcessoAdministrativoDocumento>>> getMapPessoaProcessoDocumento() {
        return new ArrayList<Entry<Pessoa, List<ProcessoAdministrativoDocumento>>>(this.mapPessoaProcessoDocumento.entrySet());
    }

    public CoordenadaDMS getCoordenadaPesquisa() {
        return coordenadaPesquisa;
    }

    public void setCoordenadaPesquisa(CoordenadaDMS coordenadaPesquisa) {
        this.coordenadaPesquisa = coordenadaPesquisa;
    }

    public DualListModel<SituacaoOutorga> getSituacaoOutorgaDualList() {
        return situacaoOutorgaDualList;
    }

    public void setSituacaoOutorgaDualList(
            DualListModel<SituacaoOutorga> situacaoOutorgaDualList) {
        this.situacaoOutorgaDualList = situacaoOutorgaDualList;
    }

    public DualListModel<TipoPontoInterferencia> getTipoPontoInterferenciaDualList() {
        return tipoPontoInterferenciaDualList;
    }

    public void setTipoPontoInterferenciaDualList(
            DualListModel<TipoPontoInterferencia> tipoPontoInterferenciaDualList) {
        this.tipoPontoInterferenciaDualList = tipoPontoInterferenciaDualList;
    }

    public DualListModel<TipoFinalidadeUso> getTipoFinalidadeUsoDualList() {
        return tipoFinalidadeUsoDualList;
    }

    public void setTipoFinalidadeUsoDualList(
            DualListModel<TipoFinalidadeUso> tipoFinalidadeUsoDualList) {
        this.tipoFinalidadeUsoDualList = tipoFinalidadeUsoDualList;
    }

    public DualListModel<CorpoDagua> getSubBaciaDualList() {
        return subBaciaDualList;
    }

    public void setSubBaciaDualList(DualListModel<CorpoDagua> subBaciaDualList) {
        this.subBaciaDualList = subBaciaDualList;
    }

    public DualListModel<CorpoDagua> getSistemaAquiferoDualList() {
        return sistemaAquiferoDualList;
    }

    public void setSistemaAquiferoDualList(DualListModel<CorpoDagua> sistemaAquiferoDualList) {
        this.sistemaAquiferoDualList = sistemaAquiferoDualList;
    }

    public Boolean getPossuiPortariaEmitidaLocalizar() {
        return possuiPortariaEmitidaLocalizar;
    }

    public void setPossuiPortariaEmitidaLocalizar(
            Boolean possuiPortariaEmitidaLocalizar) {
        this.possuiPortariaEmitidaLocalizar = possuiPortariaEmitidaLocalizar;
    }

    public Boolean getProcessoFormalizadoLocalizar() {
        return processoFormalizadoLocalizar;
    }

    public void setProcessoFormalizadoLocalizar(Boolean processoFormalizadoLocalizar) {
        this.processoFormalizadoLocalizar = processoFormalizadoLocalizar;
    }

    public void setMapPessoaProcessoDocumento(
            Map<Pessoa, List<ProcessoAdministrativoDocumento>> mapPessoaProcessoDocumento) {
        this.mapPessoaProcessoDocumento = mapPessoaProcessoDocumento;
    }

    public ProcessoAdministrativoDocumento getProcessoAdministrativoDocumento() {
        return processoAdministrativoDocumento;
    }

    public void setProcessoAdministrativoDocumento(
            ProcessoAdministrativoDocumento processoAdministrativoDocumento) {
        this.processoAdministrativoDocumento = processoAdministrativoDocumento;
    }

    public List<ModeloPendencia> getFilteredModelosPendencia() {
        return filteredModelosPendencia;
    }

    public void setFilteredModelosPendencia(List<ModeloPendencia> filteredModelosPendencia) {
        this.filteredModelosPendencia = filteredModelosPendencia;
    }

    public boolean isEditarPendencia() {
        return editarPendencia;
    }

    public void setEditarPendencia(boolean editarPendencia) {
        this.editarPendencia = editarPendencia;
    }

    public PendenciaAnaliseTecnicaOutorga getPendenciaAnaliseTecnicaEdit() {
        return pendenciaAnaliseTecnicaEdit;
    }

    public void setPendenciaAnaliseTecnicaEdit(
            PendenciaAnaliseTecnicaOutorga pendenciaAnaliseTecnicaEdit) {
        this.pendenciaAnaliseTecnicaEdit = pendenciaAnaliseTecnicaEdit;
    }

    public boolean telaAnalise() {
        return (etapaAtualAnalise != null && !etapaAtualAnalise.equals(EtapaAnaliseTecnicaOutorga.CONCLUSAO));
    }

    public List<CondicionanteEspecificaAnaliseTecnicaOutorga> getListCondicionanteAnaliseTecnicas() {
        List<CondicionanteEspecificaAnaliseTecnicaOutorga> list = analiseOutorgaBO.getCondicionanteEspecificaAnaliseTecnicaOutorgas(analiseTecnica);
        Collections.sort(list, new Comparator<CondicionanteEspecificaAnaliseTecnicaOutorga>() {
            @Override
            public int compare(CondicionanteEspecificaAnaliseTecnicaOutorga o1,
                               CondicionanteEspecificaAnaliseTecnicaOutorga o2) {
                Integer num1 = o1.getProcessoAdministrativoCondicionanteEspecifica().getNumero();
                Integer num2 = o2.getProcessoAdministrativoCondicionanteEspecifica().getNumero();
                return num1.compareTo(num2);
            }
        });
        return list;
    }

    public boolean podeEditarProcesso() {
        Tramitacao tramitacao = this.model.getTramitacaoAtual();
        if (tramitacao != null) {
            Pessoa tecnicoResponsavel = tramitacao.getTecnico();
            return this.getTecnico().equals(tecnicoResponsavel);
        }
        return false;

    }

    public void resetCamposParecer() {
        setParecer(new ParecerProcessoAdministrativo());
        setEditar(false);
    }

    public void editarParecer() {

        if (!isValidParecer()) {
            return;
        }

        if (!podeEditarProcesso()) {
            facesUtil.addErrorMessage(null, "Você não é o técnico responsável desse processo.");
            return;
        }

        if (!getTecnico().equals(parecer.getPessoa())) {
            facesUtil.addErrorMessage(null, "Somente o técnico que criou esse parecer pode editá-lo.");
            return;
        }

        setEditar(true);
    }

    public boolean isValidParecer() {
        if (parecer == null || !parecer.isPersistent()) {
            facesUtil.addErrorMessage(null, "Selecione um item para essa operação.");
            return false;
        }
        return true;
    }

    public List<TipoParecer> getListTipoPareceres() {
        List<TipoParecer> listTipoPareceres = new ArrayList<TipoParecer>(Arrays.asList(TipoParecer.values()));
        listTipoPareceres.remove(TipoParecer.TECNICO);
        return listTipoPareceres;
    }

    public void uploadArquivoParecer(FileUploadEvent event) {
        try {
            parecer.setArquivo(upload(event, parecer.getArquivo()));
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    private String upload(FileUploadEvent event, String path) {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (path != null) {
                path = uploadMB.doUploadWithReplace(event, path);
            } else {
                path = uploadMB.doUpload(event);
            }
            return path;
        }
        return null;
    }

    public void salvarParecer() {
        validacaoUtil.assertRequired(parecer.getTipo(), "Tipo do Parecer - Preenchimento Obrigatório");
        validacaoUtil.assertRequired(parecer.getArquivo(), "Arquivo - Preenchimento Obrigatório");
        validacaoUtil.assertRequired(parecer.getPublico(), "Público - Preenchimento Obrigatório");

        if (!validacaoUtil.isValid()) {
            return;
        }

        parecer.setPessoa(getTecnico());

        try {

            if (!parecer.isPersistent()) {
                parecer.setData(new Date());
                parecer.setProcessoAdministrativo(model);
            }

            parecer = parecerProcessoAdministrativoBO.save(parecer);
            if (!listPareceres.contains(parecer)) {
                listPareceres.add(parecer);
            }

            resetCamposParecer();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return;
        }
    }

    public void excluirParecer() {

        if (!isValidParecer()) {
            return;
        }

        if (!podeEditarProcesso()) {
            facesUtil.addErrorMessage(null, "Você não é o técnico responsável desse processo.");
            return;
        }

        if (!getTecnico().equals(parecer.getPessoa())) {
            facesUtil.addErrorMessage(null, "Somente o técnico que criou esse parecer pode exclui-lo.");
            parecer = null;
            return;
        }

        processoAdministrativoBO.deleteParecer(listPareceres, parecer);
        facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
    }

    public PortariaOutorga insertOrUpdatePortariaOutorga() {
        return portariaOutorgaBO.insertOrUpdatePortariaOutorga(model, security.getLoggedIn(), prazoVigencia, listaEtapasProcessoOutorga());
    }

    private void imprimirPortaria(PortariaOutorga portariaOutorga, boolean isRascunho) {
        try {
            geraPdfBaseParaImpressao(portariaOutorga, isPortariaIndeferida());
            if (portariaOutorgaBO.isRelatorioPortaria(model)) {
                pdfGenerate(isRascunho ? getPdfComMarca("/resources/img/watermark_rascunho.png") : pdf, isRascunho ? "RASCUNHO_PORTARIA_" : "PORTARIA_" + portariaOutorga.getId());
            } else {
                pdfGenerate(isRascunho ? getPdfComMarca("/resources/img/watermark_rascunho.png") : pdf, isRascunho ? "RASCUNHO_RELATORIO_DESATIVACAO_DE_POCO_" : "RELATORIO_DESATIVACAO_DE_POCO_" + portariaOutorga.getId());
            }
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água de " + getModel().getTipoProcesso().<TipoProcessoOutorga>self().getTipoRelatorio().getValor());
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água de" + getModel().getTipoProcesso().<TipoProcessoOutorga>self().getTipoRelatorio().getValor());
        }
    }

    private void pdfGenerate(byte[] pdf, String fileprefix)
            throws FileNotFoundException, IOException {

        String pdfName = fileprefix.concat(".pdf");
        buildCaminhoRelatorio(pdfName);

        File pdfPath = new File(path);

        if (!pdfPath.exists()) {
            pdfPath.mkdirs();
        }

        File pdfFile = new File(path, pdfName);

        if (!pdfFile.exists()) {
            pdfFile.createNewFile();
        }

        FileOutputStream fileOutputStream = new FileOutputStream(pdfFile);
        OutputStream stream = new BufferedOutputStream(fileOutputStream);
        stream.write(pdf);
        stream.close();
    }

    private void buildCaminhoRelatorio(String pdfName) {
        setCaminhoRelatorio(path + "/".concat(pdfName));
    }

    public void geraPdfBaseParaImpressao(PortariaOutorga portariaOutorga, boolean portariaIndeferida) throws Exception {
        ReportUtil reportUtil = new ReportUtil();

        Map<String, Object> params = portariaOutorgaBO.geraParametrosPortaria(security.getUserName(), portariaOutorga, getServeletRequest(), portariaIndeferida, getModel());
        params.put("SERVER_NAME_TRANSPARENCIA", consumerTransparenciaPortariaOutorga.createServerName());
        String report = null;
        if (portariaOutorgaBO.isRelatorioPortaria(getModel())) {
            report = reportUtil.getCaminhoArquivo() + "/" + (portariaIndeferida ? "portariaOutorgaIndeferida.jasper" : "portariaOutorga.jasper");
        } else {
            report = reportUtil.getCaminhoArquivo() + "/" + "desativacaoDePoco.jasper";
        }

        this.pdf = JasperUtil.export(report, params);
    }

    private HttpServletRequest getServeletRequest() {
        return (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
    }

    private byte[] getPdfComMarca(String arquivoWaterMark) throws IOException, DocumentException {
        return JasperUtil.watermark(pdf, FacesUtil.getRealPath(arquivoWaterMark));
    }

    public DefaultStreamedContent verRascunhoPortariaOutorgaDetalhes(PortariaOutorga po) {

        imprimirPortaria(po, true);

        try {
            return new DefaultStreamedContent(new FileInputStream(this.caminhoRelatorio), "application/pdf", caminhoRelatorio.substring(caminhoRelatorio.lastIndexOf("/"), caminhoRelatorio.length()));
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro na geração do arqivo .pdf. Tente novamente ou entre em contato com nosso suporte.");
            return null;
        }
    }

    public void verPortariaOutorgaDetalhes(PortariaOutorga po) {
        ReportUtil reportUtil = new ReportUtil();

        byte[] pdfAssinado = portariaOutorgaBO.getPortariaOutorgaAssinada(po.getId());

        if(pdfAssinado != null){
            reportUtil.viewRelatorio("application/pdf", pdfAssinado);
        } else {

            Connection conn = reportUtil.getConnection();
            try {
                String report = null;
                Map<String, Object> params = portariaOutorgaBO.geraParametrosPortaria(security.getUserName(), po, getServeletRequest(), isPortariaIndeferida(), getModel());
                params.put("SERVER_NAME_TRANSPARENCIA", consumerTransparenciaPortariaOutorga.createServerName());
                if (portariaOutorgaBO.isRelatorioPortaria(getModel())) {
                    report = reportUtil.getCaminhoArquivo() + "/" + (isPortariaIndeferida() ? "portariaOutorgaIndeferida.jasper" : "portariaOutorga.jasper");
                } else {
                    report = reportUtil.getCaminhoArquivo() + "/" + "desativacaoDePoco.jasper";
                }

                JasperPrint print = JasperFillManager.fillReport(report, params, conn);

                //imprime relatorio em arquivo pdf, tendo como nome do arquivo o numero do processo de outorga
                reportUtil.imprimeRelatorio("application/pdf", model.getNumero(), print);
            } catch (SGIException e) {
                facesUtil.addMessage(e);
            } catch (JRException e) {
                e.printStackTrace();
            } finally {
                try {
                    conn.close();
                } catch (SQLException e) {
                    facesUtil.addErrorMessage(null, e.getMessage());
                }
            }
        }
    }

    public void verRTFPortariaOutorgaDetalhes(PortariaOutorga po) {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = portariaOutorgaBO.geraParametrosPortaria(security.getUserName(), po, getServeletRequest(), isPortariaIndeferida(), getModel());
            params.put("SERVER_NAME_TRANSPARENCIA", consumerTransparenciaPortariaOutorga.createServerName());
            String report = null;
            if (portariaOutorgaBO.isRelatorioPortaria(getModel())) {
                report = reportUtil.getCaminhoArquivo() + "/" + (isPortariaIndeferida() ? "portariaOutorgaIndeferida.jasper" : "portariaOutorga.jasper");
            } else {
                report = reportUtil.getCaminhoArquivo() + "/" + "desativacaoDePoco.jasper";
            }

            JasperPrint print = JasperFillManager.fillReport(report, params, conn);
            reportUtil.viewRelatorioRtf("application/rtf", print, model.getNumero());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        } catch (JRException e) {
            e.printStackTrace();
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage(null, e.getMessage());
            }
        }
    }

    public DefaultStreamedContent verPortariaOutorga() {
        if (this.prazoVigencia == null && portariaOutorgaBO.isRelatorioPortaria(model)) {
            this.facesUtil.addErrorMessage(null, "Prazo de vigência para a Portaria de Outorga (anos) - Preenchimento obrigatório.");
            return null;
        }
        PortariaOutorga po = insertOrUpdatePortariaOutorga();

        if (po.getSituacao().equals(SituacaoPortariaOutorga.RASCUNHO)) {
            imprimirPortaria(po, true);
        } else {
            imprimirPortaria(po, false);
        }
        try {
            return new DefaultStreamedContent(new FileInputStream(this.caminhoRelatorio), "application/pdf", caminhoRelatorio.substring(caminhoRelatorio.lastIndexOf("/"), caminhoRelatorio.length()));
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro na geração do arqivo .pdf. Tente novamente ou entre em contato com nosso suporte.");
            return null;
        }
    }

    public void editPrazoVigenciaPortaria() {
        isEditPrazoVigencia = true;
    }

    public void editMemoriaCalculo() {
        isEditMemoriaCalculo.put(declaracaoUsoAtual, true);
    }

    public void savePrazoVigenciaPortaria() {
        if (this.prazoVigencia == null) {
            this.facesUtil.addErrorMessage(null, "Prazo de vigência para a Portaria de Outorga (anos) - Preenchimento obrigatório.");
            return;
        }

        TipoProcessoOutorga tipo = (TipoProcessoOutorga) this.model.getTipoProcesso();
        if (this.prazoVigencia > tipo.getPrazoValidadeOutorga()) {
            this.facesUtil.addErrorMessage(null, "O Prazo de vigência para a Portaria de Outorga não deve ultrapassar o valor máximo configurado no Tipo de Processo.");
            return;
        }

        isEditPrazoVigencia = false;
    }

    public void setupPortariaOutorga() {
        PortariaOutorga portariaOutorga = portariaOutorgaBO.findBySituacaoAndProcessoOutorga(model, SituacaoPortariaOutorga.RASCUNHO);
        if (portariaOutorga != null) {
            this.prazoVigencia = portariaOutorga.getPrazoVigencia();
        } else {
            TipoProcessoOutorga tipo = (TipoProcessoOutorga) this.model.getTipoProcesso();
            this.prazoVigencia = tipo.getPrazoValidadeOutorga();
        }
    }

    public List<AnaliseTecnicaOutorga> getAnaliseTecnicaOutorgas(Outorga model) {
        return analiseOutorgaBO.getAnaliseTecnicaOutorgas(model);
    }

    public ProcessoAdministrativoCondicionanteEspecifica getCondicionanteEspecifica() {
        return condicionanteEspecifica;
    }

    public void setCondicionanteEspecifica(ProcessoAdministrativoCondicionanteEspecifica condicionanteEspecifica) {
        this.condicionanteEspecifica = condicionanteEspecifica;
    }

    public void setListOficioPendencia(List<OficioPendencia> listOficioPendencia) {
        this.listOficioPendencia = listOficioPendencia;
    }

    public List<OficioPendencia> getListOficioPendencia() {
        return listOficioPendencia;
    }

    public List<String> getBotoesTramitacao() {
        return botoesTramitacao;
    }

    public void setBotoesTramitacao(List<String> botoesTramitacao) {
        this.botoesTramitacao = botoesTramitacao;
    }

    public ParecerProcessoAdministrativo getParecer() {
        return parecer;
    }

    public void setParecer(ParecerProcessoAdministrativo parecer) {
        this.parecer = parecer;
    }

    public List<ParecerProcessoAdministrativo> getListPareceres() {
        return listPareceres;
    }

    public void setListPareceres(List<ParecerProcessoAdministrativo> listPareceres) {
        this.listPareceres = listPareceres;
    }

    public boolean isEditar() {
        return editar;
    }

    public void setEditar(boolean editar) {
        this.editar = editar;
    }

    public String getArquivoParecer() {
        return arquivoParecer;
    }

    public void setArquivoParecer(String arquivoParecer) {
        this.arquivoParecer = arquivoParecer;
    }

    public List<ProcessoAdministrativoDocumento> getListDocumentosFinalidade() {
        List<PontoFinalidadeDocumento> finalidadeDocumentos = new ArrayList<>();
        List<ConfiguracaoOutorgaPonto> lcops = tipoProcessoOutorgaBO.getConfiguracaoOutorgaPontos((TipoProcessoOutorga) model.getTipoProcesso());
        List<ProcessoAdministrativoDocumento> dcts = new ArrayList<ProcessoAdministrativoDocumento>();
        for (ConfiguracaoOutorgaPonto configuracaoOutorgaPonto : lcops) {
            for (ConfiguracaoPontoFinalidade pontoFinalidade : configuracaoOutorgaPonto.getConfiguracaoPontoFinalidades()) {
                if (!pontoFinalidade.getPontoFinalidadeDocumentos().isEmpty()) {
                    finalidadeDocumentos.addAll(pontoFinalidade.getPontoFinalidadeDocumentos());
                }
            }
        }
        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : processoOutorgaBO.getProcessoOutorgaDocumentos(model)) {
            if (finalidadeContemDocumento(finalidadeDocumentos, processoAdministrativoDocumento)) {
                dcts.add(processoAdministrativoDocumento);
            }
        }
        return dcts;
    }

    /**
     * Verifica se a lista de Documentos da Finalidade de Uso configurada no tipo de processo Outorga
     * Contém um documento do processo administrativo
     *
     * @param finalidadeDocumentos
     * @param processoAdministrativoDocumento
     * @return
     */
    private boolean finalidadeContemDocumento(
            List<PontoFinalidadeDocumento> finalidadeDocumentos,
            ProcessoAdministrativoDocumento processoAdministrativoDocumento) {
        for (PontoFinalidadeDocumento pontoFinalidadeDocumento : finalidadeDocumentos) {
            if (processoAdministrativoDocumento.getDocumento().equals(pontoFinalidadeDocumento.getDocumento())) {
                return true;
            }
        }
        return false;
    }

    public List<ProcessoAdministrativoDocumento> getListDocumentosPonto() {
        List<OutorgaPontoDocumento> pontoDocumentos = new ArrayList<>();
        List<ConfiguracaoOutorgaPonto> lcops = tipoProcessoOutorgaBO.getConfiguracaoOutorgaPontos((TipoProcessoOutorga) model.getTipoProcesso());
        List<ProcessoAdministrativoDocumento> dcts = new ArrayList<ProcessoAdministrativoDocumento>();
        for (ConfiguracaoOutorgaPonto configuracaoOutorgaPonto : lcops) {
            pontoDocumentos.addAll(configuracaoOutorgaPonto.getOutorgaPontoDocumentos());
        }

        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : processoOutorgaBO.getProcessoOutorgaDocumentos(model)) {
            if (pontoContemDocumento(pontoDocumentos, processoAdministrativoDocumento)) {
                dcts.add(processoAdministrativoDocumento);
            }
        }
        return dcts;
    }

    private boolean pontoContemDocumento(
            List<OutorgaPontoDocumento> pontoDocumentos,
            ProcessoAdministrativoDocumento processoAdministrativoDocumento) {
        for (OutorgaPontoDocumento outorgaPontoDocumento : pontoDocumentos) {
            if (processoAdministrativoDocumento.getDocumento().equals(outorgaPontoDocumento.getDocumento())) {
                return true;
            }
        }
        return false;
    }

    public String getServerUrl() {
        HttpServletRequest request = getServeletRequest();
        String port = String.valueOf(request.getServerPort());
        String serverName = request.getScheme() + "://" + request.getServerName();
        return serverName + (port.equals("80") ? "/" : ":" + port + "/");
    }

    public void atualizaVariacaoReservaExplotavel(DeclaracaoUso DURH) {
        try {
            DURH.setAquiferoSemMunicipio(false);
            DURH.setVazaoInsuficiente(false);
            setupHistoricoAquifero(DURH);
            MemoriaCalculoCaptacaoSubterranea mcdh = memoriaCalculoDisponibilidadeHidricaMap.get(DURH);

            CorpoDagua aquifero = mcdh.getAquifero();
            if (mcdh.getTipoOcorrenciaAquifero() == TipoOcorrenciaAquifero.AFLORANTE) {
                CorpoDaguaMunicipio cdm = corpoDaguaBO.findCorpoDaguaMunicipio(aquifero, DURH.getPontoInterferencia().getMunicipioPonto());
                if (cdm == null) {
                    facesUtil.addWarningMessage(null, "O Aquífero selecionado não contém o Município do Ponto de Interferencia da Declaração de Uso " + DURH.getNumero());
                    DURH.setAquiferoSemMunicipio(true);
                    mcdh.setReservaExplotavelAquiferoAfloranteMunicipioAntesOutorga(0.0);
                    mcdh.setReservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga(0.0);
                }
            }
            if (!DURH.getAquiferoSemMunicipio()) {
                analiseOutorgaBO.calculaVariacaoReservaExplotavel(DURH, memoriaCalculoDisponibilidadeHidricaMap);
            }

            mcdh.setTecnico((PessoaFisica) pessoaLoggedIn);
            mcdh = (MemoriaCalculoCaptacaoSubterranea) analiseOutorgaBO.saveMemoriaCalculoDisponibilidadeHidrica(this.model, DURH, mcdh);
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
            return;
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            return;
        }
    }


    public void setupHistoricoAquifero(DeclaracaoUso declaracaoUso) {
        if (!declaracaoUso.getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
            return;
        }
        MemoriaCalculoCaptacaoSubterranea mcdh = memoriaCalculoDisponibilidadeHidricaMap.get(declaracaoUso);
        listaHistoricoDURHs = analiseOutorgaBO.findDURHsByAquifero(getDeclaracaoUsoAtual(), mcdh.getAquifero());
        if (mcdh.getAquifero() != null) {
            if (mcdh.getAquifero().getReservaTotalExplotavel() != null) {
                reservaExplotavelSistemaAquifero = mcdh.getAquifero().getReservaTotalExplotavel();
            }
        }
        Map<String, String> dadosMapa = null;
        try {
            dadosMapa = analiseOutorgaBO.geraGraficoHistoricoAquiferoPortaria(mcdh.getAquifero());
        } catch (Exception e) {
            e.printStackTrace();
        }
        HistoricoDeclaracaoUsoChart histChart = new HistoricoDeclaracaoUsoChart(dadosMapa);

        graficoHistoricoAquifero = histChart.createAreaModel();
    }

    public boolean existeMunicipioAquifero(DeclaracaoUso DURH) {
        try {
            MemoriaCalculoCaptacaoSubterranea mcdh = memoriaCalculoDisponibilidadeHidricaMap.get(DURH);
            CorpoDagua sistemaAquifero = mcdh.getAquifero();
            CorpoDaguaMunicipio cdm = corpoDaguaBO.findCorpoDaguaMunicipio(sistemaAquifero, DURH.getPontoInterferencia().getMunicipioPonto());
            return cdm != null;
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            return false;
        }

    }

    public String includeDetailPontoInterferencia(DeclaracaoUso durh) {
        switch (durh.getTipoPontoInterferencia()) {
            case CAPTACAOSUBTERRANEA:
                return "Captação SSub";

            case CAPTACAOSUPERFICIAL:
                return "Captação Sup";

            case BARRAMENTO:
                return "Barra";

            case LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES:
                return "Lanc";

            default:
                return "";
        }
    }

    public void processarDisponibilidadeHidricaBarramento(DeclaracaoUso durh) {
        try {

            if (durh.getPontoInterferencia().getCorpoDagua() == null) {
                facesUtil.addErrorMessage(null, "Não foi possível realizar o cálculo de Comprometimento Coletivo pois, o Corpo D'água na DURH não foi encontrado, dado necessário para o cálculo.");
                return;
            }
            analiseOutorgaBO.processarArquivoAreaDrenagem(this.memoriaCalculoBarramentoMap.get(durh));

            analiseOutorgaBO.saveMemoriaCalculoBarramento( this.memoriaCalculoBarramentoMap.get(durh),
                    model, security.getLoggedIn(), durh, true);


            Double percentualQ95 = Double.parseDouble(XContext.VariableModule.getVariableByName("PERCENTUAL.Q95.BARRAMENTO"));
            Double percentualTrechoReduzido = Double.parseDouble(XContext.VariableModule.getVariableByName("PERCENTUAL_TRECHO_REDUZIDO.Q95.BARRAMENTO"));

            DisponibilidadeHidricaWrapper barramentoWrapper = new DisponibilidadeHidricaWrapper(
                    this.memoriaCalculoBarramentoMap.get(durh).getGeometry().toText(),
                    this.memoriaCalculoBarramentoMap.get(durh).getArquivoAreaDrenagem(),
                    this.memoriaCalculoBarramentoMap.get(durh).getProjecaoArquivoAreaDrenagem().getId(),
                    durh.getId(),
                    percentualQ95,
                    model.getId(),
                    security.getLoggedIn().getPkPessoa(),
                    extractDeclaracoesUsoByProcessoOutorgaDeclaracaoUso(),
                    this.memoriaCalculoBarramentoMap.get(durh).getId(),
                    TipoDisponibilidadeHidrica.BARRAMENTO,
                    percentualTrechoReduzido
            );

            Boolean response = processarBarramento(barramentoWrapper);

            if (!response) {
                throw new SGIErrorException("ERRO processarDisponibilidadeHidricaBarramento: Ocorreu um erro ao processar a Disponibilidade Hidrica");
            }else{
                facesUtil.addInfoMessage(null, "O cálculo de disponibilidade hídrica está em processamento, você será notificado por e-mail quando o processamento for concluído");
            }
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
            return;
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            return;
        }


    }

    public Boolean vazaoSufucienteBarramento(MemoriaCalculoBarramento mcb) {
        if (mcb.getVazaoReferencia() != null) {
            Double vazaoReferencia = mcb.getMemoriaCalculoReprovada() ? mcb.getMemoriaCalculoManual().getVazaoReferencia() : mcb.getVazaoReferencia();
            Double percentualNecessario = Double.parseDouble(XContext.VariableModule.getVariableByName("PERCENTUAL.Q95.BARRAMENTO")) / 100;

            if (mcb.getVazaoDefluenteMedia() >= vazaoReferencia * percentualNecessario) {
                return true;
            }
        }

        return false;
    }

    public Boolean vazaoSufucienteBarramentoDetail(MemoriaCalculoBarramento mcb) {
        if (mcb.getVazaoReferencia() != null) {
            Double vazaoReferencia = mcb.getVazaoReferencia();
            Double percentualNecessario = Double.parseDouble(XContext.VariableModule.getVariableByName("PERCENTUAL.Q95.BARRAMENTO")) / 100;

            if (mcb.getVazaoDefluenteMedia() >= vazaoReferencia * percentualNecessario) {
                return true;
            }
        }

        return false;
    }

    public Boolean vazaoSuficienteTrechoReduzidoBarramentoDetail(MemoriaCalculoBarramento mcb) {

        if (mcb.getVazaoReferencia() != null) {
            Double vazaoReferencia = mcb.getVazaoReferencia();
            Double percentualNecessario = Double.parseDouble(XContext.VariableModule.getVariableByName("PERCENTUAL_TRECHO_REDUZIDO.Q95.BARRAMENTO")) / 100;

            if (mcb.getVazaoTrechoReduzido() != null) {
                if (mcb.getVazaoTrechoReduzido() >= vazaoReferencia * percentualNecessario) {
                    return true;
                }
            }
        }

        return false;
    }

    public Boolean vazaoSuficienteTrechoReduzidoBarramento(MemoriaCalculoBarramento mcb) {

        if (mcb.getVazaoReferencia() != null) {
            Double vazaoReferencia = mcb.getMemoriaCalculoReprovada() ? mcb.getMemoriaCalculoManual().getVazaoReferencia() : mcb.getVazaoReferencia();
            Double percentualNecessario = Double.parseDouble(XContext.VariableModule.getVariableByName("PERCENTUAL_TRECHO_REDUZIDO.Q95.BARRAMENTO")) / 100;
            if (mcb.getVazaoTrechoReduzido() == null || mcb.getVazaoTrechoReduzido() == 0.0d) {
                return true;
            } else if (mcb.getVazaoTrechoReduzido() >= vazaoReferencia * percentualNecessario) {
                return true;
            }
        }

        return false;
    }

    public Boolean vazaoSuficienteTrechoReduzidoBarramentoZeroOuNulo(MemoriaCalculoBarramento mcb) {
        if (mcb.getVazaoTrechoReduzido() == null || mcb.getVazaoTrechoReduzido() == 0.0d) {
            return false;
        }
        return true;
    }

    public Double percentualTrechoReduzidoVazaoReferenciaBarramento(MemoriaCalculoBarramento mcb) {
        Double vazaoReferencia = mcb.getMemoriaCalculoReprovada() ? mcb.getMemoriaCalculoManual().getVazaoReferencia() : mcb.getVazaoReferencia();
        Double percentualNecessario = Double.parseDouble(XContext.VariableModule.getVariableByName("PERCENTUAL_TRECHO_REDUZIDO.Q95.BARRAMENTO")) / 100;

        if (mcb.getVazaoTrechoReduzido() != null) {
            return vazaoReferencia * percentualNecessario;
        }

        return 0.0;
    }

    public Boolean isHidreletrica(DeclaracaoUso durh) {
        if (durh.getTipoFinalidadeUso() == null || durh.getFinalidadeUso() == null) {
            return false;
        }

        if (durh.getTipoFinalidadeUso().equals(TipoFinalidadeUso.GERACAODEENERGIAHIDRELETRICA)) {
            return true;
        }

        return false;
    }

    public void processarDisponibilidadeHidricaCaptacaoSuperficial(DeclaracaoUso durh) {
        try {

            if (durh.getPontoInterferencia().getCorpoDagua() == null) {
                facesUtil.addErrorMessage(null, "Não foi possível realizar o cálculo de Comprometimento Coletivo pois, o Corpo D'água na DURH não foi encontrado, dado necessário para o cálculo.");
                return;
            }

            if (this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getCeperm() == null || this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getCeperm().equals(getCepermAnterior(durh))) {
                CorpoDagua corpoDagua = durh.getPontoInterferencia().getCorpoDagua();

                double valorDboLim = 0d;
                if (corpoDagua != null && corpoDagua.getPadraoQualidade() != null) {
                    valorDboLim = NumberUtil.getDoubleOrZero(corpoDagua.getPadraoQualidade().getDboLim());
                }

                this.memoriaCalculoCaptacaoSuperficialMap.get(durh).setCeperm(valorDboLim);
            }
            analiseOutorgaBO.processarArquivoAreaDrenagem(this.memoriaCalculoCaptacaoSuperficialMap.get(durh));

            analiseOutorgaBO.saveMemoriaCalculoCaptacaoSuperficial( this.memoriaCalculoCaptacaoSuperficialMap.get(durh),
                    model, security.getLoggedIn(), durh, true);

            Double percentualQ95 = Double.parseDouble(XContext.VariableModule.getVariableByName("PERCENTUAL.Q95.CAPTACAO.SUPERFICIAL"));
            DisponibilidadeHidricaWrapper superficialWrapper = new DisponibilidadeHidricaWrapper(
                            this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getGeometry().toText(),
                            this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getArquivoAreaDrenagem(),
                            this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getCeperm(),
                            this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getProjecaoArquivoAreaDrenagem().getId(),
                            durh.getId(),
                            percentualQ95,
                            model.getId(),
                            security.getLoggedIn().getPkPessoa(),
                            extractDeclaracoesUsoByProcessoOutorgaDeclaracaoUso(),
                            this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getId(),
                            TipoDisponibilidadeHidrica.CAPTACAOSUPERFICIAL
            );

            Boolean response = processarCaptacaoSuperficial(superficialWrapper);

            if (!response) {
                throw new SGIErrorException("ERRO processarDisponibilidadeHidricaCaptacaoSuperficial: Ocorreu um erro ao processar a Disponibilidade Hidrica");
            }else{
                facesUtil.addInfoMessage(null, "O cálculo de disponibilidade hídrica está em processamento, você será notificado por e-mail quando o processamento for concluído");
            }

        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
            return;
        } catch (Exception e) {
            log.error( "ERRO processarDisponibilidadeHidricaCaptacaoSuperficial: Ocorreu um erro ao processar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            e.printStackTrace();
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            return;
        }
    }

    public Boolean processarCaptacaoSuperficial(DisponibilidadeHidricaWrapper superficialWrapper) throws Exception {
        return  outorgaServiceClient.processarDisponibilidadeHidricaCaptacaoSuperficial( superficialWrapper );
    }

    public Boolean processarBarramento(DisponibilidadeHidricaWrapper barramentoWrapper) throws Exception {
        return  outorgaServiceClient.processarDisponibilidadeHidricaBarramento( barramentoWrapper );
    }

    public Boolean processarLancamento(DisponibilidadeHidricaWrapper lacamentoWrapper) throws Exception {
        return  outorgaServiceClient.processarDisponibilidadeHidricaLancamento( lacamentoWrapper );
    }

    public void processarDisponibilidadeHidricaLancamento(DeclaracaoUso durh) {
        try {

            if (durh.getPontoInterferencia().getCorpoDagua() == null) {
                facesUtil.addErrorMessage(null, "Não foi possível realizar o cálculo de Comprometimento Coletivo pois, o Corpo D'água na DURH não foi encontrado, dado necessário para o cálculo.");
                return;
            }

            if (this.memoriaCalculoLancamentoMap.get(durh).getArquivoAreaDrenagem() == null || this.memoriaCalculoLancamentoMap.get(durh).getArquivoAreaDrenagem().isEmpty()) {
                facesUtil.addErrorMessage(null, "Anexe o Arquivo Shape da Área de Drenagem antes de processá-lo.");
                return;
            }

            if (this.memoriaCalculoLancamentoMap.get(durh).getCeperm() == null
                    || this.memoriaCalculoLancamentoMap.get(durh).getCeperm()
                    .equals(getCepermAnteriorCapSuperficial(durh))) {
                CorpoDagua corpoDagua = durh.getPontoInterferencia().getCorpoDagua();

                double valorDboLim = 0d;
                if (corpoDagua != null && corpoDagua.getPadraoQualidade() != null) {
                    valorDboLim = NumberUtil.getDoubleOrZero(corpoDagua.getPadraoQualidade().getDboLim());
                }

                this.memoriaCalculoLancamentoMap.get(durh).setCeperm(valorDboLim);
            }

            if (this.memoriaCalculoLancamentoMap.get(durh).getTemperatura() == null) {
                this.memoriaCalculoLancamentoMap.get(durh).setTemperatura(25d);
            }
            analiseOutorgaBO.processarArquivoAreaDrenagem(this.memoriaCalculoLancamentoMap.get(durh));

            analiseOutorgaBO.saveMemoriaCalculoLancamento( this.memoriaCalculoLancamentoMap.get(durh),
                    model, security.getLoggedIn(), durh, true);

            DisponibilidadeHidricaWrapper lancamentoWrapper = new DisponibilidadeHidricaWrapper(
                    this.memoriaCalculoLancamentoMap.get(durh).getGeometry().toText(),
                    this.memoriaCalculoLancamentoMap.get(durh).getArquivoAreaDrenagem(),
                    this.memoriaCalculoLancamentoMap.get(durh).getCeperm(),
                    this.memoriaCalculoLancamentoMap.get(durh).getProjecaoArquivoAreaDrenagem().getId(),
                    durh.getId(),
                    null,
                    model.getId(),
                    security.getLoggedIn().getPkPessoa(),
                    extractDeclaracoesUsoByProcessoOutorgaDeclaracaoUso(),
                    this.memoriaCalculoLancamentoMap.get(durh).getId(),
                    TipoDisponibilidadeHidrica.LANCAMENTO
            );

            Boolean response = processarLancamento(lancamentoWrapper);

            if (!response) {
                throw new SGIErrorException("ERRO processarDisponibilidadeHidricaLancamento: Ocorreu um erro ao processar a Disponibilidade Hidrica");
            }else{
                facesUtil.addInfoMessage(null, "O cálculo de disponibilidade hídrica está em processamento, você será notificado por e-mail quando o processamento for concluído");
            }

        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
            return;
        } catch (Exception e) {
            e.printStackTrace();
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar a Disponibilidade Hidrica. Favor entrar em contato com o suporte.");
            return;
        }
    }

    private Double getCepermAnterior(DeclaracaoUso declaracaoUso) {
        MemoriaCalculoLancamento calculoLancamento = this.memoriaCalculoLancamentoMap.get(declaracaoUso);
        Double cpermAnterior = null;
        if(calculoLancamento != null && calculoLancamento.isPersistent()){
            cpermAnterior = baseBOMemoriaCalculoLancamento.findById(MemoriaCalculoLancamento.class, calculoLancamento.getId()).getCeperm();
        }
        return cpermAnterior;
    }

    private Double getCepermAnteriorCapSuperficial(DeclaracaoUso declaracaoUso) {
        MemoriaCalculoCaptacaoSuperficial calculoSuperficial = this.memoriaCalculoCaptacaoSuperficialMap.get(declaracaoUso);
        Double cpermAnterior = null;
        if (calculoSuperficial != null && calculoSuperficial.isPersistent()) {
            cpermAnterior = memoriaCalculoCaptacaoSuperficialBO.findById(MemoriaCalculoCaptacaoSuperficial.class, calculoSuperficial.getId()).getCeperm();
        }
        return cpermAnterior;
    }

    public Boolean getVazaoSuficienteDHCaptacaoSuperficial() {

        for (Map.Entry<DeclaracaoUso, MemoriaCalculoCaptacaoSuperficial> map : this.memoriaCalculoCaptacaoSuperficialMap.entrySet()) {
            if (!this.vazaoSuficienteCaptacaoSuperficial(map.getValue())) {
                return false;
            }
        }

        return true;
    }

    public Boolean getVazaoSuficienteDHBarramento() {

        for (Map.Entry<DeclaracaoUso, MemoriaCalculoBarramento> map : this.memoriaCalculoBarramentoMap.entrySet()) {
            if (!this.vazaoSufucienteBarramento(map.getValue())) {
                return false;
            }

            if (map.getKey().getFinalidadeUso() != null) {
                if (map.getKey().getTipoFinalidadeUso().equals(TipoFinalidadeUso.GERACAODEENERGIAHIDRELETRICA)) {
                    if (!this.vazaoSuficienteTrechoReduzidoBarramento(map.getValue())) {
                        return this.barramentoInsuficienteParaEnergiaHidreletrica = true;
                    }
                }
            }
        }

        return true;
    }

    public boolean vazaoSuficienteCaptacaoSuperficial(MemoriaCalculoCaptacaoSuperficial mccs) {
        if (mccs.getMemoriaCalculoReprovada()) {
            if (((MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual()).getVazaoRequerida() != null
                    && ((MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual()).getVazaoDisponivelIndividual() != null) {
                if (((MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual()).getVazaoRequerida() <= ((MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual()).getVazaoDisponivelIndividual()) {
                    return true;
                }
            }
        } else {
            if (mccs.getVazaoRequerida() != null && mccs.getVazaoDisponivelIndividual() != null) {
                if (mccs.getVazaoRequerida() <= mccs.getVazaoDisponivelIndividual()) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean vazaoSuficienteCaptacaoSuperficialDetail(MemoriaCalculoCaptacaoSuperficial mccs) {
        if (mccs != null && mccs.getVazaoRequerida() != null && mccs.getVazaoDisponivelIndividual() != null) {
            if (mccs.getVazaoRequerida() <= mccs.getVazaoDisponivelIndividual()) {
                return true;
            }
        }

        return false;
    }

    public boolean wasProcessDHCapSuperficial(DeclaracaoUso durh) {
        if (this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getVazaoReferenciaNoPonto() != null) {
            return true;
        }

        return false;
    }

    public boolean wasProcessDHBarramento(DeclaracaoUso durh) {
        if (this.memoriaCalculoBarramentoMap.get(durh).getVazaoReferenciaNoPonto() != null) {
            return true;
        }

        return false;
    }

    public boolean wasProcessDHLancamento(DeclaracaoUso durh) {
        if (this.memoriaCalculoLancamentoMap.get(durh).getVazaoReferenciaNoPonto() != null) {
            return true;
        }

        return false;
    }

    public Boolean getVazaoInsuficiente() {
        Boolean vazaoInsufuciente = false;

        for (DeclaracaoUso durh : listDeclaracaoUsos) {
            if (durh.getVazaoInsuficiente()) {
                vazaoInsufuciente = true;
                break;
            }
        }

        if (!getVazaoSuficienteDHCaptacaoSuperficial()) {
            vazaoInsufuciente = true;
        }

        if (!getVazaoSuficienteDHBarramento()) {
            vazaoInsufuciente = true;
        }

        return vazaoInsufuciente;
    }

    public Boolean getAnyMemoriaCalculoReprovada() {

        for (Map.Entry<DeclaracaoUso, MemoriaCalculoCaptacaoSuperficial> map : this.memoriaCalculoCaptacaoSuperficialMap.entrySet()) {
            if (map.getValue().getMemoriaCalculoReprovada() != null && map.getValue().getMemoriaCalculoReprovada()) {
                return true;
            }
        }

        for (Map.Entry<DeclaracaoUso, MemoriaCalculoLancamento> map : this.memoriaCalculoLancamentoMap.entrySet()) {
            if (map.getValue().getMemoriaCalculoReprovada() != null && map.getValue().getMemoriaCalculoReprovada()) {
                return true;
            }
        }

        for (Map.Entry<DeclaracaoUso, MemoriaCalculoBarramento> map : this.memoriaCalculoBarramentoMap.entrySet()) {
            if (map.getValue().getMemoriaCalculoReprovada() != null && map.getValue().getMemoriaCalculoReprovada()) {
                return true;
            }
        }
        return false;
    }

    public void uploadArquivoDocumentoComplementar(FileUploadEvent event) throws SGIException {

        String stringID = event.getComponent().getId();
        stringID = stringID.replaceAll("idDocumento-", "").trim();
        String id = stringID.substring(0, stringID.indexOf('-'));
        Integer idDocumento = Integer.parseInt(id);


        Documento documento = documentoBO.findById(Documento.class, idDocumento);

        for (ProcessoAdministrativoDocumento documentoList : this.listModelosDocumentosComplementares) {
            if (documento.equals(documentoList.getDocumento())) {
                if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
                    event.setPhaseId(PhaseId.INVOKE_APPLICATION);
                    event.queue();
                } else {
                    String path = documentoList.getArquivo();
                    if (path != null) {
                        path = uploadMB.doUploadWithReplace(event, path);
                    } else {
                        path = uploadMB.doUpload(event);
                    }
                    documentoList.setArquivo(path);

                }
                break;
            }
        }
    }

    public void addModeloDocumentoComplementar() {
        if (this.modeloDocumentoComplementar == null) {
            facesUtil.addErrorMessage(null, "Selecione um documento para poder adiciona-lo.");
            return;
        }

        for (ProcessoAdministrativoDocumento pad : this.listModelosDocumentosComplementares) {
            if (pad.getDocumento().equals(this.modeloDocumentoComplementar)) {
                facesUtil.addErrorMessage(null, "Esse documento ja foi adicionado.");
                return;
            }
        }

        ProcessoAdministrativoDocumento pad = new ProcessoAdministrativoDocumento();
        pad.setDocumento(this.modeloDocumentoComplementar);

        this.listModelosDocumentosComplementares.add(pad);
        this.modeloDocumentoComplementar = new Documento();

    }

    public void removeModeloDocumento(ProcessoAdministrativoDocumento pad) {
        this.listModelosDocumentosComplementares.remove(pad);
    }

    public void addDocumentosComplementares() {
        try {
            analiseOutorgaBO.saveDocumentosComplementares(model,
                    this.listProcessoOutorgaDocumentos,
                    this.listModelosDocumentosComplementares,
                    (PessoaFisica) security.getLoggedIn());
            this.listModelosDocumentosComplementares = new ArrayList<ProcessoAdministrativoDocumento>();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return;
        } catch (NullPointerException e) {
            facesUtil.addErrorMessage(null, "Objeto nulo." + e.getMessage());
            return;
        }
    }

    public void removeDocumentoComplementar(ProcessoAdministrativoDocumento pad) {
        try {
            analiseOutorgaBO.removeDocumentoComplementar(pad, this.listProcessoOutorgaDocumentos);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return;
        } catch (NullPointerException e) {
            facesUtil.addErrorMessage(null, "Objeto nulo." + e.getMessage());
            return;
        }
    }

    public Boolean isAutorDocumentoComplementar(ProcessoAdministrativoDocumento pad) {
        if (pad.getPessoa() != null) {
            if (pad.getPessoa().equals(security.getLoggedIn())) {
                return true;
            }
        }

        return false;
    }

    public List<MemoriaCalculoBarramento> dataCourocelMemoriaCalculoBarramento(DeclaracaoUso durh) {
        MemoriaCalculoBarramento mcb = this.memoriaCalculoBarramentoMap.get(durh);
        List<MemoriaCalculoBarramento> listMemoriaCalculoBarramento = new ArrayList<MemoriaCalculoBarramento>();

        listMemoriaCalculoBarramento.add(mcb);

        if (mcb.getMemoriaCalculoReprovada()) {
            listMemoriaCalculoBarramento.add((MemoriaCalculoBarramento) mcb.getMemoriaCalculoManual());
        }

        return listMemoriaCalculoBarramento;
    }

    public List<MemoriaCalculoCaptacaoSuperficial> dataCourocelMemoriaCalculoCapSuperficial(DeclaracaoUso durh) {
        MemoriaCalculoCaptacaoSuperficial mccs = this.memoriaCalculoCaptacaoSuperficialMap.get(durh);
        List<MemoriaCalculoCaptacaoSuperficial> listMemoriaCalculoBarramento = new ArrayList<MemoriaCalculoCaptacaoSuperficial>();

        listMemoriaCalculoBarramento.add(mccs);

        if (mccs.getMemoriaCalculoReprovada()) {
            listMemoriaCalculoBarramento.add((MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual());
        }

        return listMemoriaCalculoBarramento;
    }

    public List<Projecao> getProjecoes() {
        try {
            return projecaoBO.getAllNonDeprecate();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Não foi possível carregar a listagem de projeção.");
            return null;
        }

    }

    public List<PortariaOutorga> getListPortariasOutorgaByProcessoOutorga() {
        try {
            return portariaOutorgaBO.findAllByProcessoOutorga(this.model);
        } catch (SGIErrorException e) {
            facesUtil.addErrorMessage(null, "Não foram encontradas Portarias de Outorga.");
            return new ArrayList<PortariaOutorga>();
        }
    }

    public String classeDoTrechoLancamento(DeclaracaoUso declaracaoUso) {
        CorpoDagua corpoDagua = declaracaoUso.getPontoInterferencia().getCorpoDagua();

        if (corpoDagua == null || corpoDagua.getPadraoQualidade() == null) {
            return "DELIBERAÇÃO CECA Nº 36 DE 27/06/12 CLASSE 2";
        }

        return corpoDagua.getPadraoQualidade().getNome();
    }

    public String getCperm(DeclaracaoUso durh) {
        if (this.memoriaCalculoLancamentoMap.get(durh).getMemoriaCalculoManual() != null && this.memoriaCalculoLancamentoMap.get(durh).getMemoriaCalculoManual().getCeperm() != null) {
            return String.format("%.2f", this.memoriaCalculoLancamentoMap.get(durh).getMemoriaCalculoManual().getCeperm());
        }
        if (this.memoriaCalculoLancamentoMap.get(durh).getCeperm() == null) {
            CorpoDagua corpoDagua = durh.getPontoInterferencia().getCorpoDagua();

            double valorDboLim = 0d;
            if (corpoDagua != null && corpoDagua.getPadraoQualidade() != null) {
                valorDboLim = NumberUtil.getDoubleOrZero(corpoDagua.getPadraoQualidade().getDboLim());
            } else {
                Map<String, Object> filters = new HashMap<String, Object>();
                filters.put("nome", "DELIBERAÇÃO CECA Nº 36 DE 27/06/12 CLASSE 2");
                try {
                    List<PadraoQualidade> padraoQualidade = padraoQualidadeBO.findFiltered(PadraoQualidade.class, filters);
                    if (padraoQualidade != null && !padraoQualidade.isEmpty()) {
                        valorDboLim = NumberUtil.getDoubleOrZero(padraoQualidade.get(0).getDboLim());
                    }
                } catch (Exception e) {
                    log.debug(e);
                }

            }

            this.memoriaCalculoLancamentoMap.get(durh).setCeperm(valorDboLim);
        }


        return String.format("%.2f", this.memoriaCalculoLancamentoMap.get(durh).getCeperm());
    }

    public String getCpermCapSuperficial(DeclaracaoUso durh) {
        if (this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getMemoriaCalculoManual() != null && this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getMemoriaCalculoManual().getCeperm() != null) {
            return String.format("%.2f", this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getMemoriaCalculoManual().getCeperm());
        }
        if (this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getCeperm() == null) {
            CorpoDagua corpoDagua = durh.getPontoInterferencia().getCorpoDagua();

            double valorDboLim = 0d;
            if (corpoDagua != null && corpoDagua.getPadraoQualidade() != null) {
                valorDboLim = NumberUtil.getDoubleOrZero(corpoDagua.getPadraoQualidade().getDboLim());
            } else {
                Map<String, Object> filters = new HashMap<String, Object>();
                filters.put("nome", "DELIBERAÇÃO CECA Nº 36 DE 27/06/12 CLASSE 2");
                try {
                    List<PadraoQualidade> padraoQualidade = padraoQualidadeBO.findFiltered(PadraoQualidade.class, filters);
                    if (padraoQualidade != null && !padraoQualidade.isEmpty()) {
                        valorDboLim = NumberUtil.getDoubleOrZero(padraoQualidade.get(0).getDboLim());
                    }
                } catch (Exception e) {
                    log.debug(e);
                }

            }

            this.memoriaCalculoCaptacaoSuperficialMap.get(durh).setCeperm(valorDboLim);
        }


        return String.format("%.2f", this.memoriaCalculoCaptacaoSuperficialMap.get(durh).getCeperm());
    }

    public String getTemperatura(DeclaracaoUso durh) {
        if (this.memoriaCalculoLancamentoMap.get(durh).getTemperatura() == null) {
            this.memoriaCalculoLancamentoMap.get(durh).setTemperatura(25D);
        }

        return String.format("%.2f", this.memoriaCalculoLancamentoMap.get(durh).getTemperatura());
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoOutorgaDocumentos() {
        return listProcessoOutorgaDocumentos;
    }

    public void setListProcessoOutorgaDocumentos(
            List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos) {
        this.listProcessoOutorgaDocumentos = listProcessoOutorgaDocumentos;
    }

    public Map<DeclaracaoUso, MemoriaCalculoEmpreendimento> getMemoriaCalculoEmpreendimentoMap() {
        return memoriaCalculoEmpreendimentoMap;
    }

    public void setMemoriaCalculoEmpreendimentoMap(
            Map<DeclaracaoUso, MemoriaCalculoEmpreendimento> memoriaCalculoEmpreendimentoMap) {
        this.memoriaCalculoEmpreendimentoMap = memoriaCalculoEmpreendimentoMap;
    }

    public Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> getMemoriaCalculoDisponibilidadeHidricaMap() {
        return memoriaCalculoDisponibilidadeHidricaMap;
    }

    public void setMemoriaCalculoDisponibilidadeHidricaMap(
            Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoDisponibilidadeHidricaMap) {
        this.memoriaCalculoDisponibilidadeHidricaMap = memoriaCalculoDisponibilidadeHidricaMap;
    }

    public DeclaracaoUso getDeclaracaoUsoAtual() {
        return declaracaoUsoAtual;
    }

    public void setDeclaracaoUsoAtual(DeclaracaoUso declaracaoUsoAtual) {
        this.declaracaoUsoAtual = declaracaoUsoAtual;
    }

    public List<DeclaracaoUso> getListDeclaracaoUsos() {
        return listDeclaracaoUsos;
    }

    public void setListDeclaracaoUsos(List<DeclaracaoUso> listDeclaracaoUsos) {
        this.listDeclaracaoUsos = listDeclaracaoUsos;
    }

    public Integer getPrazoVigencia() {
        return prazoVigencia;
    }

    public void setPrazoVigencia(Integer prazoVigencia) {
        this.prazoVigencia = prazoVigencia;
    }

    public int getIndiceAnaliseEmpreendimento() {
        return this.indiceAnaliseEmpreendimento;
    }

    public void setIndiceAnaliseEmpreendimento(int indiceAnaliseEmpreendimento) {
        this.indiceAnaliseEmpreendimento = indiceAnaliseEmpreendimento;
    }

    public String getCaminhoRelatorio() {
        return caminhoRelatorio;
    }

    public void setCaminhoRelatorio(String caminhoRelatorio) {
        this.caminhoRelatorio = caminhoRelatorio;
    }

    public double getReservaExplotavelSistemaAquifero() {
        return reservaExplotavelSistemaAquifero;
    }

    public void setReservaExplotavelSistemaAquifero(
            double reservaExplotavelSistemaAquifero) {
        this.reservaExplotavelSistemaAquifero = reservaExplotavelSistemaAquifero;
    }

    public List<ProcessoOutorgaDeclaracaoUso> getListaHistoricoDURHs() {
        return listaHistoricoDURHs;
    }

    public void setListaHistoricoDURHs(
            List<ProcessoOutorgaDeclaracaoUso> listaHistoricoDURHs) {
        this.listaHistoricoDURHs = listaHistoricoDURHs;
    }

    public CartesianChartModel getGraficoHistoricoAquifero() {
        return graficoHistoricoAquifero;
    }

    public void setGraficoHistoricoAquifero(
            CartesianChartModel graficoHistoricoAquifero) {
        this.graficoHistoricoAquifero = graficoHistoricoAquifero;
    }

    public TipoIdentificacaoPessoa getTipoPessoa() {
        return tipoPessoa;
    }

    public void setTipoPessoa(TipoIdentificacaoPessoa tipoPessoa) {
        this.tipoPessoa = tipoPessoa;
    }

    public String getSessionId() {
        FacesContext fCtx = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) fCtx.getExternalContext().getSession(false);
        return session.getId();
    }

    public String getIncludeDetailPonto() {
        return includeDetailPonto;
    }

    public void setIncludeDetailPonto(String includeDetailPonto) {
        this.includeDetailPonto = includeDetailPonto;
    }

    public boolean getIsEditPrazoVigencia() {
        return isEditPrazoVigencia;
    }

    public void setIsEditPrazoVigencia(boolean isEditPrazoVigencia) {
        this.isEditPrazoVigencia = isEditPrazoVigencia;
    }

    public List<Entry<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>> getMapPapDocumento() {
        return new ArrayList<Map.Entry<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>>(mapPapDocumento.entrySet());
    }

    public void setMapPapDocumento(
            Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapPapDocumento) {
        this.mapPapDocumento = mapPapDocumento;
    }

    public PortariaOutorga getPortariaOutorga() {
        return portariaOutorga;
    }

    public void setPortariaOutorga(PortariaOutorga portariaOutorga) {
        this.portariaOutorga = portariaOutorga;
    }


    public Map<DeclaracaoUso, Boolean> getIsEditMemoriaCalculo() {
        return isEditMemoriaCalculo;
    }

    public void setIsEditMemoriaCalculo(
            Map<DeclaracaoUso, Boolean> isEditMemoriaCalculo) {
        this.isEditMemoriaCalculo = isEditMemoriaCalculo;
    }

    private Outorga getOutorgaQuePossuiAsDurhs(Outorga outorga) {
        return outorga.getProcessoOutorgaTransferido() != null ? outorga.getProcessoOutorgaTransferido() : outorga;
    }

    public String buscaTiposPontoInterferenciaFormatados(Outorga o) {
        return analiseOutorgaBO.buscaTiposPontoInterferenciaFormatados(getOutorgaQuePossuiAsDurhs(o));
    }

    public String buscaTiposFinalidadeUsoFormatados(Outorga o) {
        return analiseOutorgaBO.buscaTiposFinalidadeUsoFormatados(getOutorgaQuePossuiAsDurhs(o));
    }

    public Documento getModeloDocumentoComplementar() {
        return modeloDocumentoComplementar;
    }

    public void setModeloDocumentoComplementar(Documento modeloDocumentoComplementar) {
        this.modeloDocumentoComplementar = modeloDocumentoComplementar;
    }

    public Map<DeclaracaoUso, MemoriaCalculoCaptacaoSuperficial> getMemoriaCalculoCaptacaoSuperficialMap() {
        return memoriaCalculoCaptacaoSuperficialMap;
    }

    public void setMemoriaCalculoCaptacaoSuperficialMap(
            Map<DeclaracaoUso, MemoriaCalculoCaptacaoSuperficial> memoriaCalculoCaptacaoSuperficialMap) {
        this.memoriaCalculoCaptacaoSuperficialMap = memoriaCalculoCaptacaoSuperficialMap;
    }

    public MemoriaCalculoCaptacaoSuperficial getMemoriaReprovarCS() {
        return memoriaReprovarCS;
    }

    public void setMemoriaReprovarCS(MemoriaCalculoCaptacaoSuperficial memoriaReprovarCS) {
        this.memoriaReprovarCS = memoriaReprovarCS;
    }

    public Map<DeclaracaoUso, MemoriaCalculoBarramento> getMemoriaCalculoBarramentoMap() {
        return memoriaCalculoBarramentoMap;
    }

    public void setMemoriaCalculoBarramentoMap(
            Map<DeclaracaoUso, MemoriaCalculoBarramento> memoriaCalculoBarramentoMap) {
        this.memoriaCalculoBarramentoMap = memoriaCalculoBarramentoMap;
    }

    public MemoriaCalculoBarramento getMemoriaReprovarBarramento() {
        return memoriaReprovarBarramento;
    }

    public void setMemoriaReprovarBarramento(MemoriaCalculoBarramento memoriaReprovarBarramento) {
        this.memoriaReprovarBarramento = memoriaReprovarBarramento;
    }

    public List<ProcessoAdministrativoDocumento> getListModelosDocumentosComplementares() {
        return listModelosDocumentosComplementares;
    }

    public void setListModelosDocumentosComplementares(
            List<ProcessoAdministrativoDocumento> listModelosDocumentosComplementares) {
        this.listModelosDocumentosComplementares = listModelosDocumentosComplementares;
    }

    public Map<DeclaracaoUso, MemoriaCalculoLancamento> getMemoriaCalculoLancamentoMap() {
        return memoriaCalculoLancamentoMap;
    }

    public void setMemoriaCalculoLancamentoMap(
            Map<DeclaracaoUso, MemoriaCalculoLancamento> memoriaCalculoLancamentoMap) {
        this.memoriaCalculoLancamentoMap = memoriaCalculoLancamentoMap;
    }

    public MemoriaCalculoLancamento getMemoriaReprovarLancamento() {
        return memoriaReprovarLancamento;
    }

    public void setMemoriaReprovarLancamento(
            MemoriaCalculoLancamento memoriaReprovarLancamento) {
        this.memoriaReprovarLancamento = memoriaReprovarLancamento;
    }

    public boolean memoriaCalculoLancamentoIsSuficiente(DeclaracaoUso declaracaoUso) {
        MemoriaCalculoLancamento calculoLancamento = this.memoriaCalculoLancamentoMap.get(declaracaoUso);
        if (calculoLancamento.getMemoriaCalculoReprovada() != null && calculoLancamento.getMemoriaCalculoReprovada()){
            if (calculoLancamento.getMemoriaCalculoManual() != null && calculoLancamento.getMemoriaCalculoManual().isPersistent()) {
                return (((MemoriaCalculoLancamento) calculoLancamento.getMemoriaCalculoManual()).getVazaoDiluicaoConsiderada() <= ((calculoLancamento.getMemoriaCalculoManual().getVazaoReferencia() / 100) * 50));
            }
        } else {
            if (calculoLancamento.getVazaoDiluicaoConsiderada() != null && calculoLancamento.getVazaoReferencia() != null) {
                return (calculoLancamento.getVazaoDiluicaoConsiderada() <= (memoriaCalculoLancamentoBO.getQ95Calculada(calculoLancamento, declaracaoUso)));
            }
        }
        return true;
    }

    public boolean memoriaCalculoLancamentoIsSuficienteDetail(MemoriaCalculoLancamento calculoLancamento) {

        if (calculoLancamento.getVazaoDiluicaoConsiderada() != null && calculoLancamento.getVazaoReferencia() != null) {
            return (calculoLancamento.getVazaoDiluicaoConsiderada() <= ((calculoLancamento.getVazaoReferencia() / 100) * 50));
        }

        return true;
    }

    public String getRedOrGreen(Boolean boo) {
        if (boo == null) {
            return "#000";
        }

        if (boo) {
            return "#48AD4F";
        } else {
            return "#B94A48";
        }
    }

    public Double getVazaoDiluicaoConsideradaReprovar() {
        if (memoriaReprovarLancamento != null && memoriaReprovarLancamento.getVazaoDiluicaoDBO() != null && memoriaReprovarLancamento.getVazaoDiluicaoTemperatura() != null) {
            memoriaReprovarLancamento.setVazaoDiluicaoConsiderada(memoriaReprovarLancamento.getVazaoDiluicaoDBO(), memoriaReprovarLancamento.getVazaoDiluicaoTemperatura());
            return memoriaReprovarLancamento.getVazaoDiluicaoConsiderada();
        }
        return null;
    }

    public String getNumerosDURHToSisla() {
        List<DeclaracaoUso> declaracoes = analiseOutorgaBO.findDeclaracaoUsosByProcessoOutorga(model);
        StringBuilder numeros = new StringBuilder();
        for (DeclaracaoUso declaracaoUso : declaracoes) {
            if (numeros.length() > 0) {
                numeros.append(",");
            }
            numeros.append(declaracaoUso.getNumero());
        }
        return numeros.toString();
    }

    public String getEmpreendimentosIdToSisla() {
        StringBuilder idsEmpreendimento = new StringBuilder();

        for (DeclaracaoUso declaracaoUso : analiseOutorgaBO.findDeclaracaoUsosByProcessoOutorga(model)) {
            for (Empreendimento empreendimento : declaracaoUsoBO.getEmpreendimentos(declaracaoUso)) {
                if (idsEmpreendimento.length() > 0) {
                    idsEmpreendimento.append(",");
                }
                idsEmpreendimento.append(empreendimento.getId());
            }
        }

        return idsEmpreendimento.toString();
    }

    public List<ProcessoAdministrativoDocumento> getListDocumentosComplementares() {
        return listDocumentosComplementares;
    }

    public void setListDocumentosComplementares(
            List<ProcessoAdministrativoDocumento> listDocumentosComplementares) {
        this.listDocumentosComplementares = listDocumentosComplementares;
    }

    public boolean vazaoSuficienteCaptacaoSuperficialCalculoColetivo(MemoriaCalculoCaptacaoSuperficial calculoCaptacaoSuperficial) {
        if (calculoCaptacaoSuperficial.getMemoriaCalculoReprovada() != null && calculoCaptacaoSuperficial.getMemoriaCalculoReprovada()) {
            if (calculoCaptacaoSuperficial.getMemoriaCalculoManual().getComprometimentoColetivoQuantitativo() != null && calculoCaptacaoSuperficial.getMemoriaCalculoManual().getComprometimentoColetivoQuantitativo() > 70) {
                return false;
            }
            return true;
        }
        double Q95 = NumberUtil.getDoubleOrZero(calculoCaptacaoSuperficial.getVazaoReferencia());

        return NumberUtil.getDoubleOrZero(calculoCaptacaoSuperficial.getVazaoRequerida()) <= ((Q95 / 100) * 70);
    }

    public Integer getId() {
        return id;
    }

    public boolean memoriaCalculoColetivoQuantitativoIsSuficiente(MemoriaCalculoSuperficial memoriaCalculo) {
        return analiseOutorgaBO.memoriaCalculoColetivoQuantitativoIsSuficiente(memoriaCalculo);
    }

    public boolean memoriaCalculoColetivoQualitativoIsSuficiente(MemoriaCalculoSuperficial memoriaCalculo) {
        return analiseOutorgaBO.memoriaCalculoColetivoQualitativoIsSuficiente(memoriaCalculo);
    }

    public void setId(Integer id) {
        this.id = id;
        this.model = processoOutorgaBO.findById(Outorga.class, id);
        viewDetailInterno();
    }

    public String viewDetailInterno() {

        if (this.getConversation().isTransient()) {
            this.getConversation().begin();
        }

        return viewDetail();
    }

    public List<DeclaracaoUsoImpeditivaCalculoAjusante> getDeclaracaoUsoImpeditivaAjusante(MemoriaCalculoSuperficial mcs) {
        List<DeclaracaoUsoImpeditivaCalculoAjusante> list = analiseOutorgaBO.getDeclaracaoUsoImpeditivaAjusante(mcs);
        if (list == null) {
            list = new ArrayList<DeclaracaoUsoImpeditivaCalculoAjusante>();
        }

        return list;
    }

    public boolean isPortaria() {
        return portariaOutorgaBO.isRelatorioPortaria(model);
    }

    public String getUrlBlockchainQRCode() {
        return urlBlockchainQRCode;
    }

    public void setUrlBlockchainQRCode(String urlBlockchainQRCode) {
        this.urlBlockchainQRCode = urlBlockchainQRCode;
    }


    public List<ProcessoAdministrativoPendencia> getNotificacoesPendencia() {
        return notificacoesPendencia;
    }

    public void setNotificacoesPendencia(List<ProcessoAdministrativoPendencia> notificacoesPendencia) {
        this.notificacoesPendencia = notificacoesPendencia;
    }

    public ProcessoAdministrativoPendencia getPendenciaSelected() {
        return pendenciaSelected;
    }

    public void setPendenciaSelected(ProcessoAdministrativoPendencia pendenciaSelected) {
        this.pendenciaSelected = pendenciaSelected;
    }

    public static long getConversationTimeout() {
        return CONVERSATION_TIMEOUT;
    }

    public void validaLiberarRetificacao() {
        if (this.model == null || !this.model.isPersistent()) {
            facesUtil.addWarningMessage(null, "Favor selecionar um processo para esta operação.");
            return;
        }
    }

    public void liberarParaRetificacao() {
        if (this.model == null || !this.model.isPersistent()) {
            facesUtil.addWarningMessage(null, "Favor selecionar um processo para esta operação.");
            return;
        } else {
            this.model.setResponsavelLiberacao(security.getLoggedIn());
        }
        this.model.setDataLiberacao(new Date());
        this.model.setSituacaoOutorga(SituacaoOutorga.PENDENTE);
        this.model.setDataLiberacaoRetificacao(new Date());
        this.model.setTecnicoLiberacaoRetificacao(security.getLoggedIn());
        analiseOutorgaBO.save(this.model);
        this.facesUtil.addInfoMessage(null, "A situação do Processo de Outorga selecionado foi alterada para Pendente.");
    }

    private List<Integer> extractDeclaracoesUsoByProcessoOutorgaDeclaracaoUso() {
        List<Integer> declaracoes = new ArrayList<Integer>();

        for (ProcessoOutorgaDeclaracaoUso podu : model.getOutorgaDeclaracoesUso()) {
            declaracoes.add(podu.getDeclaracaoUso().getId());
        }

        return declaracoes;
    }

    private List<DeclaracaoUso> extractDeclaracoesUsoByProcessoOutorgaDeclaracaoUsoOther() {
        List<DeclaracaoUso> declaracoes = new ArrayList<DeclaracaoUso>();

        for (ProcessoOutorgaDeclaracaoUso podu : model.getOutorgaDeclaracoesUso()) {
            declaracoes.add(podu.getDeclaracaoUso());
        }

        return declaracoes;
    }

    public FormularioOutorgaCNAR40 getFormularioCNAR40() {
        return formularioCNAR40;
    }

    public void setFormularioCNAR40(FormularioOutorgaCNAR40 formularioCNAR40) {
        this.formularioCNAR40 = formularioCNAR40;
    }

    public void inicializaFormularioCNAR40(DeclaracaoUso declaracaoUso) {
        MemoriaCalculoCaptacaoSubterranea memoriaCalculo = this.memoriaCalculoDisponibilidadeHidricaMap.get(declaracaoUso);
        this.setFormularioCNAR40(analiseOutorgaBO.inicializaFormularioCNAR40(getModel(), declaracaoUso, memoriaCalculo));
        analiseOutorgaBO.saveFormularioOutorgaCNAR40(formularioCNAR40);
    }

    public void saveFormularioOutorgaCNAR40() {
        analiseOutorgaBO.saveFormularioOutorgaCNAR40(formularioCNAR40);
        facesUtil.addInfoMessage(null, "Formulário salvo com sucesso.");
    }

    protected boolean possuiProcessoOutorgaPreRequisito() {
        return model.getProcessoOutorgaPreventiva() != null;
    }

    public String getDefaultPackage() {
        return defaultPackage;
    }

    public void setDefaultPackage(String defaultPackage) {
        this.defaultPackage = defaultPackage;
    }

    public String getDefaultPage() {
        return getDefaultPackage() + "default";
    }

    public Object getBean() {
    String bean;
    if (model == null) {
        bean = "analiseOutorgaMB";
    }else if(model.getProcessoOutorgaTransferido() == null && model.getProcessoOutorgaRenovacao() == null){
        bean = "analiseOutorgaMB";
    }else if(model.getProcessoOutorgaTransferido() != null){
        bean = "analiseTransferenciaOutorgaMB";
    }else{
        bean = "analiseRenovacaoOutorgaMB";
    }

        BeanManager bm = null;
        try {
            bm = getBeanManager();
            Bean mb = bm.getBeans(bean).iterator().next();
            CreationalContext ctx = bm.createCreationalContext(mb);
            BaseAnaliseOutorgaMB baseMB = (BaseAnaliseOutorgaMB) bm.getReference(mb, mb.getBeanClass(), ctx);
            baseMB.setModel(model);
            return baseMB;
        } catch (NamingException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Outorga getOutorgaTransferencia() {
        return outorgaTransferencia;
    }

    public void setOutorgaTransferencia(Outorga outorgaTransferencia) {
        this.outorgaTransferencia = outorgaTransferencia;
    }

    public List<Outorga> getTransferenciasOutorga() {
        return transferenciasOutorga;
    }

    public void setTransferenciasOutorga(List<Outorga> transferenciasOutorga) {
        this.transferenciasOutorga = transferenciasOutorga;
    }

    public byte[] findPdfAssinado(PortariaOutorga po) {
        return portariaOutorgaBO.getPortariaOutorgaAssinada(po.getId());
    }

    public Boolean getPossuiPortariaAssinadaDigitalmente() {
        return possuiPortariaAssinadaDigitalmente;
    }

    public void setPossuiPortariaAssinadaDigitalmente(Boolean possuiPortariaAssinadaDigitalmente) {
        this.possuiPortariaAssinadaDigitalmente = possuiPortariaAssinadaDigitalmente;
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoAdministrativoDocumentoRenovacao() {
        return listProcessoAdministrativoDocumentoRenovacao;
    }

    public void setListProcessoAdministrativoDocumentoRenovacao(List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumentoRenovacao) {
        this.listProcessoAdministrativoDocumentoRenovacao = listProcessoAdministrativoDocumentoRenovacao;
    }

    public boolean isBarramentoInsuficienteParaEnergiaHidreletrica() {
        return barramentoInsuficienteParaEnergiaHidreletrica;
    }

    public void setBarramentoInsuficienteParaEnergiaHidreletrica(boolean barramentoInsuficienteParaEnergiaHidreletrica) {
        this.barramentoInsuficienteParaEnergiaHidreletrica = barramentoInsuficienteParaEnergiaHidreletrica;
    }

    public String getJustificativaDeferimentoTelaDetalhes() {
        return justificativaDeferimentoTelaDetalhes;
    }

    public void setJustificativaDeferimentoTelaDetalhes(String justificativaDeferimentoTelaDetalhes) {
        this.justificativaDeferimentoTelaDetalhes = justificativaDeferimentoTelaDetalhes;
    }

    public List<HistoricoBlockchain> getListHistoricoBlockchainAnaliseTecnicaOutorga() {
        return listHistoricoBlockchainAnaliseTecnicaOutorga;
    }

    public void setListHistoricoBlockchainAnaliseTecnicaOutorga(List<HistoricoBlockchain> listHistoricoBlockchainAnaliseTecnicaOutorga) {
        this.listHistoricoBlockchainAnaliseTecnicaOutorga = listHistoricoBlockchainAnaliseTecnicaOutorga;
    }

    public List<HistoricoBlockchain> getListHistoricoBlockchainProcessoOutorga() {
        return listHistoricoBlockchainProcessoOutorga;
    }

    public void setListHistoricoBlockchainProcessoOutorga(List<HistoricoBlockchain> listHistoricoBlockchainProcessoOutorga) {
        this.listHistoricoBlockchainProcessoOutorga = listHistoricoBlockchainProcessoOutorga;
    }

    public List<HistoricoBlockchain> getListHistoricoBlockchainProcessoOutorgaDocumento() {
        return listHistoricoBlockchainProcessoOutorgaDocumento;
    }

    public void setListHistoricoBlockchainProcessoOutorgaDocumento(List<HistoricoBlockchain> listHistoricoBlockchainProcessoOutorgaDocumento) {
        this.listHistoricoBlockchainProcessoOutorgaDocumento = listHistoricoBlockchainProcessoOutorgaDocumento;
    }
}
