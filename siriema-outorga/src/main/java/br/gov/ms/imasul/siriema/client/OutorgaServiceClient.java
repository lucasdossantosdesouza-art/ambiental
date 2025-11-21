package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.wrapper.DisponibilidadeHidricaWrapper;
import feign.*;

import java.util.List;

public interface OutorgaServiceClient {

    @RequestLine("POST /disponibilidadehidrica/captacaoSuperficial")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    Boolean processarDisponibilidadeHidricaCaptacaoSuperficial(@Param("token") String token,
                                                                       DisponibilidadeHidricaWrapper superficialWrapper);

    @RequestLine("POST /disponibilidadehidrica/barramento")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    Boolean processarDisponibilidadeHidricaBarramento(@Param("token") String token,
                                                               DisponibilidadeHidricaWrapper barramentoWrapper);

    @RequestLine("POST /disponibilidadehidrica/lancamento")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    Boolean processarDisponibilidadeHidricaLancamento(@Param("token") String token,
                                                      DisponibilidadeHidricaWrapper lancamentoWrapper);

    @RequestLine("GET /blockchain/historico/consulta-por-analise-tecnica?processoOutorgaId={processoOutorgaId}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    List<HistoricoBlockchain> findHistoricoBlockchainPorAnaliseTecnicaOutorga(@Param("token") String token,
                                                                      @Param("processoOutorgaId") Integer processoOutorgaId);

    @RequestLine("GET /blockchain/historico/consulta-por-processo?processoOutorgaId={processoOutorgaId}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    List<HistoricoBlockchain> findHistoricoBlockchainPorProcessoOutorga(@Param("token") String token,
                                                                              @Param("processoOutorgaId") Integer processoOutorgaId);

    @RequestLine("GET /blockchain/historico/consulta-por-processo-documento?processoOutorgaId={processoOutorgaId}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    List<HistoricoBlockchain> findHistoricoBlockchainPorProcessoOutorgaDocumento(@Param("token") String token,
                                                                              @Param("processoOutorgaId") Integer processoOutorgaId);
}
