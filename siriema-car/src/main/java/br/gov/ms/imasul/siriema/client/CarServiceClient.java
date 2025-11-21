package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.wrapper.ResponseConflitoWrapper;
import br.gov.ms.imasul.siriema.dto.request.blockchain.AnaliseTecnicaCARRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.CARRequestDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainMiltecResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchainCar;
import feign.Headers;
import feign.Param;
import feign.RequestLine;
import feign.Response;

import java.util.List;

public interface CarServiceClient {

    @RequestLine("POST /conflito/conflitoperimetro/{idCar}")
    @Headers({"Authorization: {token}"})
    Response getConflitoByIdCAR(@Param("token") String token, @Param("idCar") Integer idCar);

    @RequestLine("GET /conflito/dataultimoconflitoperimetro/{idCar}")
    @Headers({"Authorization: {token}"})
    ResponseConflitoWrapper getDataUltimoConflitoByIdCAR(@Param("token") String token, @Param("idCar") Integer idCar);

    @RequestLine("GET /conflito/findconflitos/{idCar}")
    @Headers({"Authorization: {token}"})
    ResponseConflitoWrapper findConflitos(@Param("token") String token, @Param("idCar") Integer idCar);

    @RequestLine("GET /cartransparencia/inscricaocar/{codigoSeguranca}")
    @Headers({"Authorization: {token}"})
    Response downloadCertificadoCar(@Param("token") String token, @Param("codigoSeguranca") String codigoSeguranca);

    @RequestLine("GET /relatoriotcrae/{codigoSeguranca}")
    @Headers({"Authorization: {token}"})
    Response downloadRelatorioTcrae(@Param("token") String token, @Param("codigoSeguranca") String codigoSeguranca);

    @RequestLine("GET /relatoriotcrae/{codigoSeguranca}")
    @Headers("Authorization: {token}")
    Response downloadTermoDeCompensacaoDeReservaLegal(@Param("token") String token, @Param("codigoSeguranca") String codigoSeguranca);

    @RequestLine("GET /blockchain/historico/consulta-por-car-inscricao?carId={carId}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    List<HistoricoBlockchainCar> findHistoricoBlockchainPorInscricaoCar(@Param("token") String token,
                                                                         @Param("carId") Integer carId);

    @RequestLine("GET /blockchain/historico/consulta-por-car-analise-tecnica?carId={carId}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    List<HistoricoBlockchainCar> findHistoricoBlockchainPorAnaliseTecnicaCAR(@Param("token") String token,
                                                                        @Param("carId") Integer carId);

    @RequestLine("POST /car/blockchain/registrar?desconectar={desconectar}&userLogged={userLogged}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainResponseDTO registrarBlockchain(@Param("token") String token,
                                              CARRequestDTO car,
                                              @Param("desconectar") boolean desconectar,
                                              @Param("userLogged") String userLogged);

    @RequestLine("POST /miltec/car/blockchain/registrar?userLogged={userLogged}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainMiltecResponseDTO registrarBlockchainMiltec(@Param("token") String token,
                                                          CARRequestDTO car,
                                                          @Param("userLogged") String userLogged);

    @RequestLine("POST /car/analise-tecnica/blockchain/registrar?desconectar={desconectar}&userLogged={userLogged}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainResponseDTO registrarBlockchainAnaliseTecnicaCAR(@Param("token") String token,
                                                               AnaliseTecnicaCARRequestDTO car,
                                                              @Param("desconectar") boolean desconectar,
                                                              @Param("userLogged") String userLogged);
}
