package br.gov.ms.imasul.siriema.produces;

import org.apache.cxf.jaxrs.client.WebClient;

import javax.faces.application.Application;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.ResourceBundle;

public class ClientRestFactory implements Serializable {

    private WebClient client;
    private ResourceBundle consumerBundle;
    private FacesContext context;
    private Application app;

    private void buildDependencies() {
        try{
            context = FacesContext.getCurrentInstance();
            app = context.getApplication();
            consumerBundle = app.getResourceBundle(context, "consumer");
            client = WebClient.create(getHost());
        }catch (Exception e){
            return;
        }
    }

    public WebClient client() {
        if (client == null){
            buildDependencies();
        }
        return client;
    }

    public String getHost() {
        String hostDev = consumerBundle.getString("hostMicroservicoDev");
        if (hostDev.isEmpty()) {
            return consumerBundle.getString("hostMicroservico");
        }
        return hostDev;
    }
}
