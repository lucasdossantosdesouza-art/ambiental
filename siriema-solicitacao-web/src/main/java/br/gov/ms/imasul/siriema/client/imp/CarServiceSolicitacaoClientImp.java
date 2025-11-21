package br.gov.ms.imasul.siriema.client.imp;

import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.ICarServiceSolicitacaoClient;
import br.gov.ms.imasul.siriema.domain.wrapper.CarSolicitacaoWrapper;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

import java.io.Serializable;


public class CarServiceSolicitacaoClientImp implements Serializable{

    private ICarServiceSolicitacaoClient carServiceClient;

    public CarServiceSolicitacaoClientImp() {
        String url = HostClient.HOST_SOLICITACAO;
        this.carServiceClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(ICarServiceSolicitacaoClient.class, url);
    }

    public CarSolicitacaoWrapper findCarByNumero(String numero) {
        String url = HostClient.HOST_SOLICITACAO;
        if (url != null && !url.trim().equals("")) {
            return this.carServiceClient.findCarByNumero(numero);
        }
        return null;
    }
}
