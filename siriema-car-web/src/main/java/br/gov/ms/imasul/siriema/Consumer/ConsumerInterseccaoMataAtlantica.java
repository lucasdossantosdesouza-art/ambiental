package br.gov.ms.imasul.siriema.Consumer;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.entity.CAR;

import javax.annotation.PostConstruct;
import java.io.Serializable;

public class ConsumerInterseccaoMataAtlantica extends BaseConsumer<String> implements Serializable {


    public ConsumerInterseccaoMataAtlantica() {
        super("geo/carareaimovel");
    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(String.class);
        setPorta("9052");
    }

    public String getInterseccaoMataAtlantica(Integer id) {
        String url = urlInterseccaoMataAtlantica();
        try {
            return getConsumerUtil().getStringResultByExecuteGet(url, id, getPorta());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public String urlInterseccaoMataAtlantica() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findInterseccaoById");
    }

}
