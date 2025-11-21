package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.ConsultaCarMinisterioPublicoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.ParametroCertificadoInscricaoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.ParametroCertificadoRegularidadeWrapper;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;

/**
 * Created by jcafure on 22/02/18.
 */
@Named
public class ConsumerParametroRelatorioCar extends BaseConsumer<OficioMinisterioPublico> implements Serializable {

    @Inject
    private ConsumerUtil<ParametroCertificadoInscricaoWrapper> parametroCertificadoInscricaoWrapperConsumerUtil;
    @Inject
    private ConsumerUtil<ParametroCertificadoRegularidadeWrapper> parametroCertificadoRegularidadeWrapperConsumerUtil;

    public ConsumerParametroRelatorioCar() {
        super("car/parametros-relatorio");
    }

    @PostConstruct
    public void init(){
        parametroCertificadoInscricaoWrapperConsumerUtil.setClasse(ParametroCertificadoInscricaoWrapper.class);
        parametroCertificadoRegularidadeWrapperConsumerUtil.setClasse(ParametroCertificadoRegularidadeWrapper.class);
    }

    public ParametroCertificadoInscricaoWrapper getParametroCertificadoInscricaoWrapper(ConsultaCarMinisterioPublicoWrapper car) throws Exception {
        String url = getUrlParametroCertificadoInscricaoWrapper();
        return parametroCertificadoInscricaoWrapperConsumerUtil.getSingleResultByExecuteGetPathVariable(car.getIdcar(), url, getPorta());
    }

    public ParametroCertificadoRegularidadeWrapper getParametroCertificadoRegularidadeWrapper(ConsultaCarMinisterioPublicoWrapper car) throws Exception {
        String url = getUrlParametroRegularidade();
        return parametroCertificadoRegularidadeWrapperConsumerUtil.getSingleResultByExecuteGetPathVariable(car.getId(), url, getPorta());
    }

    public String getUrlParametroCertificadoInscricaoWrapper(){
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.parametroscertificadoinscricaocar");
    }

    private String getUrlParametroRegularidade() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.parametroscertificadoregularidadecar");
    }

}
