package br.gov.ms.imasul.siriema.service.imp;

import br.gov.ms.imasul.siriema.client.FiscalizacaoServiceClient;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.service.AutenticacaoService;
import br.gov.ms.imasul.siriema.service.IFiscalizacaoService;
import feign.Feign;
import feign.Response;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.apache.commons.io.IOUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FiscalizacaoServiceImp implements IFiscalizacaoService {

    private AutenticacaoService autenticacaoService;
    private FiscalizacaoServiceClient fiscalizacaoClient;

    public FiscalizacaoServiceImp() {
        this.autenticacaoService = new AutenticacaoService();
        String url = HostClient.HOST_SGI_FISCALIZACAO_SERVICE;
        this.fiscalizacaoClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(FiscalizacaoServiceClient.class, url);
    }

    public byte[] downloadTermoApreensaoParalisacaoPorId(Integer id) throws IOException {
        String autenticacao = null;
        autenticacao = this.autenticacaoService.getTokenAutenticacaoSGI(getParamsSGIToken());
        if (autenticacao != null && !autenticacao.trim().equals("")) {
            Response termoApreensaoParalisacao = this.fiscalizacaoClient.downloadTermosById("Bearer " + autenticacao, id);
            if (termoApreensaoParalisacao == null || termoApreensaoParalisacao.status() != 200) {
                throw new RuntimeException("Erro ao gerar o Termo de Apreensão." + termoApreensaoParalisacao.reason());
            }
            return IOUtils.toByteArray(termoApreensaoParalisacao.body().asInputStream());
        }
        return null;
    }

    public void enviarEmailTermosById(Integer id) throws IOException {
        String autenticacao = null;
        autenticacao = this.autenticacaoService.getTokenAutenticacaoSGI(getParamsSGIToken());
        if (autenticacao != null && !autenticacao.trim().equals("")) {
            Response termoApreensaoParalisacao = this.fiscalizacaoClient.enviarEmailTermosById("Bearer " + autenticacao, id);
            if (termoApreensaoParalisacao == null || termoApreensaoParalisacao.status() != 200) {
                throw new RuntimeException("Erro ao gerar o Termo de Apreensão." + termoApreensaoParalisacao.reason());
            }
        }
    }

    private Map<String, String> getParamsSGIToken() {
        Map<String, String> params = new HashMap<>();
        params.put("client_id", HostClient.CLIENT_ID_FISCALIZACAO_SERVICE);
        params.put("client_secret", HostClient.SECRET_FISCALIZACAO_SERVICE);
        params.put("grant_type", "client_credentials");
        return params;
    }
}
