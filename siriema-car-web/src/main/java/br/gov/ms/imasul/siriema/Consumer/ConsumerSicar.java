package br.gov.ms.imasul.siriema.Consumer;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.inject.Named;
import java.io.Serializable;

@Named
public class ConsumerSicar extends BaseConsumer<CAR> implements Serializable{

    public ConsumerSicar() {
        super("integracao-sicar/sicar");
    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(CAR.class);
        setPorta("9055");
    }

    @EnableClientResponseInterceptor
    public String gerarRecibo(Integer id) {
        String url = urlReciboSicar();
        try {
            return getConsumerUtil().getStringResultByExecuteGet(url, id,getPorta());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public String urlReciboSicar() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.emitirReciboSicar");
    }

}