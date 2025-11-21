package br.gov.ms.imasul.siriema.consumer;


import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.*;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.SolicitacaoServico;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class ConsumerSolicitacaoServicoInterno extends BaseConsumer<SolicitacaoWrapper> implements Serializable {

    @Inject
    private ConsumerUtil<SolicitacaoWrapper> consumerSolicitacaoWrapper;

    @Inject
    private ConsumerUtil<KeyValueWrapper> consumerKeyValue;

    @Inject
    private ConsumerUtil<DocumentoSolicitacaoWrapper> consumerUtilDocumentoInterno;

    @Inject
    private ConsumerUtil<CarSolicitacaoWrapper> consumerCar;

    @Inject
    private ConsumerUtil<PessoaFisicaWrapper> consumerPessoaFisica;

    public ConsumerSolicitacaoServicoInterno() {
        super("solicitacao/interno");
    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(SolicitacaoWrapper.class);
        consumerKeyValue.setClasse(KeyValueWrapper.class);
        consumerUtilDocumentoInterno.setClasse(DocumentoSolicitacaoWrapper.class);
        consumerSolicitacaoWrapper.setClasse(SolicitacaoWrapper.class);
        consumerCar.setClasse(CarSolicitacaoWrapper.class);
        consumerPessoaFisica.setClasse(PessoaFisicaWrapper.class);
        setPorta("9062");
    }

    public List<DocumentoSolicitacaoWrapper> getDocumentosBySolicitacao(SolicitacaoServico solicitacaoServico)
            throws Exception {
        String url = getUrlFindAnexosSolicitacao();
        return consumerUtilDocumentoInterno.getListResultByExecuteGetPathVariable(solicitacaoServico.getId(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<SolicitacaoWrapper> findNovasSolicitacoesSolicitacaoServico() throws Exception {
        String url = getUrlFindNovasSolicitacoes();
        return consumerSolicitacaoWrapper.getListResultByExecuteGet(url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<SolicitacaoWrapper> getListMinhaPauta(Pessoa pessoa) throws Exception {
        String url = getUrlMinhaPauta();
        return consumerSolicitacaoWrapper.getListResultByExecuteGetPathVariable(pessoa.getId(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<SolicitacaoWrapper> findPautaGeralSolicitacaoServico(Pessoa pessoa) throws Exception {
        String url = getUrlPautaGeralSolicitacaoServico();
        return consumerSolicitacaoWrapper.getListResultByExecuteGetPathVariable(pessoa.getPkPessoa(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<KeyValueWrapper> findEtapas() throws Exception {
        String url = getUrlFindEtapas();
        return consumerKeyValue.getListResultByExecuteGet(url, getPorta());
    }

    private String getUrlMinhaPauta() throws Exception {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.minhaPauta");
    }

    private String getUrlFindNovasSolicitacoes() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle()
                .getString("url.findNovasSolicitacoes");
    }

    @EnableClientResponseInterceptor
    public List<SolicitacaoWrapper> getListPesquisados(Pessoa pessoa) throws Exception {
        String url = getUrlPesquisados();
        return consumerSolicitacaoWrapper.getListResultByExecuteGetPathVariable(pessoa.getPkPessoa(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<KeyValueWrapper> findCentroInformacao() throws Exception {
        String url = getUrlFindCentroInformacaoWrapper();
        return consumerKeyValue.getListResultByExecuteGet(url, getPorta());
    }

    @EnableClientResponseInterceptor
    public SolicitacaoWrapper getDetalhesSolicitacao(SolicitacaoWrapper solicitacaoWrapper) throws Exception {
        return consumerSolicitacaoWrapper.getSingleResultByExecuteGetPathVariable(solicitacaoWrapper.getId(), getUrlDetalhesSolicitacao(), getPorta());
    }

    @EnableClientResponseInterceptor
    public SolicitacaoWrapper deferirAnaliseSolicitacao(SolicitacaoWrapper solicitacaoWrapper) throws Exception {
        String url = getUrlDeferirSolicitacao();
        return consumerSolicitacaoWrapper.getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(solicitacaoWrapper), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public SolicitacaoWrapper indeferirSolicitacao(SolicitacaoWrapper solicitacaoWrapper) throws Exception {
        String url = getUrlIndeferirSolicitacao();
        return consumerSolicitacaoWrapper.getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(solicitacaoWrapper), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public CarSolicitacaoWrapper findCarByNumero(String numero) throws Exception {
        String url = getUrlFindCarByNumero();
        return consumerCar.getSingleResultByExecuteGetPathVariable(numero, url, getPorta());
    }

    @EnableClientResponseInterceptor
    public PessoaFisicaWrapper findPessoaFisicaById(Integer id) throws Exception {
        String url = getUrlFindPessoaFisicaById();
        return consumerPessoaFisica.getSingleResultByExecuteGetPathVariable(id, url, getPorta());
    }

    private String getUrlFindPessoaFisicaById() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findPessoaFisicaById");
    }

    private String getUrlFindCarByNumero() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findCarByNumero");
    }

    private String getUrlPautaGeralSolicitacaoServico() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findPautaGeral");
    }

    public String getUrlPesquisados() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findPesquisados");
    }

    public String getUrlFindEtapas() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findEtapasOficioMinisterioPublicoWrapper");
    }

    public String getUrlFindCentroInformacaoWrapper() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findCentrosInformacaoWrapper");
    }

    public String getUrlFindAnexosSolicitacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findAnexosSolicitacao");
    }

    public String getUrlDetalhesSolicitacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.detalhesSolicitacao");
    }

    public String getUrlDeferirSolicitacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.deferirAnalise");
    }

    public String getUrlIndeferirSolicitacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.indeferirAnalise");
    }


    @EnableClientResponseInterceptor
    public List<DocumentoSolicitacaoWrapper> getDocumentosSolicitacaoBySolicitacao(Integer idSolicitacao)
            throws Exception {
        String url = getUrlFindDocumentosSolicitacao();
        return consumerUtilDocumentoInterno.getListResultByExecuteGetPathVariable(idSolicitacao, url, getPorta());
    }

    public String getUrlFindDocumentosSolicitacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findDocumentosSolicitacao");
    }

}
