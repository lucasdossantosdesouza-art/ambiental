package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.annotation.ConsumerResourceBundle;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ResourceBundle;

@Named
public class ConsumerTransparenciaPortariaOutorga implements Serializable {

    @Inject
    @ConsumerResourceBundle
    private ResourceBundle consumerBundle;

    public String createServerName() {
        String hostDev = consumerBundle.getString("hostPortalTransparenciaDev");
        if (hostDev == null || hostDev.isEmpty()) {
            return consumerBundle.getString("hostPortalTransparencia");
        }
        return hostDev;
    }

}