package br.gov.ms.imasul.siriema.client;

import feign.Headers;
import feign.Param;
import feign.RequestLine;
import feign.Response;

public interface FiscalizacaoServiceClient {

    @RequestLine("GET /fiscalizacaotransparencia/download/{codigoSeguranca}/{numero}")
    @Headers({"Authorization: {token}"})
    Response gerarRelatorioDeFiscalizacao(@Param("token") String token, @Param("codigoSeguranca") String codigoSeguranca,
                                          @Param("numero") String numero);


    @RequestLine("GET /termos/download/{id}")
    @Headers({"Authorization: {token}"})
    Response downloadTermosById(@Param("token") String token, @Param("id") Integer id);

    @RequestLine("GET /termos/email/{id}")
    @Headers({"Authorization: {token}"})
    Response enviarEmailTermosById(@Param("token") String token, @Param("id") Integer id);

    @RequestLine("GET /autos/email/{id}")
    @Headers({"Authorization: {token}"})
    Response enviarEmailAuto(@Param("token") String token, @Param("id") Integer id);

    @RequestLine("GET /notificacoes/email/{id}")
    @Headers({"Authorization: {token}"})
    Response enviarEmailNotificacao(@Param("token") String token, @Param("id") Integer id);

    @RequestLine("GET /laudos/email/{id}")
    @Headers({"Authorization: {token}"})
    Response enviarEmailLaudo(@Param("token") String token, @Param("id") Integer id);
}
