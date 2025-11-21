package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.ConsultaCarMinisterioPublicoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.FilterCarWrapper;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class ConsumerConsultaCarMinisterioPublico extends BaseConsumer<ConsultaCarMinisterioPublicoWrapper> implements Serializable{

    @Inject
    private ConsumerUtil<ConsultaCarMinisterioPublicoWrapper> consumerConsultaCarMP;

    public ConsumerConsultaCarMinisterioPublico() {
        super("car/car-mp");
    }

    @PostConstruct
    public void init(){
        setConsumerUtil(consumerConsultaCarMP);
        consumerUtil.setClasse(ConsultaCarMinisterioPublicoWrapper.class);
        consumerConsultaCarMP.setClasse(ConsultaCarMinisterioPublicoWrapper.class);
        setPorta("9057");
    }

    @EnableClientResponseInterceptor
    public List<ConsultaCarMinisterioPublicoWrapper> findCarsByFilters(FilterCarWrapper filterCarWrapper) throws Exception {

        return consumerConsultaCarMP.getListResultByExecutePostObject(filterCarWrapper, getUrlFindCarByFilter(), getPorta());
    }

    public String getUrlFindCarByFilter() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findCarByFilters");
    }


}
