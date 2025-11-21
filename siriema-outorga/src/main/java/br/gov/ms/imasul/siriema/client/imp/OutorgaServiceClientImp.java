package br.gov.ms.imasul.siriema.client.imp;

import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.OutorgaServiceClient;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.wrapper.DisponibilidadeHidricaWrapper;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OutorgaServiceClientImp {

    private OutorgaServiceClient outorgaServiceClient;


    public OutorgaServiceClientImp() {
        String urlSGIToken = HostClient.HOST_SGI_OUTORGA_SERVICE;
        this.outorgaServiceClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(OutorgaServiceClient.class, urlSGIToken);
    }

    public Boolean processarDisponibilidadeHidricaCaptacaoSuperficial(DisponibilidadeHidricaWrapper superficialWrapper) throws Exception {
        return this.outorgaServiceClient.processarDisponibilidadeHidricaCaptacaoSuperficial("Bearer ", superficialWrapper);
    }

    public Boolean processarDisponibilidadeHidricaBarramento(DisponibilidadeHidricaWrapper barramentoWrapper) throws Exception {
        return this.outorgaServiceClient.processarDisponibilidadeHidricaBarramento("Bearer ", barramentoWrapper);
    }

    public Boolean processarDisponibilidadeHidricaLancamento(DisponibilidadeHidricaWrapper lancamentoWrapper) throws Exception {
        return this.outorgaServiceClient.processarDisponibilidadeHidricaLancamento("Bearer ", lancamentoWrapper);
    }

    private Map<String, String> getParamsSGIToken() {
        Map<String, String> params = new HashMap<>();
        params.put("client_id", HostClient.CLIENT_ID_OUTORGA_SERVICE);
        params.put("client_secret", HostClient.SECRET_OUTORGA_SERVICE);
        params.put("grant_type", "client_credentials");
        return params;
    }

    public List<HistoricoBlockchain> findHistoricoBlockchainPorAnaliseTecnicaOutorga(Integer processoOutorgaId) {
        List<HistoricoBlockchain> response = this.outorgaServiceClient.findHistoricoBlockchainPorAnaliseTecnicaOutorga("Bearer "+ "" , processoOutorgaId);
        return response;
    }

    public List<HistoricoBlockchain> findHistoricoBlockchainPorProcessoOutorga(Integer processoOutorgaId) {
        List<HistoricoBlockchain> response = this.outorgaServiceClient.findHistoricoBlockchainPorProcessoOutorga("Bearer "+ "" , processoOutorgaId);
        return response;
    }

    public List<HistoricoBlockchain> findHistoricoBlockchainPorProcessoOutorgaDocumento(Integer processoOutorgaId) {
        List<HistoricoBlockchain> response = this.outorgaServiceClient.findHistoricoBlockchainPorProcessoOutorgaDocumento("Bearer "+ "" , processoOutorgaId);
        return response;
    }
}
