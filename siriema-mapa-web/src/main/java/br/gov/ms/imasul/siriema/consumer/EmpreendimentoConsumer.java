package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.inject.Inject;
import javax.inject.Named;
import javax.naming.NamingException;
import java.io.Serializable;

import static br.gov.ms.imasul.siriema.util.cdi.CDIServiceLocator.getBeanManager;

@Named
public class EmpreendimentoConsumer extends BaseConsumer<String> implements Serializable {

    @Inject
    private ConsumerUtil<String> consumerUtil;

    public EmpreendimentoConsumer() {
        super(HostClient.HOSTGEO.contains( "porta" )?( "/empreendimento" ):"geo/empreendimento" );

    }

    @PostConstruct
    public void init(){
        consumerUtil = getBean();
        setConsumerUtil(consumerUtil);
        consumerUtil.setClasse(String.class);
    }

    public ConsumerUtil getBean() {
        String bean = "consumerUtil";
        BeanManager bm = null;
        try {
            bm = getBeanManager();
            Bean mb = bm.getBeans(bean).iterator().next();
            CreationalContext ctx = bm.createCreationalContext(mb);
            return (ConsumerUtil) bm.getReference(mb, mb.getBeanClass(), ctx);
        } catch (NamingException e) {
            e.printStackTrace();
        }
        return null;
    }

    /*public String findEmpreendimento(Long gid) throws Exception {
        String url = getUrlfindByIdCategoria();
        return consumerUtil.getStringResultByExecuteGet(url, gid);
    }*/

    public String getUrlfindByIdCategoria() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findEmpreendimento");
    }

}
