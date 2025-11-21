package br.gov.ms.imasul.siriema.client.imp;

import br.gov.ms.imasul.siriema.client.AutenticacaoCeurhClient;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.wrapper.AutenticacaoWrapper;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

import java.util.Map;


public class AutenticacaoCeurhClientImp {

    private AutenticacaoCeurhClient autenticacaoClient;

    public AutenticacaoCeurhClientImp() {
        String urlSGIToken = HostClient.HOST_SGI_TOKEN_OUTORGA_SERVICE;
        this.autenticacaoClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder ()).target(AutenticacaoCeurhClient.class, urlSGIToken);
    }

    public String getTokenAutenticacaoSGI(Map<String, String> params) {
        AutenticacaoWrapper autenticacaoWrapper = this.autenticacaoClient.autenticacaoSGIToken(params.get("client_id"), params.get("client_secret"),
                params.get("grant_type"));
        if (autenticacaoWrapper != null &&
                autenticacaoWrapper.getToken() != null) {
            return autenticacaoWrapper.getToken();
        }
        return null;
    }
}
