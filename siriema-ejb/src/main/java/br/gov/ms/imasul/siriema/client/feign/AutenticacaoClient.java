package br.gov.ms.imasul.siriema.client.feign;

import br.gov.ms.imasul.siriema.wrapper.AutenticacaoWrapper;
import feign.Body;
import feign.Headers;
import feign.Param;
import feign.RequestLine;

public interface AutenticacaoClient {

    @RequestLine("POST /")
    @Headers({ "Content-Type: application/x-www-form-urlencoded",
               "Content-Length: 0" })
    @Body("client_id={client_id}&client_secret={client_secret}&grant_type={grant_type}")
    AutenticacaoWrapper autenticacaoSGIToken(@Param("client_id") String clientId,
                                             @Param("client_secret") String clientSecret,
                                             @Param("grant_type") String grantType);
}