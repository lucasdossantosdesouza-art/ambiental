package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.KeyValueWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.SolicitacaoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.TramitacaoSolicitacaoServicoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.TramitacaoSolicitacaoWrapper;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.SolicitacaoServico;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
public class ConsumerTramitacaoSolicitacao extends BaseConsumer<SolicitacaoServico> implements Serializable {

    @Inject
    private ConsumerUtil<KeyValueWrapper> consumerKeyValue;

    @Inject
    private ConsumerUtil<CentroInformacao> consumerCentroInformacao;

    @Inject
    private ConsumerUtil<SolicitacaoWrapper> consumerSolicitacaoWrapper;

    public ConsumerTramitacaoSolicitacao() {
        super("solicitacao/tramitacao");
    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(SolicitacaoServico.class);
        consumerKeyValue.setClasse(KeyValueWrapper.class);
        consumerCentroInformacao.setClasse(CentroInformacao.class);
        consumerSolicitacaoWrapper.setClasse(SolicitacaoWrapper.class);
        setPorta("9062");
    }

    @EnableClientResponseInterceptor
    public SolicitacaoServico formalizar(TramitacaoSolicitacaoServicoWrapper tramitacaoSolicitacaoServicoWrapper) {
        try {
            return getConsumerUtil().getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoSolicitacaoServicoWrapper),
                    getUrlFormalizar(), getPorta());
        } catch (IOException e) {
            e.printStackTrace();
            return new SolicitacaoServico();
        } catch (Exception e) {
            e.printStackTrace();
            return new SolicitacaoServico();
        }
    }

    @EnableClientResponseInterceptor
    public SolicitacaoWrapper assumir(TramitacaoSolicitacaoWrapper tramitacaoSolicitacaoWrapper) throws Exception {
        return consumerSolicitacaoWrapper.getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoSolicitacaoWrapper),
            getUrlAssumir(), getPorta());
    }

    @EnableClientResponseInterceptor
    public SolicitacaoWrapper reter(TramitacaoSolicitacaoWrapper tramitacaoSolicitacaoWrapper) throws Exception {
        return consumerSolicitacaoWrapper.getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoSolicitacaoWrapper),
                getUrlReter(), getPorta());
    }

    @EnableClientResponseInterceptor
    public SolicitacaoWrapper tramitar(TramitacaoSolicitacaoWrapper tramitacaoSolicitacaoWrapper) throws Exception {
        return consumerSolicitacaoWrapper.getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoSolicitacaoWrapper),
                getUrlTramitar(), getPorta());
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
    public List<CentroInformacao> getCentrosInformacaoForPreProcesso(Integer idFluxo) {
        try {
            return consumerCentroInformacao.getListResultByExecuteGetPathVariable(idFluxo, getUrlfindCentrosInformacaoForPreProcesso(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<CentroInformacao>();
        }
    }

    @EnableClientResponseInterceptor
    public List<KeyValueWrapper> getProximasEtapas(Integer idEtapa) {
        try {
            return consumerKeyValue.getListResultByExecuteGetPathVariable(idEtapa, getUrlGetProximasEtapas(), getPorta());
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
    public boolean validaTramitacaoByPessoaAndTramitacao(TramitacaoSolicitacaoWrapper tramitacaoSolicitacaoWrapper) throws Exception {
        return getConsumerUtil().getBooleanResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoSolicitacaoWrapper), getUrlValidaTramitacaoByPessoaAndTramitacao(), getPorta());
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

    public SolicitacaoServico getConcluirAnalise(TramitacaoSolicitacaoWrapper tramitacaoSolicitacaoWrapper) throws Exception {
        return getConsumerUtil().getSingleResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoSolicitacaoWrapper),
                getUrlConcluirAnaliseSolicitacaoServico(), getPorta());

    }

    public void validaReter(TramitacaoSolicitacaoServicoWrapper tramitacaoSolicitacaoServicoWrapper) throws Exception {
        getConsumerUtil().getNoResultByExecutePostJson(getConsumerUtil().serializeObject(tramitacaoSolicitacaoServicoWrapper), getUrlValidaReterSolicitacaoServico(), getPorta());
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
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.reterSolicitacao");
    }

    private String getUrlTramitar() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.tramitar");
    }

    public String getUrlConcluirAnaliseSolicitacaoServico() {
      return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.concluirAnaliseSolicitacaoServico");
    }

    public String getUrlValidaTramitacaoByPessoaAndTramitacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.validaTramitacaoByPessoaAndTramitacao");
    }

    public String getUrlValidaReterSolicitacaoServico() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.validaReterSolicitacaoServico");
    }

}
