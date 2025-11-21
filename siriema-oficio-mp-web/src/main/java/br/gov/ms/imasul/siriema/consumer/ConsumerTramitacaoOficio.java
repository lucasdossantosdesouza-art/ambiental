package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.KeyValueWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.TramitacaoWrapper;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.Etapa;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
public class ConsumerTramitacaoOficio extends BaseConsumer<OficioMinisterioPublico> implements Serializable {

    @Inject
    private ConsumerUtil<KeyValueWrapper> consumerKeyValue;

    @Inject
    private ConsumerUtil<CentroInformacao> consumerCentroInformacao;

    public ConsumerTramitacaoOficio() {
        super("oficio-mp/tramitacao");
    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(OficioMinisterioPublico.class);
        consumerKeyValue.setClasse(KeyValueWrapper.class);
        consumerCentroInformacao.setClasse(CentroInformacao.class);
        setPorta("9057");
    }

    @EnableClientResponseInterceptor
    public OficioMinisterioPublico formalizar(TramitacaoWrapper tramitacaoWrapper) {
        try {
            return getConsumerUtil().getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoWrapper),
                    getUrlFormalizar(), getPorta());
        } catch (IOException e) {
            e.printStackTrace();
            return new OficioMinisterioPublico();
        } catch (Exception e) {
            e.printStackTrace();
            return new OficioMinisterioPublico();
        }
    }

    @EnableClientResponseInterceptor
    public OficioMinisterioPublico assumirOficioMinisterioPublico (TramitacaoWrapper tramitacaoWrapper) throws Exception {
        return getConsumerUtil().getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoWrapper),
            getUrlAssumir(), getPorta());
    }

    @EnableClientResponseInterceptor
    public OficioMinisterioPublico reterOficio(TramitacaoWrapper tramitacaoWrapper) throws Exception {
        return getConsumerUtil().getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoWrapper),
                getUrlReter(), getPorta());
    }

    @EnableClientResponseInterceptor
    public OficioMinisterioPublico tramitar(TramitacaoWrapper tramitacaoWrapper) throws Exception {
        return getConsumerUtil().getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoWrapper),
                getUrlTramitar(), getPorta());
    }

    @EnableClientResponseInterceptor
    public OficioMinisterioPublico responderOficio(TramitacaoWrapper tramitacaoWrapper) throws Exception {
        return getConsumerUtil().getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoWrapper),
                getUrlResponderOficio(), getPorta());
    }

    @EnableClientResponseInterceptor
    public List<CentroInformacao> getCentrosInformacaoByEtapa(Integer idEtapa) {
        try {
            return consumerCentroInformacao.getListResultByExecuteGetPathVariable(getConsumerUtil().serializeObject(idEtapa),
                    getUrlfindCentrosInformacaoByEtapa(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<CentroInformacao>();
        }
    }

    @EnableClientResponseInterceptor
    public List<CentroInformacao> getCentrosInformacaoForPreProcesso() {
        try {
            return consumerCentroInformacao.getListResultByExecuteGet(getUrlfindCentrosInformacaoForPreProcesso(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<CentroInformacao>();
        }
    }

    @EnableClientResponseInterceptor
    public List<KeyValueWrapper> getProximasEtapas(Etapa etapaAtual) {
        try {
            return consumerKeyValue.getListResultByExecuteGetPathVariable(etapaAtual.getId(), getUrlGetProximasEtapas(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<KeyValueWrapper>();
        }
    }

    @EnableClientResponseInterceptor
    public List<KeyValueWrapper> getCentrosInformacaoByEtapaKeyValue(Integer idEtapa) {
        try {
            String url = getUrlCentrosInformacaoByEtapaWrapper();
            return consumerKeyValue.getListResultByExecuteGetPathVariable(idEtapa, url, getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<KeyValueWrapper>();
        }
    }

    @EnableClientResponseInterceptor
    public List<KeyValueWrapper> getPessoasByCentroInformacao(CentroInformacao centroInformacao) {
        try {
            String url = getUrlPessoasByCentroInfromacao();
            return consumerKeyValue.getListResultByExecuteGetPathVariable(centroInformacao.getPkCentroInformacao(), url, getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<KeyValueWrapper>();
        }
    }

    @EnableClientResponseInterceptor
    public List<KeyValueWrapper> getPessoasByCentroInformacaoKeyValue(Integer idCentroInformacao) {
        try {
            String url = getUrlPessoasByCentroInfromacaoWrapper();
            return consumerKeyValue.getListResultByExecuteGetPathVariable(idCentroInformacao, url, getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @EnableClientResponseInterceptor
    public boolean validaTramitacaoByPessoaAndTramitacao(TramitacaoWrapper tramitacaoWrapper) throws Exception {
        return getConsumerUtil().getBooleanResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoWrapper), getUrlValidaTramitacaoByPessoaAndTramitacao(), getPorta());
    }

    @EnableClientResponseInterceptor
    public KeyValueWrapper getTipoEncaminhamentoByEtapa(Integer idEtapa) {
        try {
            String url = getUrlTipoEncaminhamentoByEtapa();
            return consumerKeyValue.getSingleResultByExecuteGetPathVariable(idEtapa, url, getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new KeyValueWrapper();
        }
    }

    public OficioMinisterioPublico getConcluirAnaliseOficio(TramitacaoWrapper tramitacaoWrapper) throws Exception {
        return getConsumerUtil().getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoWrapper),
                getUrlConcluirAnaliseOficio(), getPorta());

    }

    public void validaReterOficio(TramitacaoWrapper tramitacaoWrapper) throws Exception {
        getConsumerUtil().getNoResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoWrapper), getUrlValidaReterOficio(), getPorta());
    }

    private String getUrlFormalizar() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.formalizar");
    }

    private String getUrlAssumir() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.assumir");
    }

    private String getUrlGetProximasEtapas() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.getProximasEtapas");
    }

    private String getUrlCentrosInformacaoByEtapa() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findCentrosInformacaoByEtapa");
    }

    private String getUrlCentrosInformacaoByEtapaWrapper() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findCentrosInformacaoByEtapaWrapper");
    }

    private String getUrlPessoasByCentroInfromacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findPessoasByCentroInformacao");
    }

    private String getUrlPessoasByCentroInfromacaoWrapper() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findPessoasByCentroInfromacaoWrapper");
    }

    private String getUrlTipoEncaminhamentoByEtapa() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findTipoEncaminhamentoByEtapa");
    }


    public String getUrlfindCentrosInformacaoByEtapa() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findCentrosInformacaoByEtapa");
    }

    public String getUrlfindCentrosInformacaoForPreProcesso() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findCentrosInformacaoForEtapaPreProcesso");
    }

    public String getUrlReter() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.reter");
    }

    private String getUrlTramitar() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.tramitar");
    }

    private String getUrlResponderOficio() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.responderOficio");
    }

    public String getUrlConcluirAnaliseOficio() {
      return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.concluirAnaliseOficio");
    }

    public String getUrlValidaTramitacaoByPessoaAndTramitacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.validaTramitacaoByPessoaAndTramitacao");
    }

    public String getUrlValidaReterOficio() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.validaReterOficio");
    }

}
