package br.gov.ms.imasul.siriema.client.imp;

import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.SiriemaGeoServiceTcraeClient;
import br.gov.ms.imasul.siriema.domain.CarAreaImovelTcrae;
import com.google.gson.Gson;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

import java.util.List;

public class SiriemaGeoServiceTcraeClientImp {

    private SiriemaGeoServiceTcraeClient geoTcraeClient;

    public SiriemaGeoServiceTcraeClientImp() {

        String urlGeoServiceEnpointTcrae = HostClient.HOSTGEO;

        this.geoTcraeClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(SiriemaGeoServiceTcraeClient.class, urlGeoServiceEnpointTcrae);
    }

    public String findAreaTcrae(Integer tcraeId) {
        List<CarAreaImovelTcrae> areasTcrae = geoTcraeClient.findAreaTcrae(tcraeId);

        return new Gson().toJson(areasTcrae);
    }
}
