package br.gov.ms.imasul.siriema.client.feign;

import feign.Headers;
import feign.Param;
import feign.RequestLine;
import feign.Response;

public interface EflorestalClient {

    @RequestLine("GET /processos/gerarprocessodigital/{idProcesso}?possuiIndice={possuiIndice}")
    @Headers({"Authorization: {token}"})
    Response geraProcessoDigital(@Param("token") String token,
                                 @Param("idProcesso") Integer idProcesso,
                                 @Param("possuiIndice") boolean possuiIndice);


    @RequestLine("GET /declaracao-atividade-isenta/download/{id}")
    @Headers({"Authorization: {token}"})
    Response getDeclaracaoAtividaIsenta(@Param("token") String token, @Param("id") Integer id);
}
