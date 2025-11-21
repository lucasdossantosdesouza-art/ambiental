package br.gov.ms.imasul.siriema.client.imp;

import br.gov.ms.imasul.siriema.client.*;
import br.gov.ms.imasul.siriema.wrapper.AutenticacaoWrapper;
import feign.Feign;
import feign.jackson.*;

import javax.inject.Named;
import java.util.Map;

@Named
public class AutenticacaoClientImp {

    private AutenticacaoClient autenticacaoClient;

    public AutenticacaoClientImp() {
        String urlSGIToken = HostClient.HOST_SGI_TOKEN;
        this.autenticacaoClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(AutenticacaoClient.class, urlSGIToken);
    }

    public String getTokenAutenticacaoSGI(Map<String, String> params) {
        AutenticacaoWrapper autenticacaoWrapper = this.autenticacaoClient.autenticacaoSGIToken(params.get("client_id"),
                params.get("client_secret"), params.get("grant_type"));
        if (autenticacaoWrapper != null && autenticacaoWrapper.getToken() != null) {

            return autenticacaoWrapper.getToken();
        }
        return null;
    }
}
