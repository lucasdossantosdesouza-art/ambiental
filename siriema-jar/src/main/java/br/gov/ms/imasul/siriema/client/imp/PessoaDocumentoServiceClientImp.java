package br.gov.ms.imasul.siriema.client.imp;

import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.PessoaDocumentoServiceClient;
import br.gov.ms.imasul.siriema.dto.response.PessoaDocumentoResponseDTO;

import feign.Feign;
import feign.Response;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class PessoaDocumentoServiceClientImp implements PessoaDocumentoServiceClient, Serializable {


    private PessoaDocumentoServiceClient client;

    @Inject
    public PessoaDocumentoServiceClientImp() {
        String urlUAmbientalPessoaService = HostClient.HOST_URL_AMBIENTAL_PESSOA_SERVICE;

        this.client = Feign.builder()
                .encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder())
                .target(PessoaDocumentoServiceClient.class, urlUAmbientalPessoaService);
    }

    @Override
    public List<PessoaDocumentoResponseDTO> getPessoasDocumentosPorPessoa(Long pessoaId) {
        return client.getPessoasDocumentosPorPessoa(pessoaId);
    }

    @Override
    public Response download(Long pessoaId, Long documentoId) {
        return client.download(pessoaId, documentoId);
    }

    @Override
    public void excluir(Long pessoaId, Long documentoId) {
        client.excluir(pessoaId, documentoId);
    }

}
