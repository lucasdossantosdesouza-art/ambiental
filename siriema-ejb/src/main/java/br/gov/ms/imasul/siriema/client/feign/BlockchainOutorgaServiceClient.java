package br.gov.ms.imasul.siriema.client.feign;

import br.gov.ms.imasul.siriema.dto.request.blockchain.AnaliseTecnicaOutorgaRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.ProcessoOutorgaRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.ProcessoAdministrativoDocumentoRequestDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import feign.*;

public interface BlockchainOutorgaServiceClient {

    @RequestLine("POST /outorga/processo-outorga/blockchain/registrar?desconectar={desconectar}&userLogged={userLogged}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainResponseDTO registrarBlockchainProcessoOutorga(@Param("token") String token,
                                              ProcessoOutorgaRequestDTO processoOutorgaRequestDTO,
                                              @Param("desconectar") boolean desconectar,
                                              @Param("userLogged") String userLogged);


    @RequestLine("POST /outorga/analise-tecnica/blockchain/registrar?desconectar={desconectar}&userLogged={userLogged}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainResponseDTO registrarBlockchainAnaliseTecnica(@Param("token") String token,
                                              AnaliseTecnicaOutorgaRequestDTO analiseTecnicaOutorgaRequestDTO,
                                              @Param("desconectar") boolean desconectar,
                                              @Param("userLogged") String userLogged);


    @RequestLine("POST /outorga/processo-administrativo-documento/blockchain/registrar?desconectar={desconectar}&userLogged={userLogged}")
    @Headers({"Content-Type: application/json","Authorization: {token}"})
    BlockchainResponseDTO registrarBlockchainDocumento(@Param("token") String token,
                                                       ProcessoAdministrativoDocumentoRequestDTO processoAdministrativoDocumentoRequestDTO,
                                                       @Param("desconectar") boolean desconectar,
                                                       @Param("userLogged") String userLogged);
}
