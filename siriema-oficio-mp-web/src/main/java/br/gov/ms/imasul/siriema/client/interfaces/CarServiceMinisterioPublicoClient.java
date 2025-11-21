package br.gov.ms.imasul.siriema.client.interfaces;

import br.gov.ms.imasul.siriema.domain.wrapper.FilterCarWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.RespostaConsultaMinisterioPublico;
import feign.Headers;
import feign.Param;
import feign.RequestLine;

public interface CarServiceMinisterioPublicoClient {
    @RequestLine("POST /ministerio-publico/find")
    @Headers({
            "Authorization: Bearer {token}",
            "Content-Type: application/json"
    })
    RespostaConsultaMinisterioPublico consultarInformacoes(FilterCarWrapper filtros, @Param("token") String token);
}
