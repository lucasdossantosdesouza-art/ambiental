package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.feign.AutenticacaoClient;
import br.gov.ms.imasul.siriema.wrapper.AutenticacaoWrapper;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

import java.io.Serializable;
import java.util.Map;

public class AutenticacaoService implements Serializable {

    private AutenticacaoClient autenticacaoClient;

    public AutenticacaoService() {
        String urlSGIToken = HostClient.HOST_SGI_TOKEN;
        this.autenticacaoClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(AutenticacaoClient.class, urlSGIToken);
    }

    public String getTokenAutenticacaoSGI(Map<String, String> params) {
        AutenticacaoWrapper autenticacaoWrapper = this.autenticacaoClient.
                autenticacaoSGIToken(params.get("client_id"), params.get("client_secret"),
                params.get("grant_type"));
        if (autenticacaoWrapper != null) {
            if(autenticacaoWrapper.getToken() != null) {
                return autenticacaoWrapper.getToken();
            }
        }
        return null;
    }
}
