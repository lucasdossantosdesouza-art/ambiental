package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.CarAreaImovelTcrae;
import feign.Param;
import feign.RequestLine;

import java.util.List;

public interface SiriemaGeoServiceTcraeClient {
    @RequestLine("GET /carareaimoveltcrae/findbytcrae/{tcraeId}")
    List<CarAreaImovelTcrae> findAreaTcrae(@Param("tcraeId") Integer tcrae);
}
