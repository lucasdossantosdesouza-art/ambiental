package br.gov.ms.imasul.siriema.client.imp;

import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.SiriemaGeoServiceClient;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.wrapper.CarAreaImovelWrapper;
import br.gov.ms.imasul.siriema.wrapper.EmpreendimentoWrapper;
import br.gov.ms.imasul.siriema.wrapper.ImovelWrapper;
import com.google.gson.Gson;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.apache.log4j.Logger;

import java.util.List;

public class SiriemaGeoServiceClientImp {

    private String URI_MICRO_SERVICE;

    private static Logger logger = Logger.getRootLogger();

    private SiriemaGeoServiceClient siriemaGeoServiceClient;

    public SiriemaGeoServiceClientImp() {
        URI_MICRO_SERVICE = HostClient.HOSTGEO;
        logger.debug(URI_MICRO_SERVICE);
    }

    public String findEmpreendimento(Integer empreendimentoId, Boolean isCar) throws Exception {
        logger.debug("URI para o microserviço = " + URI_MICRO_SERVICE);
        siriemaGeoServiceClient = getGeoServiceClient();
        List<EmpreendimentoWrapper> empreendimentoWrapper = siriemaGeoServiceClient.findEmpreendimento(empreendimentoId, isCar);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(new Gson().toJsonTree(empreendimentoWrapper).toString());
        return stringBuilder.toString();
    }

    public String findAreaImovel(Integer id, GrupoAreaImovel grupo) {
        logger.debug("URI para o microserviço = " + URI_MICRO_SERVICE);
        siriemaGeoServiceClient = getGeoServiceClient();
        List<CarAreaImovelWrapper> areasImoveis = siriemaGeoServiceClient.findAreaImovel(id, grupo.getCodigo());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(new Gson().toJsonTree(areasImoveis).toString());
        return stringBuilder.toString();
    }

    public String findAreaImovelLincenciamento(Integer id, Integer projecao) {
        logger.debug("URI para o microserviço = " + URI_MICRO_SERVICE);
        siriemaGeoServiceClient = getGeoServiceClient();
        List<ImovelWrapper> areasImoveis = siriemaGeoServiceClient.findAreaImovelLicenciamento(id,projecao);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(new Gson().toJsonTree(areasImoveis).toString());
        return stringBuilder.toString();
    }

    public String findAreaRecomposicao(Integer id) {
        logger.debug("URI para o microserviço = " + URI_MICRO_SERVICE);
        siriemaGeoServiceClient = getGeoServiceClient();
        List<CarAreaImovelWrapper> areasImoveis = siriemaGeoServiceClient.findAreaImovelRecomposicao(id);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(new Gson().toJsonTree(areasImoveis).toString());
        return stringBuilder.toString();
    }

    private SiriemaGeoServiceClient getGeoServiceClient() {
        siriemaGeoServiceClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(SiriemaGeoServiceClient.class, URI_MICRO_SERVICE);
        return siriemaGeoServiceClient;
    }

    public String findAreaByConflito(Integer carId, Integer carConflito) {
        logger.debug("URI para o microserviço = " + URI_MICRO_SERVICE);
        siriemaGeoServiceClient = getGeoServiceClient();
        List<CarAreaImovelWrapper> conflitoImovelWrappers = siriemaGeoServiceClient.findAreaByConflito(carId, carConflito);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(new Gson().toJsonTree(conflitoImovelWrappers).toString());
        return stringBuilder.toString();
    }
}
