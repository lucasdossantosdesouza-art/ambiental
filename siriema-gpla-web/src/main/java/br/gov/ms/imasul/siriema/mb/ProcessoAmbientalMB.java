package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.SituacaoProcessoDocumento;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import org.apache.commons.collections.CollectionUtils;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.*;

@Named
@ConversationScoped
public class ProcessoAmbientalMB extends BaseMB<Processo> {

    private Integer pessoaProcessoID;

    @Inject
    private FacesUtil facesUtil;

    @Inject
    private PessoaProcessoBO pessoaProcessoBO;

    @Inject
    private ProcessoBO processoBO;

    @Inject
    private ProcessoDocumentoBO processoDocumentoBO;

    @Inject
    private SecurityMB security;

    @EJB
    private IPessoaDocumentoBO pessoaDocumentoBO;

    @EJB
    private IEtapaBO etapaBO;

    @EJB
    IBaseBO<Documento> documentoBO;

    @Inject
    private CacheBO cacheBO;

    @Inject
    PendenciaProcessoBO pendenciaProcessoBO;

    private List<ProcessoDocumento> listProcessoAdministrativoDocumento = new ArrayList<ProcessoDocumento>();

    private Map<PessoaProcesso, List<ProcessoDocumento>> mapParticipesDocumento = new HashMap<PessoaProcesso, List<ProcessoDocumento>>();

    private List<PessoaProcesso> listParticipantes = new ArrayList<PessoaProcesso>();

    private List<Etapa> proximasEtapasList = new ArrayList<Etapa>();

    private List<Documento> documentos = new ArrayList<Documento>();

    private Documento documento = new Documento();

    private Etapa etapa;

    private String motivoRecusaFormar;

    private CentroInformacao setorSelected;

    private String caminhoArquivoVisualizador;

    @PostConstruct
    private void init(){
        getModel();
    }

    public Integer getPessoaProcessoID() {
        return pessoaProcessoID;
    }

    public void setPessoaProcessoID(Integer pessoaProcessoID) {
        this.pessoaProcessoID = pessoaProcessoID;
    }

    public PessoaProcesso findById(Integer id) {
        return pessoaProcessoBO.findById(PessoaProcesso.class,  id);
    }

    public void preRenderViewFormar() {
        if (!FacesUtil.isPostback() && pessoaProcessoID == null) {
            notificacaoLegado("Favor selecionar um item para esta operação. ", SGIException.Level.WARNING);
            return;
        }

        PessoaProcesso pessoaProcesso = findById(pessoaProcessoID);
        if(pessoaProcesso==null){
            notificacaoLegado("O processo para esta pessoa não existe. ", SGIException.Level.WARNING);
            return;
        }

        setModel(pessoaProcesso.getProcesso());
        if(CollectionUtils.isEmpty(listProcessoAdministrativoDocumento)) {
            listProcessoAdministrativoDocumento = new ArrayList<>(this.model.getProcessoAdministrativoDocumentos());
            removeProcessoDocumentoComPessoaGRF(listProcessoAdministrativoDocumento);

            this.mapParticipesDocumento.clear();
            setupMapParticipesDocumento();

            proximasEtapasList = etapaBO.getProximaEtapa(getModel().getCaminho().getEtapa());

            beginConversation();
        }

    }

    private void removeProcessoDocumentoComPessoaGRF(List<ProcessoDocumento> listProcessoAdministrativoDocumento) {

        Iterator<ProcessoDocumento> processoDocumentoIterator = listProcessoAdministrativoDocumento.iterator();

        while ( processoDocumentoIterator.hasNext() ) {
            ProcessoDocumento processoDocumento = processoDocumentoIterator.next();
            if(processoDocumento.getPessoaGRF() != null){
                processoDocumentoIterator.remove();
            }
        }
    }

    public void setupMapParticipesDocumento(){
        listParticipantes = processoBO.getProcessoAdministrativoParticipes(this.model);
        List<Pessoa> listPessoasDistinct = new ArrayList<Pessoa>();

        for(PessoaProcesso pap : listParticipantes) {
            if(!listPessoasDistinct.contains(pap.getPessoa())){
                listPessoasDistinct.add(pap.getPessoa());
                mapParticipesDocumento.put(pap, geraProcessoAdministrativoDocumentoByPessoa(pap.getPessoa()));
            }
        }
    }

    public List<ProcessoDocumento> geraProcessoAdministrativoDocumentoByPessoa(Pessoa pessoa){
        return processoDocumentoBO.findAllByProcessoAdministrativoAndExistsDocumentos(model, pessoa.getId());
    }

    private void notificacaoLegado(String message, SGIException.Level level ) {
        facesUtil.addLegacyMessage(message, level);
        FacesUtil.getNavigationHandler().performNavigation("/jsp/core/CloseWindow.jsp");
    }

    public void validaFormarProcesso(){
        try {

            if(getEtapa()==null){
                validacaoUtil.assertRequired(getEtapa(), "Etapa - Preenchimento obrigatório");
                return;
            }

            for(ProcessoDocumento pad : this.listProcessoAdministrativoDocumento){
                if(!pad.getStatus().equals(SituacaoProcessoDocumento.APROVADO)){
                    facesUtil.addWarningMessage(null, "Todos os documentos precisam ser aceitos antes de formar um processo.");
                    return;
                }
            }

            for(PessoaProcesso key : this.mapParticipesDocumento.keySet()) {
                for(ProcessoDocumento pad : this.mapParticipesDocumento.get(key)) {
                    if(!pad.getStatus().equals(SituacaoProcessoDocumento.APROVADO)){
                        facesUtil.addWarningMessage(null, "Todos os documentos precisam ser aceitos antes de formar um processo.");
                        return;
                    }
                }
            }

            if(model.getEmpreendimento().getCar() != null &&
                    !SituacaoCar.INSCRITO.equals(model.getEmpreendimento().getCar().getSituacaoCar())
                    && !SituacaoCar.PENDENTE.equals(model.getEmpreendimento().getCar().getSituacaoCar())
                    && !SituacaoCar.APROVADO.equals(model.getEmpreendimento().getCar().getSituacaoCar())){
                facesUtil.addWarningMessage(null, "Esse processo não pode ser formalizado, pois o CAR" +
                        " vinculado a ele não está nas situações \"Inscrito para Análise\", \"Pendente\" ou \"Regular\"." +
                        " Recuse a formalização e informe o requerente para ajustar a situação do CAR antes de continuar.");
                return;
            }

            processoBO.validaFormar(model);
            processoBO.save(model);
            
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return;
        }
    }

    public void setupInformacoesAnalise(){
        for(ProcessoDocumento processoDocumento : this.listProcessoAdministrativoDocumento){
            processoDocumento.setTecnico((PessoaFisica) security.getLoggedIn());
            processoDocumento.setStatus(SituacaoProcessoDocumento.APROVADO);
            processoDocumento.setDataRecebimento(new Date());
        }

        for(PessoaProcesso key : this.mapParticipesDocumento.keySet()) {
            for(ProcessoDocumento processoDocumento : this.mapParticipesDocumento.get(key)) {
                processoDocumento.setTecnico((PessoaFisica) security.getLoggedIn());
                processoDocumento.setDataRecebimento(new Date());
                processoDocumento.setStatus(SituacaoProcessoDocumento.APROVADO);
                processoDocumento.setPessoaGRF(key.getPessoa());
            }
        }
    }

    public void formarProcesso() {
        try {
            setupInformacoesAnalise();
            processoBO.formar(this.model, setorSelected, (PessoaFisica)security.getLoggedIn(), getEtapa(),
                    this.listProcessoAdministrativoDocumento, this.mapParticipesDocumento,FacesUtil.getRemoteAddr());
            cacheBO.clearCache();
            FacesUtil.getNavigationHandler().performNavigation(viewDefaultRedirect());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return;
        }
    }

    public void recusarFormarProcesso() throws Exception {
        try {
            validacaoUtil.assertRequired(this.motivoRecusaFormar, "Motivo da Recusa - Preenchimento Obrigatório");
            if(!validacaoUtil.isValid()){
                return;
            }
            processoBO.recusarFormar(this.model, motivoRecusaFormar, (PessoaFisica) security.getLoggedIn(),
                    this.listProcessoAdministrativoDocumento, this.mapParticipesDocumento);

            pendenciaProcessoBO.enviaEmailPendencia(model, motivoRecusaFormar, (PessoaFisica) security.getLoggedIn());
            motivoRecusaFormar = null;

            cacheBO.clearCache();

        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            facesUtil.addWarningMessage(null, e.getMessage());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return;
        }
    }

    public List<ProcessoDocumento> getListProcessoAdministrativoDocumento() {
        return listProcessoAdministrativoDocumento;
    }

    public void setListProcessoAdministrativoDocumento(List<ProcessoDocumento> listProcessoAdministrativoDocumento) {
        this.listProcessoAdministrativoDocumento = listProcessoAdministrativoDocumento;
    }

    public void aceitarTodosDocumentos() {
        for(ProcessoDocumento pad : this.listProcessoAdministrativoDocumento){
            pad.setStatus(SituacaoProcessoDocumento.APROVADO);
        }

        for(PessoaProcesso key : this.mapParticipesDocumento.keySet()) {
            for(ProcessoDocumento pad : this.mapParticipesDocumento.get(key)) {
                pad.setStatus(SituacaoProcessoDocumento.APROVADO);
            }
        }
    }

    public void recusarTodosDocumentos(){
        for(ProcessoDocumento pad : this.listProcessoAdministrativoDocumento){
            pad.setStatus(SituacaoProcessoDocumento.RECUSADO);
        }

        for(PessoaProcesso key : this.mapParticipesDocumento.keySet()) {
            for(ProcessoDocumento pad : this.mapParticipesDocumento.get(key)) {
                pad.setStatus(SituacaoProcessoDocumento.RECUSADO);
            }
        }
    }

    public List<Map.Entry<PessoaProcesso, List<ProcessoDocumento>>> getMapParticipesDocumento() {
        return new ArrayList<Map.Entry<PessoaProcesso, List<ProcessoDocumento>>>(this.mapParticipesDocumento.entrySet());
    }

    public void setMapParticipesDocumento(Map<PessoaProcesso, List<ProcessoDocumento>> mapParticipesDocumento) {
        this.mapParticipesDocumento = mapParticipesDocumento;
    }

    public List<PessoaProcesso> getListParticipantes() {
        return listParticipantes;
    }

    public void setListParticipantes(List<PessoaProcesso> listParticipantes) {
        this.listParticipantes = listParticipantes;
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

    public List<CentroInformacao> getSetores(){
        return etapaBO.getCentroInformacoes(model.getCaminho().getEtapa());
    }

    public Etapa getEtapa(){
        return etapa;
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public void aceitarDocumento(ProcessoDocumento documento){
        documento.setStatus(SituacaoProcessoDocumento.APROVADO);
//        listProcessoAdministrativoDocumento.set(listProcessoAdministrativoDocumento.indexOf(documento),documento);
    }

    public void recusarDocumento(ProcessoDocumento documento){
        documento.setStatus(SituacaoProcessoDocumento.RECUSADO);
//        listProcessoAdministrativoDocumento.set(listProcessoAdministrativoDocumento.indexOf(documento),documento);
    }

    public List<String> getArquivosProcessosAdministrativos(){
        List<String> arquivos = new ArrayList<>();
        for(ProcessoDocumento pad : this.listProcessoAdministrativoDocumento){
            arquivos.add(pad.getArquivo());
        }

        for(PessoaProcesso key : this.mapParticipesDocumento.keySet()) {
            for(ProcessoDocumento pad : this.mapParticipesDocumento.get(key)) {
                arquivos.add(pad.getArquivo());
            }
        }

        return arquivos;
    }

    public List<Etapa> getProximasEtapasList() {
        return proximasEtapasList;
    }

    public void setProximasEtapasList(List<Etapa> proximasEtapasList) {
        this.proximasEtapasList = proximasEtapasList;
    }

    public void setEtapa(Etapa etapa) {
        this.etapa = etapa;
    }

    public List<Documento> getDocumentos() {
        if(documentos == null || documentos.isEmpty()){
            documentos = documentoBO.findAll(Documento.class,"nome");
        }
        return documentos;
    }

    public void adicionaDocumentoNaListagemFormacao(){
        ProcessoDocumento processoDocumento = new ProcessoDocumento();
        processoDocumento.setStatus(SituacaoProcessoDocumento.PENDENTE);
        processoDocumento.setProcesso(model);
        processoDocumento.setDocumento(getDocumento());
        processoDocumento.setDataCriacao(new Date());
        processoDocumento.setPrioritarioOrdenacao(true);
        listProcessoAdministrativoDocumento.add(processoDocumento);
        setDocumento(null);
    }

    public Documento getDocumento() {
        return documento;
    }

    public void setDocumento(Documento documento) {
        this.documento = documento;
    }

    public void validaDocumento(){
        validacaoUtil.assertRequired(documento, "Documento - Preenchimento Obrigatório");
        if(!validacaoUtil.isValid()){
            return;
        }
    }
}
