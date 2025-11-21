package br.gov.ms.imasul.siriema.produces;

import br.gov.ms.imasul.siriema.annotation.ConsumerObjMapper;
import br.gov.ms.imasul.siriema.annotation.ConsumerResourceBundle;
import br.gov.ms.imasul.siriema.annotation.ConsumerRestInject;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.enterprise.context.SessionScoped;
import javax.enterprise.inject.Produces;
import javax.faces.application.Application;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import java.io.Serializable;
import java.util.ResourceBundle;

@SessionScoped
public class ConsumerUtilFactory implements Serializable {

    protected ResourceBundle resourceBundle;

    protected ObjectMapper objMapper;

    @Inject
    protected ClientRestInject clientRestInject;

    @Produces
    @ConsumerResourceBundle
    public ResourceBundle resourceBundle() {
        if (resourceBundle == null) {
            this.resourceBundle = buildResourceBundle();
        }
        return resourceBundle;
    }

    @Produces
    @ConsumerRestInject
    public ClientRestInject clientRestInject(){
        if (clientRestInject == null){
            clientRestInject = new ClientRestInject();
        }
        return clientRestInject;
    }

    @Produces
    @ConsumerObjMapper
    public ObjectMapper objMapper(){
        if (objMapper == null){
            objMapper = new ObjectMapper();
            objMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        }
        return objMapper;
    }

    private ResourceBundle buildResourceBundle() {
        FacesContext context = FacesContext.getCurrentInstance();
        Application app = context.getApplication();
        return app.getResourceBundle(context, "consumer");
    }

}
