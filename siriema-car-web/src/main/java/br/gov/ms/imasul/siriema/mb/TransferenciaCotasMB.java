package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.Consumer.ConsumerTransparencia;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.SecurityCodeCarUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.TransferenciaTCRAEWrapper;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.TransferEvent;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.DualListModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.TreeNode;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.*;

@Named
@ConversationScoped
public class TransferenciaCotasMB extends BaseMB<TransferenciaCotasTCRAE> {

    private static final long serialVersionUID = 1L;

    @EJB
    ICarBO carBO;

    @Inject
    UploadMB uploadMB;

    @EJB
    ITransferenciaCotasBO transferenciaCotasBO;

    @EJB
    IContaCorrentePessoaBO contaCorrentePessoaBO;

    @EJB
    ITcraeCarBO tcraeCarBO;

    @EJB
    ISecretariaBO secretariaBO;

    @Inject
    ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

    @Inject
    private SecurityMB security;

    @Inject
    ConsumerTransparencia consumerTransparencia;

    private String numeroTcraeOuTermo;
    private Bioma bioma = new Bioma();
    private Double saldoSolicitado = 0D;
    private Double saldoAtualizadoContaCorrenteOrigem = 0D;
    private ContaCorrentePessoa contaCorrentePessoaDestino;
    private static final String PERFIL_REQUERENTE = "requerente";
    private static final String PERFIL_PROCURADOR = "procurador";

    private Boolean checkCotasPessoaFisicaOuJuridica = false;

    private String caminhoArquivoVisualizador = "";

    private String motivoRecusaTransferenciaCotas;

    private TransferenciaCotasTCRAE transferenciaRecusa;

    private MovimentacaoCompensacao movimentacaoCompensacao;

    private List<SituacaoTransferencia> situacoesTarget = new ArrayList<>();

    private List<SituacaoTransferencia> situacoesSource = new ArrayList<>();

    private DualListModel<SituacaoTransferencia> situacoesDualList = new DualListModel<>();

    boolean isSearch = false;

    private TreeNode transferenciaPai;

    public boolean getIsSearch() {
        return isSearch;
    }

    public void setSearch(boolean search) {
        isSearch = search;
    }

    public Boolean getCheckCotasPessoaFisicaOuJuridica() {
        return checkCotasPessoaFisicaOuJuridica;
    }

    public void setCheckCotasPessoaFisicaOuJuridica(Boolean checkCotasPessoaFisicaOuJuridica) {
        this.checkCotasPessoaFisicaOuJuridica = checkCotasPessoaFisicaOuJuridica;
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    @Override
    public String viewDefault() {
        return super.viewDefault();
    }

    @Override
    public void loadLazyList() throws Exception {
        lazyList = new BaseLazyDataModel<TransferenciaCotasTCRAE>() {
            /**
             *
             */
            private static final long serialVersionUID = 1L;

            @Override
            public List<TransferenciaCotasTCRAE> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
                if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
                    datasource = list = transferenciaCotasBO.findAllByPessoaLogada(security.getLoggedIn(),
                            new DefaultPaging(startingAt, maxPerPage));
                    if (getRowCount() == 0) {
                        setRowCount(Integer.valueOf(transferenciaCotasBO.countByPessoa(security.getLoggedIn())));
                    }
                } else {
                    datasource = null;
                }

                setPageSize(maxPerPage);
                return datasource;
            }
        };
    }

    public TransferenciaCotasTCRAE findNumeroTermo(ContaCorrentePessoa contaCorrentePessoaOrigem){
        return transferenciaCotasBO.findNumeroTermoByContaCorrentePessoaOrigem(contaCorrentePessoaOrigem);

    }

    @Override
    public String viewNew() {
        return "/car/transferencias/new?faces-redirect=true";
    }

    public void setNumeroTcraeOuTermo(String numeroCarOuTermo) {
        this.numeroTcraeOuTermo = numeroCarOuTermo;
    }

    public String salvarSolicitacaoTransferencia(){
        try {
            saldoSolicitado = model.getSaldo();
            if(checkCotasPessoaFisicaOuJuridica){

                TransferenciaCotasTCRAE transferenciaCotasTCRAE = transferenciaCotasBO.findByNumeroTermo(numeroTcraeOuTermo);

                if(!ObjectUtil.allNotNull(transferenciaCotasTCRAE)) {
                    facesUtil.addWarningMessage(null, "Este número Não pertence a um Termo de Transferência válido.");
                    return "";
                }

                if(transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().equals(security.getLoggedIn())) {
                    facesUtil.addWarningMessage(null, "Não é possível solicitar uma transferência de cotas para um termo no qual você já é o titular.");
                    return "";
                }

                if(validaBioma(transferenciaCotasTCRAE.getContaCorrentePessoaOrigem() == null ?
                        transferenciaCotasTCRAE.getContaCorrenteCarOrigem().getBioma() :
                        transferenciaCotasTCRAE.getContaCorrentePessoaOrigem().getBioma(), bioma)) {

                    saldoAtualizadoContaCorrenteOrigem = transferenciaCotasBO.getSaldoAtualContaCorrenteTransferencia(transferenciaCotasTCRAE);
                    if (saldoAtualizadoContaCorrenteOrigem >= saldoSolicitado) {
                        contaCorrentePessoaDestino = criaContaCorrentePessoa(bioma, transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getTcraeCar(), saldoSolicitado);

                        if (TipoTransferencia.ORIGEM_CAR.equals(transferenciaCotasTCRAE.getTipoTransferencia())
                                && transferenciaCotasTCRAE.getTransferenciaOrigem() == null) {
                            criaTransferenciaCotasTCRAE(transferenciaCotasTCRAE ,TipoTransferencia.ORIGEM_PESSOA, null,
                                    transferenciaCotasTCRAE.getContaCorrentePessoaDestino(), contaCorrentePessoaDestino);
                        } else if (TipoTransferencia.ORIGEM_PESSOA.equals(transferenciaCotasTCRAE.getTipoTransferencia())
                                && transferenciaCotasTCRAE.getTransferenciaOrigem() != null) {
                            criaTransferenciaCotasTCRAE(transferenciaCotasTCRAE.getTransferenciaOrigem() ,TipoTransferencia.ORIGEM_PESSOA,
                                    null, transferenciaCotasTCRAE.getContaCorrentePessoaDestino(), contaCorrentePessoaDestino);
                        }
                    } else {
                        facesUtil.addWarningMessage(null, "O Termo de Transferência informado Não possui a quantidade de cotas solicitadas.");
                        return "";
                    }
                } else if (transferenciaCotasTCRAE.getContaCorrentePessoaOrigem() == null) {
                    facesUtil.addWarningMessage(null, "Este CAR Não possui cotas suficientes para o bioma solicitado.");
                    return "";
                } else {
                    facesUtil.addWarningMessage(null, "Esta Transferência Não possui cotas suficientes para o bioma solicitado.");
                    return "";
                }
            } else {
                TcraeCar tcraeCar = null;
                ContaCorrenteCompensacao contaCorrenteCompensacao = null;

                tcraeCar = tcraeCarBO.findTcraeCarByNumeroRelatorio(numeroTcraeOuTermo);

                if(!ObjectUtil.allNotNull(tcraeCar)){
                    facesUtil.addWarningMessage(null, "Este Tcrae Não existe.");
                    return "";
                }

                if(!EnumSet.of(SituacaoTcraeCar.REGULAR).contains(tcraeCar.getSituacaoTcraeCar())) {
                    facesUtil.addWarningMessage(null, "Só é possível solicitar transferências de cotas " +
                            "para TCRAE na situação Regular.");
                    return "";
                }

                if(EnumSet.of(SituacaoCar.INCOMPLETO, SituacaoCar.CANCELADO, SituacaoCar.EM_PROCESSAMENTO,
                        SituacaoCar.EM_RETIFICACAO, SituacaoCar.IRREGULAR, SituacaoCar.RETIFICADO).contains(tcraeCar.getCar().getSituacaoCar())) {
                    facesUtil.addWarningMessage(null, "Só é possível solicitar transferências de cotas para CAR's" +
                            " nas situações Pendente, Inscrito para análise, Em Retificação ou Regular. Verifique a situação do CAR informado.");
                    return "";
                }

                List<ContaCorrenteCompensacao> contaCorrenteCompensacoes
                        = transferenciaCotasBO.findByTcraeCARAndTipoCompensacaoAtivo(tcraeCar,
                        EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));

                if(contaCorrenteCompensacoes.isEmpty()) {
                    facesUtil.addWarningMessage(null, "Não existe conta corrente para o Tcrae informado");
                    return "";
                }

                contaCorrenteCompensacao = validaBiomaContaCorrenteCar(contaCorrenteCompensacoes);
                if(contaCorrenteCompensacao != null) {
                    saldoAtualizadoContaCorrenteOrigem = carBO.calculaSaldoAtualTCRAE(contaCorrenteCompensacao);
                    if (saldoAtualizadoContaCorrenteOrigem >= saldoSolicitado) {
                        contaCorrentePessoaDestino = criaContaCorrentePessoa(bioma, tcraeCar, saldoSolicitado);
                        criaTransferenciaCotasTCRAE(null, TipoTransferencia.ORIGEM_CAR, contaCorrenteCompensacao,
                                null, contaCorrentePessoaDestino);
                    } else {
                        facesUtil.addWarningMessage(null, "O Tcrae informado Não possui a quantidade de cotas solicitadas.");
                        return "";
                    }
                } else {
                    facesUtil.addWarningMessage(null, "Este Tcrae Não possui cotas suficientes para o bioma solicitado.");
                    return "";
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ou adicionar uma nova transferência de cotas!");
        }
        return viewDefaultRedirectMessageSave();
    }

    private ContaCorrentePessoa criaContaCorrentePessoa(Bioma bioma, TcraeCar tcraeCar, Double saldo) {
        return contaCorrentePessoaBO.save(new ContaCorrentePessoa(tcraeCar, bioma, security.getLoggedIn(), false, saldo));
    }

    private TransferenciaCotasTCRAE criaTransferenciaCotasTCRAE(TransferenciaCotasTCRAE transferenciaOrigem,
                                                                TipoTransferencia tipoTransferencia,
                                                                ContaCorrenteCompensacao contaCorrenteCarOrigem,
                                                                ContaCorrentePessoa contaCorrentePessoaOrigem,
                                                                ContaCorrentePessoa contaCorrentePessoaDestino) throws ParseException {
        return transferenciaCotasBO.save(buildDadosTransferencia(tipoTransferencia,
                                        contaCorrenteCarOrigem,
                                        contaCorrentePessoaOrigem,
                                        contaCorrentePessoaDestino,
                                        transferenciaOrigem));
    }

    private TransferenciaCotasTCRAE buildDadosTransferencia(TipoTransferencia tipoTransferencia, ContaCorrenteCompensacao contaCorrenteCarOrigem,
                                                            ContaCorrentePessoa contaCorrentePessoaOrigem, ContaCorrentePessoa contaCorrentePessoaDestino,
                                                            TransferenciaCotasTCRAE transferenciaOrigem) throws ParseException {
        model.setDataCriacao(new Date());
        model.setNumero(transferenciaCotasBO.geraNumeroSequence());
        model.setContaCorrenteCarOrigem(contaCorrenteCarOrigem);
        model.setContaCorrentePessoaOrigem(contaCorrentePessoaOrigem);
        model.setContaCorrentePessoaDestino(contaCorrentePessoaDestino);
        model.setSituacaoTransferencia(SituacaoTransferencia.PENDENTE);
        model.setTipoTransferencia(tipoTransferencia);
        model.setTransferenciaOrigem(transferenciaOrigem);

        return model;
    }

    private ContaCorrenteCompensacao validaBiomaContaCorrenteCar(List<ContaCorrenteCompensacao> contaCorrenteCompensacoes) {
        if(!contaCorrenteCompensacoes.isEmpty()) {
            for (ContaCorrenteCompensacao contaCorrenteCompensacao : contaCorrenteCompensacoes) {
                if (ObjectUtil.allNotNull(contaCorrenteCompensacao.getBioma()) && ObjectUtil.allNotNull(bioma)) {
                    if (validaBioma(contaCorrenteCompensacao.getBioma(), bioma)) {
                        return contaCorrenteCompensacao;
                    }
                }
            }
        }
        return null;
    }

    private boolean validaBioma(Bioma biomaOrigem, Bioma biomaDestino) {
        if (ObjectUtil.allNotNull(biomaOrigem) && ObjectUtil.allNotNull(biomaDestino)) {
            return biomaOrigem.equals(biomaDestino);
        }
        return false;
    }

    private String viewDefaultRedirectMessageSave() {
        endConversation();
        return facesUtil.redirectToPageWithMessage("default?faces-redirect=true", "Solicitação de Transferência de cotas salva com sucesso!", SGIException.Level.INFO);
    }

    private String viewDefaultRedirectMessageSaveDocumento() {
        endConversation();
        return facesUtil.redirectToPageWithMessage("default?faces-redirect=true", "Documentação salva com sucesso!", SGIException.Level.INFO);
    }

    public List<Bioma> getListBiomas() {
        return carBO.getListBiomas();
    }

    public String getNumeroTcraeOuTermo() {
        return numeroTcraeOuTermo;
    }

    public Bioma getBioma() {
        return bioma;
    }

    public void setBioma(Bioma bioma) {
        this.bioma = bioma;
    }

    public String viewSolicitacoesTransferencia(){
        if (model == null || !model.isPersistent()){
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        }

        if (!SituacaoTransferencia.APROVADA.equals(model.getSituacaoTransferencia())) {
           this.facesUtil.addWarningMessage(null, "Esta área do sistema é reservada apenas às Transferências de Cotas já aprovadas.");
           return null;
        }

        caminhoArquivoVisualizador = null;
        return "solicitacoestransferencias?faces-redirect=true";

    }

    public String viewSolicitacoesCompensacao(){
        if (model == null || !model.isPersistent()){
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        }
        if (!SituacaoTransferencia.APROVADA.equals(model.getSituacaoTransferencia())) {
           this.facesUtil.addWarningMessage(null, "Esta área do sistema é reservada apenas às Transferências de Cotas já aprovadas.");
           return null;
        }
        return "solicitacoescompensacoes?faces-redirect=true";
    }

    public String documentacao(){
        if (model == null || !model.isPersistent()){
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        }

        return "documentacao?faces-redirect=true";
    }

    public void imprimirSolicitacaoTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE){
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = preencheParametrosRelatorioSolicitacaoTransferencia(transferenciaCotasTCRAE);
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
            params.put("IMAGE_DIR", imageDir);
            String port = String.valueOf(request.getServerPort());
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));

            String report = reportUtil.getCaminhoArquivo() + "/" + "solicitacaoTransferenciaCotas.jasper";
            JasperPrint print = JasperFillManager.fillReport(report, params, conn);
            reportUtil.imprimeRelatorio("application/pdf", "SolicitacaoTransferenciaCotas" , print);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao gerar o relatório Solicitação de Transferência de Cotas.");
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage(null, e.getMessage());
            }
        }
    }

    private Map<String, Object> preencheParametrosRelatorioSolicitacaoTransferencia(TransferenciaCotasTCRAE transferencia) {
        Map<String, Object> params = new HashMap<>();
        params.put("IdTransferencia", transferencia.getId());
        params.put("numeroTransferencia", String.format("%07d",Integer.valueOf(transferencia.getNumero())));
        params.put("carParaPessoa", transferencia.getContaCorrenteCarOrigem() != null ? transferencia.getContaCorrenteCarOrigem().getId(): null);
        params.put("idCar", transferencia.getContaCorrenteCarOrigem() != null ? transferencia.getContaCorrenteCarOrigem().getCar().getId(): null);
        params.put("pessoaParaPessoa", transferencia.getContaCorrentePessoaOrigem() != null ? transferencia.getContaCorrentePessoaOrigem().getId(): null);
        params.put("quantidadeCotasDisponiveis", transferencia.getContaCorrenteCarOrigem() != null ?
                transferenciaCotasBO.calculaSaldoAtualCotasDisponiveis(transferencia.getContaCorrenteCarOrigem()) :
                transferenciaCotasBO.getSaldoAtualContaCorrenteTransferencia(transferencia));
        params.put("quantidadeCotasTransferencia", transferencia.getSaldo());
        params.put("secretaria", secretariaBO.getSecretaria());
        return params;
    }

    public void imprimirTermoTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE){
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = preencheParametrosRelatorioTermoTransferencia(transferenciaCotasTCRAE);
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
            params.put("IMAGE_DIR", imageDir);
            params.put("SERVER_NAME", consumerTransparencia.createServerName());
            generateSecurityCodTermoTransferencia(transferenciaCotasTCRAE);

            String report = reportUtil.getCaminhoArquivo() + "/" + "termoTransferenciaCotas.jasper";
            JasperPrint print = JasperFillManager.fillReport(report, params, conn);
            reportUtil.imprimeRelatorio("application/pdf", "TermoTransferenciaCotas" , print);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao gerar o relatório Termo de Transferência de Cotas.");
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage(null, e.getMessage());
            }
        }
    }

    private Map<String, Object> preencheParametrosRelatorioTermoTransferencia(TransferenciaCotasTCRAE transferencia) {
        Map<String, Object> params = new HashMap<>();
        params.put("numeroTransferencia", Integer.valueOf(transferencia.getNumero()));
        params.put("IdContaCorrenteCarOrigem", transferencia.getContaCorrenteCarOrigem() != null ? transferencia.getContaCorrenteCarOrigem().getId(): null);
        params.put("IdContaCorrentePessoaOrigem", transferencia.getContaCorrentePessoaOrigem() != null ? transferencia.getContaCorrentePessoaOrigem().getId(): null);
        params.put("IdContaCorrentePessoaDestino", transferencia.getContaCorrentePessoaDestino() != null ? transferencia.getContaCorrentePessoaDestino().getId(): null);
        params.put("IdTcraeCarOrigem", transferencia.getContaCorrenteCarOrigem() != null ?
                transferencia.getContaCorrenteCarOrigem().getTcraeCar().getId(): transferencia.getContaCorrentePessoaOrigem().getTcraeCar().getId());
        params.put("IdCarOrigem", transferencia.getContaCorrenteCarOrigem() != null ?
                transferencia.getContaCorrenteCarOrigem().getTcraeCar().getCar().getId(): null);
        params.put("IdCar", transferencia.getContaCorrenteCarOrigem() != null ?
                transferencia.getContaCorrenteCarOrigem().getTcraeCar().getCar().getId(): transferencia.getContaCorrentePessoaOrigem().getTcraeCar().getCar().getId());
        params.put("secretaria", secretariaBO.getSecretaria());
        params.put("numeroTransferenciaOrigem", transferencia.getTransferenciaOrigem() != null ? Integer.valueOf(transferencia.getTransferenciaOrigem().getNumero()) : null);
        params.put("numeroTransferenciaAnterior", buscaNumeroTransferenciaAnterior(transferencia));
        params.put("usuarioImpressao", security.getLoggedIn().getNomePessoa());
        return params;
    }

    private void generateSecurityCodTermoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        if (transferenciaCotasTCRAE != null && transferenciaCotasTCRAE.getCodigoSeguranca() == null) {
            SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
            transferenciaCotasTCRAE.setCodigoSeguranca(securityCodeCarUtil.geraCodigoDeSegurancaRelatorio(transferenciaCotasTCRAE.getId().toString(),
                    TipoRelatorio.TERMO_TRANSFERENCIA_COTAS_RESERVA_AMBIENTAL));
            carBO.updateTransferenciaCotas(transferenciaCotasTCRAE);
        }
    }

    private Integer buscaNumeroTransferenciaAnterior(TransferenciaCotasTCRAE transferencia) {
        TransferenciaCotasTCRAE transferenciaCotasTCRAEAnterior = null;
        if(transferencia.getContaCorrentePessoaOrigem() != null) {
             transferenciaCotasTCRAEAnterior = transferenciaCotasBO.findNumeroTermoByContaCorrentePessoaOrigem(transferencia.getContaCorrentePessoaOrigem());
        }
        if (transferenciaCotasTCRAEAnterior != null) {
            return Integer.valueOf(transferenciaCotasTCRAEAnterior.getNumero());
        }
        return null;
    }

    public String getNumeroRelatorio(String numero) {
        if(numero.trim().isEmpty()) {
            return "";
        }
        return String.format("%07d", Integer.valueOf(numero));
    }

    public Double getSaldoAtualContaCorrenteTransferencia() {
        return transferenciaCotasBO.getSaldoAtualContaCorrenteTransferencia(model);
    }

    public List<TransferenciaTCRAEWrapper> getListTransferenciasCotasTCRAE() {
        return transferenciaCotasBO.getListTransferenciasTCRAE(model);
    }

    public List<TransferenciaCotasTCRAE> getListTransferenciasCotas() {
        return transferenciaCotasBO.findTransferenciaCotasTCRAEByContaCorrentePessoaDestinoAndSituacoes(model.getContaCorrentePessoaDestino(),
                EnumSet.allOf(SituacaoTransferencia.class));
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesByTransferencia() {
        return transferenciaCotasBO.getListMovimentacoesByTransferencia(model, EnumSet.allOf(SituacaoMovimentoCompensacao.class));
    }

    public boolean getPodeBaixarSolicitacaoTransferencia() {
        return SituacaoTransferencia.ACEITA.equals(model.getSituacaoTransferencia())
                || (model.getCaminhoSolicitacao() != null
                && model.getCaminhoTermo() == null
                && SituacaoTransferencia.RECUSADA.equals(model.getSituacaoTransferencia()));
    }

    public boolean getCarregaBotaoSalvarDocumentacaoTransferencia() {
        return  TipoTransferencia.ORIGEM_PESSOA.equals(model.getTipoTransferencia()) ?
                EnumSet.of(SituacaoTransferencia.ACEITA, SituacaoTransferencia.DOCUMENTACAORESPONDIDA).contains(model.getSituacaoTransferencia()) :
                EnumSet.of(SituacaoTransferencia.ACEITA, SituacaoTransferencia.AGUARDANDODOCUMENTACAO).contains(model.getSituacaoTransferencia())
                || SituacaoTransferencia.RECUSADA.equals(model.getSituacaoTransferencia())
                && model.getCaminhoSolicitacao() != null
                && model.getCaminhoTermo() == null;
    }

    public void uploadSolicitacaoTransferenciaCotas(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.model != null) {
                String path = uploadMB.doUpload(event);
                model.setCaminhoSolicitacao(path);
            }
        }
    }

    private boolean validaSalvarSolicitacaoTransferenciaCotas() {
        if(model.getCaminhoSolicitacao() == null){
            facesUtil.addWarningMessage(null,
                    "Solicitação de Transferência de Cotas de Reserva Ambiental Estadual Assinado - Preenchimento obrigatório.");
            return false;
        }
        return true;
    }

    private boolean validaSalvarTermoTransferenciaCotas() {
        if(model.getCaminhoTermo() == null){
            facesUtil.addWarningMessage(null,
                    "Termo de Transferência de Cotas de Reserva Ambiental Estadual Assinado - Preenchimento obrigatório.");
            return false;
        }
        return true;
    }

    public String salvarRelatoriosTransferenciaCotasCARParaPessoa() {
        if (EnumSet.of(SituacaoTransferencia.ACEITA, SituacaoTransferencia.RECUSADA).
                contains(model.getSituacaoTransferencia()) && model.getCaminhoTermo() == null) {
            if (validaSalvarSolicitacaoTransferenciaCotas()) {
                if (model.isPersistent()) {
                    transferenciaCotasBO.salvarRelatoriosTransferenciaCotasCARParaPessoa
                            (model, CodigoDocumentoTCRAE.TRANSFERENCIA_SOLICITACAO, SituacaoTransferencia.ENVIADA);
                    return viewDefaultRedirectMessageSaveDocumento();

                }
            }
        }

        if (SituacaoTransferencia.AGUARDANDODOCUMENTACAO.equals(model.getSituacaoTransferencia())){
            if (validaSalvarTermoTransferenciaCotas()) {
                if (model.isPersistent()) {
                    transferenciaCotasBO.salvarRelatoriosTransferenciaCotasCARParaPessoa
                            (model, CodigoDocumentoTCRAE.TRANSFERENCIA_TERMO, SituacaoTransferencia.DOCUMENTACAORESPONDIDA);
                    return viewDefaultRedirectMessageSaveDocumento();
                }
            }
        }

        return null;
    }

    public boolean validaSePodeAlterarSolicitacaoTransferencia() {
        return ObjectUtil.allNotNull(model, model.getCaminhoSolicitacao()) && !getPodeBaixarSolicitacaoTransferencia();
    }

    public String formataNumeroRelatorioTransferencia(){
        return  String.format("%07d", Integer.valueOf(model.getNumero()));
    }

    public String formataNumeroRelatorioTcrae(Integer numero){
        return  String.format("%07d", numero);
    }

    public String getNumeroTransferenciaOrigem(){
        TransferenciaCotasTCRAE transferenciaCotasTCRAE =
                transferenciaCotasBO.findNumeroTermoByContaCorrentePessoaOrigem(model.getContaCorrentePessoaOrigem());
        return  String.format("%07d", Integer.valueOf(transferenciaCotasTCRAE.getNumero()));
    }

    public void uploadTermoTransferencia(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.model != null) {
                String path = uploadMB.doUpload(event);
                model.setCaminhoTermo(path);
            }
        }
    }

    public boolean getPodeBaixarTermoTransferencia(){
        if(TipoTransferencia.ORIGEM_PESSOA.equals(model.getTipoTransferencia())) {
            return EnumSet.of(SituacaoTransferencia.ACEITA, SituacaoTransferencia.DOCUMENTACAORESPONDIDA).contains(model.getSituacaoTransferencia());
        }
        return SituacaoTransferencia.AGUARDANDODOCUMENTACAO.equals(model.getSituacaoTransferencia());
    }

    public void aceitarTransferenciaPessoaParaPessoa(TransferenciaCotasTCRAE transferencia) {
        try {
            if (validaSaldoCotasTransferencia(transferencia)) {
                transferencia.setDataAceiteRecusa(new Date());
                transferencia.setResponsavelAceiteRecusa(security.getLoggedIn());
                transferencia.setSituacaoTransferencia(SituacaoTransferencia.ACEITA);
                transferenciaCotasBO.save(transferencia);
                transferenciaCotasBO.enviaEmailAceitatransferenciaPessoaParaPessoa(transferencia,"car/templates/aceitatransferenciapessoaparapessoa.html");
                facesUtil.addInfoMessage(null, "Transferência aceita com sucesso!");
            } else {
                facesUtil.addWarningMessage(null, "Saldo de cotas insuficiente para aceitar esta Transferência!");
            }
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        }catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }


    private boolean validaSaldoCotasTransferencia(TransferenciaCotasTCRAE transferencia) {
        return transferenciaCotasBO.validaSePossuiSaldoSuficienteTransferenciaCotas(transferencia);
    }

    public void validarTermoTransferenciaEntrePessoas(TransferenciaCotasTCRAE transferenciaCotasTCRAE){
        try {
            transferenciaCotasBO.validarTermoTransferenciaAnalise(transferenciaCotasTCRAE, security.getLoggedIn());
            facesUtil.addInfoMessage(null, "Termo de Transferência aceito com sucesso!");
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }


    public void recusarTransferenciaPessoaParaPessoa() {
        try {
            transferenciaRecusa.setDataAceiteRecusa(new Date());
            transferenciaRecusa.setResponsavelAceiteRecusa(security.getLoggedIn());
            transferenciaRecusa.setSituacaoTransferencia(SituacaoTransferencia.RECUSADA);
            transferenciaRecusa.setMotivoRecusa(getMotivoRecusaTransferenciaCotas());
            transferenciaCotasBO.save(transferenciaRecusa);
            transferenciaCotasBO.enviaEmailRecusaTransferenciaPessoaParaPessoa(transferenciaRecusa,"car/templates/recusatransferenciapessoaparapessoa.html");
            facesUtil.addInfoMessage(null, "Transferência recusada com sucesso!");
            limparDadosTransferencia();
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
            facesUtil.addInfoMessage(null, "Transferência recusada com sucesso!");
            setMotivoRecusaTransferenciaCotas(null);
            setTransferenciaRecusa(null);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    public String titlePanelTermoByTipoTransferencia() {
        if(TipoTransferencia.ORIGEM_CAR.equals(model.getTipoTransferencia())) {
            return "Atenção! O Termo de Transferência de Cotas de Reserva Ambiental Estadual " +
                 "Só será disponibilizado após a validação desta transferência por parte do ÓRGÃO AMBIENTAL.";
        } else if(TipoTransferencia.ORIGEM_PESSOA.equals(model.getTipoTransferencia())) {
            return "Atenção! O Termo de Transferência de Cotas de Reserva Ambiental Estadual " +
            "Só será disponibilizado após o aceite desta transferência por parte do transmitente das cotas.";
        }
        return null;
    }

    public String salvarRelatoriosTransferenciaCotasPessoaParaPessoa() {
        try{
            if (model.isPersistent()) {
                if (EnumSet.of(SituacaoTransferencia.ACEITA, SituacaoTransferencia.DOCUMENTACAORESPONDIDA)
                        .contains(model.getSituacaoTransferencia())) {
                    if (validaSalvarTermoTransferenciaCotas()) {
                        transferenciaCotasBO.salvarRelatoriosTransferenciaCotasPessoaParaPessoa
                                (model, CodigoDocumentoTCRAE.TRANSFERENCIA_TERMO, SituacaoTransferencia.DOCUMENTACAORESPONDIDA);
                        transferenciaCotasBO.enviaEmailTermoTransferenciaCotasPessoaParaPessoa(model,"car/templates/aceitepedidotransferenciaentrepessoas.html");
                        return viewDefaultRedirectMessageSave();
                    }
                }
            }
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        }catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public String getMotivoRecusaTransferenciaCotas() {
        return motivoRecusaTransferenciaCotas;
    }

    public void setMotivoRecusaTransferenciaCotas(String motivoRecusaTransferenciaCotas) {
        this.motivoRecusaTransferenciaCotas = motivoRecusaTransferenciaCotas;
    }

    public TransferenciaCotasTCRAE getTransferenciaRecusa() {
        return transferenciaRecusa;
    }

    public void setTransferenciaRecusa(TransferenciaCotasTCRAE transferenciaRecusa) {
        this.transferenciaRecusa = transferenciaRecusa;
    }

    public MovimentacaoCompensacao getMovimentacaoCompensacao() {
        return movimentacaoCompensacao;
    }

    public void setMovimentacaoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao) {
        this.movimentacaoCompensacao = movimentacaoCompensacao;
    }

    public void aceitarPedidoDeCompensacaoCAR(MovimentacaoCompensacao movimentacao) {
        try {
            if (validaSaldoCotasParaCompensacao(movimentacao)) {
                transferenciaCotasBO.aceitarPedidoDeCompensacaoCAR(movimentacao, security.getLoggedIn());
                facesUtil.addInfoMessage(null, "Pedido de Compensasão aceito com sucesso!");
                transferenciaCotasBO.enviaEmailAceiteRecusaPedidoCompensacao(model, movimentacao,
                        "car/templates/aceitepedidocompensacaotransferencia.html",
                        "ÓRGÃO AMBIENTAL::CAR - Aceite de Compensasão de Reserva Legal");
            } else {
                facesUtil.addWarningMessage(null, "Saldo de cotas insuficiente para aceitar esta Compensasão!");
            }
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        }catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    private boolean validaSaldoCotasParaCompensacao(MovimentacaoCompensacao movimentacao) {
        return transferenciaCotasBO.validaSePossuiSaldoSuficienteDeCotasParaCompensacao(model, movimentacao);
    }

    public boolean transacaoAtualNaoEhPendente(MovimentacaoCompensacao movimentacaoCompensacao){
        if(!SituacaoMovimentoCompensacao.PENDENTE.equals(movimentacaoCompensacao.getSituacaoMovimentoCompensacao())){
            return true;
        }
        return false;
    }

    public void recusarPedidoDeCompensacaoCAR() {
        try {
            if (!ObjectUtil.allNotNull(movimentacaoCompensacao)) {
                facesUtil.addErrorMessage(null,"Ocorreu um erro ao recusar o pedido de Compensasão para esta transferência.");
                return;
            }
            transferenciaCotasBO.recusarPedidoDeCompensacaoCAR(movimentacaoCompensacao, security.getLoggedIn(), this.motivoRecusaTransferenciaCotas);
            facesUtil.addInfoMessage(null, "Pedido de Compensasão recusado com sucesso!");
            transferenciaCotasBO.enviaEmailAceiteRecusaPedidoCompensacao(model, movimentacaoCompensacao,
                    "car/templates/recusapedidocompensacaotransferencia.html",
                    "ÓRGÃO AMBIENTAL::CAR - Recusa de Compensasão de Reserva Legal");
            limparDadosTransferencia();
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        }catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    private void limparDadosTransferencia() {
        this.transferenciaRecusa = null;
        this.movimentacaoCompensacao = null;
        this.motivoRecusaTransferenciaCotas = null;
    }

    @Override
    public String lazySearch() {
        DualListModel<SituacaoTransferencia> situacoes = getSituacoesDualList();
        if (situacoes.getTarget().size() > 0) {
            filters.put("situacoes", situacoes.getTarget());
        } else {
            filters.put("situacoes", EnumSet.allOf(SituacaoTransferencia.class));
        }
        return super.lazySearch();
    }

    @Override
    public void lazySearchList() throws Exception {
        this.isSearch = true;
        if (!filters.isEmpty()) {
            lazyList = new FilteredLazyDataModel<TransferenciaCotasTCRAE>(TransferenciaCotasTCRAE.class, transferenciaCotasBO, filters) {
                private static final long serialVersionUID = 1L;
                @Override
                public List<TransferenciaCotasTCRAE> load(int startingAt, int maxPerPage, String sortField,
                                           SortOrder sortOrder, Map<String, String> filtersNaoUtilizar) {
                    try {
                        datasource = transferenciaCotasBO.findAllTransferenciaCotasTCRAEByFilters(clazz, filters,
                                new DefaultSorting().sort(sortField, sortOrder.name()), new DefaultPaging(startingAt, maxPerPage));
                        if (getRowCount() == 0) {
                            setRowCount(transferenciaCotasBO.countAllTransferenciaCotasTCRAEByFilters(filters).intValue());
                        }
                        setPageSize(maxPerPage);
                    } catch (ClassNotFoundException e) {
                        throw new SGIErrorException("Erro ao executar a consulta. O tipo informado Não foi encontrado.");
                    }
                    return datasource;
                }
            };
        }
    }

    private void populaDualListSituacoesTransferencia() {
        try {
            situacoesSource.removeAll(Arrays.asList(SituacaoTransferencia.values()));
            situacoesTarget.removeAll(Arrays.asList(SituacaoTransferencia.values()));
            situacoesSource.addAll(Arrays.asList(SituacaoTransferencia.values()));
            situacoesDualList.setSource(situacoesSource);
            situacoesDualList.setTarget(situacoesTarget);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public DualListModel<SituacaoTransferencia> getSituacoesDualList() {
        try {
            if(situacoesDualList.getSource().isEmpty()) {
                situacoesSource.addAll(Arrays.asList(SituacaoTransferencia.values()));
            }
            situacoesDualList.setSource(situacoesSource);
            situacoesDualList.setTarget(situacoesTarget);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return situacoesDualList;
    }

    public void setSituacoesDualList(DualListModel<SituacaoTransferencia> situacoesDualList) {
        this.situacoesDualList = situacoesDualList;
    }

    public void onTransferSituacoes(TransferEvent event) {
        for(Object situacao : event.getItems()) {
            if (!situacoesTarget.contains(situacao)) {
                situacoesTarget.add((SituacaoTransferencia) situacao);
                situacoesSource.remove(situacao);
            } else {
                situacoesTarget.remove(situacao);
                situacoesSource.add((SituacaoTransferencia) situacao);
            }
        }
        situacoesDualList.setTarget(situacoesTarget);
    }

    public void clearFiltersAnaliseTransferencia() {
        this.isSearch = false;
        populaDualListSituacoesTransferencia();
        super.clearFilters();
    }

    public String viewDetailAnaliseTransferencia() {
        try {
            if (model == null || !model.isPersistent()) {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            } else {
                beginConversation();
                return "/car/analisecrae/transferencia/detail?faces-redirect=true";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void rastreamentoTransferencia() {
        this.transferenciaPai = null;
        adicionarNosPaisRastreamento(model);
    }

    public TreeNode adicionarNosPaisRastreamento(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        TreeNode no;
        if (transferenciaCotasTCRAE != null){
            if (transferenciaCotasTCRAE.getContaCorrentePessoaOrigem() != null) {
                TransferenciaCotasTCRAE transferenciaCotasTCRAEPai = transferenciaCotasBO.findTransferenciaCotasAntecessor(transferenciaCotasTCRAE
                        .getContaCorrentePessoaOrigem());
                if (transferenciaCotasTCRAEPai == null){
                    throw new SGIException("Erro na montagem da arvore de transferência");
                } else if (ObjectUtil.allNotNull(transferenciaCotasTCRAE) && transferenciaCotasTCRAE.getId().equals(model.getId())) {
                    List<TransferenciaCotasTCRAE> transferencias = transferenciaCotasBO.findTransferenciaCotasTCRAEByContaCorrentePessoaDestinoAndSituacoes(
                            model.getContaCorrentePessoaDestino(),
                            EnumSet.allOf(SituacaoTransferencia.class));
                    no = new DefaultTreeNode(transferenciaCotasTCRAE, adicionarNosPaisRastreamento(transferenciaCotasTCRAEPai));
                    adicionarNosFilhosRastreamento(transferencias, no);
                } else {
                    no = new DefaultTreeNode(transferenciaCotasTCRAE, adicionarNosPaisRastreamento(transferenciaCotasTCRAEPai));
                }
                return no;

            } else if (transferenciaCotasTCRAE.getContaCorrenteCarOrigem() != null){
                return new DefaultTreeNode(transferenciaCotasTCRAE, adicionarNosPaisRastreamento(null));
            }
        } else {
            TreeNode noRaiz = new DefaultTreeNode("Raiz", null);
            return this.transferenciaPai = noRaiz;
        }
        return null;
    }

    public void adicionarNosFilhosRastreamento(List<TransferenciaCotasTCRAE> transferencias, TreeNode transferenciaPai) {
        for (TransferenciaCotasTCRAE transferenciaCotasTCRAE : transferencias) {
            TreeNode no = new DefaultTreeNode(transferenciaCotasTCRAE, transferenciaPai);
            List<TransferenciaCotasTCRAE> transferenciaCotas = transferenciaCotasBO.
                    findTransferenciaCotasTCRAEByContaCorrentePessoaDestinoAndSituacoes(
                            transferenciaCotasTCRAE.getContaCorrentePessoaDestino(),
                            EnumSet.allOf(SituacaoTransferencia.class));
            adicionarNosFilhosRastreamento(transferenciaCotas, no);
        }
    }

    public TreeNode getTransferenciaPai() {
        return transferenciaPai;
    }

    public String redirectDefaulCRAE() {
        beginConversation();
        return "/car/analisecrae/default?faces-redirect=true";
    }
}
