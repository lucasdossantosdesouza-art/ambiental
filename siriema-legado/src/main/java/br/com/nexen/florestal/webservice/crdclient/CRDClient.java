package br.com.nexen.florestal.webservice.crdclient;

import feign.*;

import java.util.Map;

public interface CRDClient {

    @RequestLine("GET /servicoscreditotributario/ConsultarUnidadeMonetaria")
    @Headers({
            "Usuario: usrwsimasul",
            "Senha: im@sul!"
    })
    Response consultarUnidadeMonetaria(@QueryMap Map<Object, String> params);
}
