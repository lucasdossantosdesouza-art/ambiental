package br.com.nexen.florestal.webservice.daemswebserviceclient;

import feign.*;

public interface DaemsWebServiceClient {

    @RequestLine("GET /ConsultaValorUAM?mes={mes}&ano={ano}")
    Response consultarValorUAM(@Param("mes") String mes, @Param("ano") String ano);

    @RequestLine("GET /ConsultaValorUFERMS?data={data}")
    Response consultarValorUFERMS(@Param("data") String dataFormatada);

    @RequestLine("GET /ConsultaDaems_Numero?numeroDaems={numeroDocumento}")
    Response consultaDAEMSNumero(@Param("numeroDocumento") String numeroDocumento);

    @RequestLine("POST /ObterDAEMSEmFormatoBinarioNOVO")
    @Headers({
            "Content-Type: application/x-www-form-urlencoded",
            "Content-Length: 0"
    })
    @Body("numeroDaems={numeroDaems}")
    Response obterDAEMSEmFormatoBinario(@Param("numeroDaems") String numeroDaems);

    @RequestLine("POST /ObterTributo515Siriema")
    @Headers({
            "Content-Type: application/x-www-form-urlencoded",
            "Content-Length: 0"
    })
    @Body("nome={nome}" +
          "&numeroIdentificacao={numeroIdentificacao}" +
          "&referencia={referencia}" +
          "&vencimento={vencimento}" +
          "&pagamento={pagamento}" +
          "&valorJuros={valorJuros}" +
          "&valorPrincipal={valorPrincipal}" +
          "&valorMulta={valorMulta}" +
          "&historicos={historicos}" +
          "&opcao={opcao}" +
          "&usuario={usuario}" +
          "&senha={senha}")
    Response obterTributos515Siriema(
            @Param("nome") String nome,
            @Param("numeroIdentificacao") String numeroIdentificacao,
            @Param("referencia") String referencia,
            @Param("vencimento") String vencimento,
            @Param("pagamento") String pagamento,
            @Param("valorJuros") String valorJuros,
            @Param("valorPrincipal") String valorPrincipal,
            @Param("valorMulta") String valorMulta,
            @Param("historicos") String historicos,
            @Param("opcao") String opcao,
            @Param("usuario") String usuario,
            @Param("senha") String senha);

    @RequestLine("POST /ObterTributo518")
    @Headers({
            "Content-Type: application/x-www-form-urlencoded",
            "Content-Length: 0"
    })
    @Body("inscricaoEstadual={inscricaoEstadual}" +
            "&cnpj={cnpj}" +
            "&nomeContribuinte={nomeContribuinte}" +
            "&dataVencimento={dataVencimento}" +
            "&dataReferencia={dataReferencia}" +
            "&dataPagamento={dataPagamento}" +
            "&valorPrincipal={valorPrincipal}" +
            "&historico1={historico1}" +
            "&historico2={historico2}" +
            "&historico3={historico3}" +
            "&historico4={historico4}" +
            "&historico5={historico5}" +
            "&opcao={opcao}" +
            "&usuario={usuario}" +
            "&senha={senha}")
    Response obterTributos518(
            @Param("inscricaoEstadual") String inscricaoEstadual,
            @Param("cnpj") String cnpj,
            @Param("nomeContribuinte") String nomeContribuinte,
            @Param("dataVencimento") String dataVencimento,
            @Param("dataReferencia") String dataReferencia,
            @Param("dataPagamento") String dataPagamento,
            @Param("valorPrincipal") String valorPrincipal,
            @Param("historico1") String historico1,
            @Param("historico2") String historico2,
            @Param("historico3") String historico3,
            @Param("historico4") String historico4,
            @Param("historico5") String historico5,
            @Param("opcao") String opcao,
            @Param("usuario") String usuario,
            @Param("senha") String senha);

    @RequestLine("POST /ConsultarDAEMSPagos")
    @Headers({
            "Content-Type: application/x-www-form-urlencoded",
            "Content-Length: 0"
    })
    @Body("TRIBUTO={TRIBUTO}" +
            "&USUARIO={USUARIO}" +
            "&SENHA={SENHA}" +
            "&DIAS={DIAS}")
    Response consultarDAEMSPagos(
            @Param("TRIBUTO") String tributo,
            @Param("USUARIO") String usuario,
            @Param("SENHA") String senha,
            @Param("DIAS") String dias);
}
