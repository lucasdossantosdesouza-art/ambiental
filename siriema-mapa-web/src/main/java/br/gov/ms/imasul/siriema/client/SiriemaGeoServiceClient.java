package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.wrapper.CarAreaImovelWrapper;
import br.gov.ms.imasul.siriema.wrapper.EmpreendimentoWrapper;
import br.gov.ms.imasul.siriema.wrapper.ImovelWrapper;
import feign.Param;
import feign.RequestLine;

import java.util.List;

public interface SiriemaGeoServiceClient {
    @RequestLine("GET /empreendimento/findEmpreendimento/{empreendimentoId}/{isCar}")
    List<EmpreendimentoWrapper> findEmpreendimento(@Param("empreendimentoId") Integer empreendimentoId,
                                                   @Param("isCar") Boolean isCar);

    @RequestLine("GET /carareaimovel/findbycarandgrupo/{id}/{grupo}")
    List<CarAreaImovelWrapper> findAreaImovel(@Param("id") Integer id, @Param("grupo") Integer grupo);

    @RequestLine("GET /carareaimovelrecomposicao/areasDeRecomposicaoByFeicao/{idCar}")
    List<CarAreaImovelWrapper> findAreaImovelRecomposicao(@Param("idCar") Integer id);

    @RequestLine("GET /carareaimovel/findGeoConflito/{idCar}/{idCarConflito}")
    List<CarAreaImovelWrapper> findAreaByConflito(@Param("idCar") Integer carId, @Param("idCarConflito") Integer carConflito);

    @RequestLine("GET /areaimovellicenciamento/findbyimovel/{id}/{projecao}")
    List<ImovelWrapper> findAreaImovelLicenciamento(@Param("id") Integer id, @Param("projecao")Integer projecao);
}
