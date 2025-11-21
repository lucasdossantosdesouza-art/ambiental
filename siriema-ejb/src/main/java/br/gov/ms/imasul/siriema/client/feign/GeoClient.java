package br.gov.ms.imasul.siriema.client.feign;


import feign.Param;
import feign.RequestLine;
import feign.Response;

public interface GeoClient {

    @RequestLine("GET /dados-licenca-relatorio/pdfLicenca/{idLicenca}/{idCar}/{idImovel}/{IdEmprendimento}")
    Response findAreasMapaLicencaPdf(
                                 @Param("idLicenca") Integer idLicenca,
                                 @Param("idCar") Integer idCar,
                                 @Param("idImovel") Integer idImovel,
                                 @Param("IdEmprendimento") Integer IdEmprendimento);
}
