package br.gov.ms.imasul.siriema.client.implementation;

import br.gov.ms.imasul.siriema.Exception.ErroConsultaMinisterioPublicoException;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.interfaces.CarServiceMinisterioPublicoClient;
import br.gov.ms.imasul.siriema.domain.wrapper.ConsultaCarMinisterioPublicoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.FilterCarWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.RespostaConsultaMinisterioPublico;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
public class CarServiceClientMinisterioPublicoImp implements Serializable {
    private CarServiceMinisterioPublicoClient client;

    @Inject
    private AutenticacaoClientMinisterioPublicoImp autenticacaoclient;

    public CarServiceClientMinisterioPublicoImp() {
        String urlCarService = HostClient.HOST_SGI_CAR_SERVICE;

        this.client = Feign.builder()
                .encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder())
                .target(CarServiceMinisterioPublicoClient.class, urlCarService);
    }

    public List<ConsultaCarMinisterioPublicoWrapper> consultarInformacoesMinisterioPublico(FilterCarWrapper filtros) throws ErroConsultaMinisterioPublicoException {
        String tokenAutenticacao = autenticacaoclient.obterTokenDeAutenticacao();

        if (tokenAutenticacao == null || tokenAutenticacao.trim().equals("")) {
            return new ArrayList<>();
        }

        RespostaConsultaMinisterioPublico resposta = client.consultarInformacoes(filtros, tokenAutenticacao);

        if (resposta.getStatus().equals("e")) {
            throw new ErroConsultaMinisterioPublicoException(resposta.getError());
        }

        return resposta.getData();
    }
}
