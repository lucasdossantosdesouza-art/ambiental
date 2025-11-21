package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.wrapper.CarSolicitacaoWrapper;
import feign.Param;
import feign.RequestLine;

public interface ICarServiceSolicitacaoClient {

    @RequestLine("GET /interno/findCarByNumero/{numero}")
    CarSolicitacaoWrapper findCarByNumero(@Param("numero") String numero);
}
