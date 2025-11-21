package br.gov.ms.imasul.siriema.produces;

import org.apache.cxf.jaxrs.client.WebClient;

import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;

@SessionScoped
public class ClientRestInject implements Serializable {

    private WebClient client;

    @PostConstruct
    public void init(){
        ClientRestFactory clientRestFactory = new ClientRestFactory();
        client = clientRestFactory.client();
    }

    public WebClient getClient() {
        if (client == null){
            init();
        }
        return client;
    }
}
