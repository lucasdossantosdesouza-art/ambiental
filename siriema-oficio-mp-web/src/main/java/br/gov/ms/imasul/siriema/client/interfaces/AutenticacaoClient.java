package br.gov.ms.imasul.siriema.client.interfaces;

import br.gov.ms.imasul.siriema.domain.wrapper.AutenticacaoWrapper;
import feign.*;

public interface AutenticacaoClient {
    @RequestLine("POST /")
    @Headers({
            "Content-Type: application/x-www-form-urlencoded"
    })
    @Body("client_id={client_id}&client_secret={client_secret}&grant_type={grant_type}")
    AutenticacaoWrapper autenticacaoTokenSgi(@Param("client_id") String clientId,
                                  @Param("client_secret") String clientSecret,
                                  @Param("grant_type") String grantType);
}
