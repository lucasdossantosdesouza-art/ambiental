package br.gov.ms.imasul.siriema.consumer;


import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.DocumentoAnexadoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.KeyValueWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.DetalhesWrapper;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

@Named
public class ConsumerOficioMinisterioPublicoInterno extends BaseConsumer<OficioMinisterioPublico> implements Serializable {

    @Inject
    private ConsumerUtil<OficioMinisterioPublico> consumerUtil;
    @Inject
    private ConsumerUtil<KeyValueWrapper> consumerKeyValue;
    @Inject
    private ConsumerUtil<DocumentoAnexadoWrapper> consumerUtilDocumentoInterno;
    @Inject
    private ConsumerUtil<DetalhesWrapper> consumerUtilDetalhes;

    public ConsumerOficioMinisterioPublicoInterno() {
        super("oficio-mp/interno");
    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(OficioMinisterioPublico.class);
        consumerKeyValue.setClasse(KeyValueWrapper.class);
        consumerUtilDocumentoInterno.setClasse(DocumentoAnexadoWrapper.class);
        consumerUtilDetalhes.setClasse(DetalhesWrapper.class);
        setPorta("9057");
    }

    public List<DocumentoAnexadoWrapper> getAnexosOficioByOficio(OficioMinisterioPublico oficio)
            throws Exception  {
        String url = getUrlFindAnexosOficio();
        return consumerUtilDocumentoInterno.getListResultByExecuteGetPathVariable(oficio.getId(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<OficioMinisterioPublico> findNovasSolicitacoesOficio() throws Exception {
        String url = getUrlFindNovasSolicitacoes();
        return consumerUtil.getListResultByExecuteGet(url,getPorta());
    }

    @EnableClientResponseInterceptor
    public List<OficioMinisterioPublico> findOficiosComDiligencias(Integer idOficio) throws Exception {
        String url = getUrlFindOficiosComDiligencias();
        return consumerUtil.getListResultByExecuteGetPathVariable(idOficio, url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<OficioMinisterioPublico> getListMinhaPauta(Pessoa pessoa) throws Exception {
        String url = getUrlMinhaPauta();
        return consumerUtil.getListResultByExecuteGetPathVariable(pessoa.getId(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<OficioMinisterioPublico> findPautaGeralOficio(Pessoa pessoa) throws Exception {
        String url = getUrlPautaGeralOficio();
        return consumerUtil.getListResultByExecuteGetPathVariable(pessoa.getPkPessoa(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<KeyValueWrapper> findEtapas() throws Exception {
        String url = getUrlFindEtapas();
        return consumerKeyValue.getListResultByExecuteGet(url, getPorta());
    }

    @EnableClientResponseInterceptor
    public DetalhesWrapper getDetalhesAnaliseOficio(OficioMinisterioPublico oficio) throws Exception {
        return consumerUtilDetalhes.getSingleResultByExecuteGetPathVariable(oficio.getId(), getUrlDetalhesAnalise(), getPorta());
    }

    private String getUrlMinhaPauta() throws Exception {
        return getUrlRoot() + getController() + "/" + getConsumerUtil()
                .getConsumerBundle().getString("url.getPauta");
    }

    private String getUrlFindNovasSolicitacoes() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle()
                .getString("url.findNovasSolicitacoesDeOficio");
    }

    private String getUrlFindOficiosComDiligencias() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle()
                .getString("url.findOficiosComDiligencias");
    }

    private String getUrlPautaGeralOficio() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findPautaGeral");
    }

    @EnableClientResponseInterceptor
    public List<OficioMinisterioPublico> getListPesquisados(Pessoa pessoa) throws Exception {
        String url = getUrlPesquisados();
        return consumerUtil.getListResultByExecuteGetPathVariable(pessoa.getPkPessoa(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<KeyValueWrapper> findCentroInformacao() throws Exception {
        String url = getUrlFindCentroInformacaoWrapper();
        return consumerKeyValue.getListResultByExecuteGet(url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<OficioMinisterioPublico> findByFilters(Map<String, Object> filters) throws Exception {
        String url = getUrlFindByFilters();
        return consumerUtil.getListResultByExecutePostMapObject(filters, url, getPorta());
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

    public String getUrlFindByFilters() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findByFilters");

    }
    public String getUrlFindAnexosOficio() {
        return getUrlRoot() +getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findAnexosOficio");
    }

    public String getUrlDetalhesAnalise() {
        return getUrlRoot() +getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.detalhes");
    }

}
