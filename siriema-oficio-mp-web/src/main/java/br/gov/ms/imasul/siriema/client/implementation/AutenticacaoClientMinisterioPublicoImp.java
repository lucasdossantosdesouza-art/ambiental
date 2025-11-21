package br.gov.ms.imasul.siriema.client.implementation;

import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.interfaces.AutenticacaoClient;
import br.gov.ms.imasul.siriema.domain.wrapper.AutenticacaoWrapper;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

import javax.inject.Named;

@Named
public class AutenticacaoClientMinisterioPublicoImp {

    private AutenticacaoClient client;

    public AutenticacaoClientMinisterioPublicoImp() {
        String urlTokenSgi = HostClient.HOST_SGI_TOKEN;

        this.client = Feign.builder()
                .encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder())
                .target(AutenticacaoClient.class, urlTokenSgi);
    }

    String obterTokenDeAutenticacao() {
        AutenticacaoWrapper wrapper = this.client.autenticacaoTokenSgi(
                HostClient.CLIENT_ID_CAR_SERVICE,
                HostClient.SECRET_CAR_SERVICE,
                "client_credentials"
        );

        if (wrapper == null || wrapper.getToken() == null) {
            return null;
        }

        return wrapper.getToken();
    }

}
