package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.dto.request.blockchain.BlockchainBase64RequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.DeclaracaoUsoRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.PendenciaRequestDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainBase64ResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainMiltecResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import feign.Headers;
import feign.Param;
import feign.RequestLine;
import java.util.List;

public interface CeurhServiceClient {

    @RequestLine("POST /declaracao-uso/blockchain/registrar?desconectar={desconectar}&userLogged={userLogged}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainResponseDTO registrarBlockchain(@Param("token") String token,
                                              DeclaracaoUsoRequestDTO declaracaouso,
                                              @Param("desconectar") boolean desconectar,
                                              @Param("userLogged") String userLogged);

    @RequestLine("POST /miltec/declaracao-uso/blockchain/registrar?userLogged={userLogged}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainMiltecResponseDTO registrarBlockchainMiltec(@Param("token") String token,
                                                          DeclaracaoUsoRequestDTO declaracaouso,
                                                          @Param("userLogged") String userLogged);

    @RequestLine("POST /declaracao-uso-pendencia/blockchain/registrar?desconectar={desconectar}&userLogged={userLogged}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainResponseDTO registrarBlockchainPendencia(@Param("token") String token,
                                              PendenciaRequestDTO declaracaouso,
                                              @Param("desconectar") boolean desconectar,
                                              @Param("userLogged") String userLogged);

    @RequestLine("POST /blockchain/registrar-base64?desconectar={desconectar}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainBase64ResponseDTO registrarBlockchainBase64(@Param("token") String token,
                                                          BlockchainBase64RequestDTO base64,
                                                          @Param("desconectar") boolean desconectar);

    @RequestLine("GET /blockchain/historico/consulta-por-declaracao?declaracaoUsoId={declaracaoUsoId}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    List<HistoricoBlockchain> findHistoricoBlockchainPorDeclaracaoUso(@Param("token") String token,
                                                                      @Param("declaracaoUsoId") Integer declaracaoUsoId);

    @RequestLine("GET /blockchain/historico/consulta-por-pendencia?declaracaoUsoId={declaracaoUsoId}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    List<HistoricoBlockchain> findHistoricoBlockchainPorPendencia(@Param("token") String token,
                                                                      @Param("declaracaoUsoId") Integer declaracaoUsoId);

}

