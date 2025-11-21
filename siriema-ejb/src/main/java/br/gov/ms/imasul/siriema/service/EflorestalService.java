package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.feign.EflorestalClient;
import br.gov.ms.imasul.siriema.client.feign.GeoClient;
import br.gov.ms.imasul.siriema.wrapper.RespostaConsultaWrapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import feign.Feign;
import feign.Response;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EflorestalService implements Serializable {

    private AutenticacaoService autenticacaoService;

    private EflorestalClient eflorestalClient;
    private GeoClient geoClient;

    public EflorestalService() {
        this.autenticacaoService = new AutenticacaoService();
        String url = HostClient.HOST_SGI_EFLORESTAL_SERVICE;
        this.eflorestalClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(EflorestalClient.class, url);

        this.geoClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(GeoClient.class, HostClient.HOSTGEO);
    }

    public byte[] geraProcessoDigital(Integer idProcesso, boolean possuiIndice) throws IOException {
        //String autenticacao = this.autenticacaoService.getTokenAutenticacaoSGI(getParamsSGIToken());
        //if (autenticacao != null && !autenticacao.trim().equals("")) {
            Response processoDigital = this.eflorestalClient.geraProcessoDigital("Bearer " + "", idProcesso, possuiIndice);
            if (processoDigital == null || processoDigital.status() != 200) {
                throw new RuntimeException("Erro ao gerar processo digital." + processoDigital.reason());
            }
            return IOUtils.toByteArray(processoDigital.body().asInputStream());
        //}
        //return null;
    }

    public Object[]  geraImagemMapaLicenca(Integer idLicenca, Integer idCar, Integer idImovel, Integer idEmpreendimento) throws IOException {
        Response areasMapaLicencaPdf = this.geoClient.findAreasMapaLicencaPdf(idLicenca, idCar, idImovel, idEmpreendimento);
        if (areasMapaLicencaPdf == null || areasMapaLicencaPdf.status() != 200) {
            throw new RuntimeException("Erro ao gerar processo digital." + areasMapaLicencaPdf.reason());
        }
        Gson gson = new Gson();
        String mapaBytes = IOUtils.toString(areasMapaLicencaPdf.body().asInputStream());
        Object[] respostaResult = null;
        respostaResult = (Object[] ) gson.fromJson(mapaBytes, Object[].class);

        return  respostaResult;
    }

    public byte[] gerarDeclaracaoAtividadeIsenta(Integer id) throws IOException {
        String autenticacao = null;
        //autenticacao = this.autenticacaoService.getTokenAutenticacaoSGI(getParamsSGIToken());
        //if (autenticacao != null && !autenticacao.trim().equals("")) {
            Response declaracaoAtividadeIsenta = this.eflorestalClient.getDeclaracaoAtividaIsenta("Bearer " + "", id);
            if (declaracaoAtividadeIsenta == null || declaracaoAtividadeIsenta.status() != 200) {
                throw new RuntimeException("Erro ao gerar declaração de atividade isenta." + declaracaoAtividadeIsenta.reason());
            }
            return IOUtils.toByteArray(declaracaoAtividadeIsenta.body().asInputStream());
        //}
        //return null;
    }

    private Map<String, String> getParamsSGIToken() {
        Map<String, String> params = new HashMap<>();
        params.put("client_id", HostClient.CLIENT_ID_EFLORESTAL_SERVICE);
        params.put("client_secret", HostClient.SECRET_EFLORESTAL_SERVICE);
        params.put("grant_type", "client_credentials");
        return params;
    }
}
