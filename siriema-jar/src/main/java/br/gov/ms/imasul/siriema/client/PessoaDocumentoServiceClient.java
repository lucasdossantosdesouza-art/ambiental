package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.dto.response.PessoaDocumentoResponseDTO;
import feign.Headers;
import feign.Param;
import feign.RequestLine;
import feign.Response;

import java.io.Serializable;
import java.util.List;

public interface PessoaDocumentoServiceClient extends Serializable {

    /**
     * Recupera todos os documentos de uma pessoa
     */
    @RequestLine("GET /documentos/pessoa/{pessoaId}")
    @Headers({"Content-Type: application/json"})
    List<PessoaDocumentoResponseDTO> getPessoasDocumentosPorPessoa(
            @Param("pessoaId") Long pessoaId);
    /**
     * Download de um documento
     */
    @RequestLine("GET /documentos/download/{pessoaId}/{documentoId}")
    @Headers({"Accept: application/octet-stream"})
    Response download(
            @Param("pessoaId") Long pessoaId,
            @Param("documentoId") Long documentoId);

    @RequestLine("DELETE /documentos/{pessoaId}/{documentoId}")
    void excluir(@Param("pessoaId") Long pessoaId, @Param("documentoId") Long documentoId);

}
