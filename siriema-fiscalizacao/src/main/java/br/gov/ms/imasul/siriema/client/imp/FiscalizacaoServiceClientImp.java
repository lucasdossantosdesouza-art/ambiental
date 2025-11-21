package br.gov.ms.imasul.siriema.client.imp;

import br.gov.ms.imasul.siriema.client.FiscalizacaoServiceClient;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.exception.FiscalizacaoRelatorioException;
import feign.Feign;
import feign.Response;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.apache.commons.io.IOUtils;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Named
public class FiscalizacaoServiceClientImp {
    private FiscalizacaoServiceClient fiscalizacaoServiceClient;

    @Inject
    private AutenticacaoClientFiscalizacaoImp autenticacaoClientImp;

    public FiscalizacaoServiceClientImp() {
        String urlSGIToken = HostClient.HOST_SGI_FISCALIZACAO_SERVICE;
        this.fiscalizacaoServiceClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(FiscalizacaoServiceClient.class, urlSGIToken);
    }

    public byte[] downloadRelatorioFiscalizacao(String codigoDeSeguranca, String numero) throws FiscalizacaoRelatorioException, IOException {
        /*String autenticacao = autenticacaoClientImp.getTokenAutenticacaoSGI(getParamsSGIToken());

        if (autenticacao == null || autenticacao.trim().equals("")) {
            throw new FiscalizacaoRelatorioException("Não foi possível obter o token de autenticação no SGI");
        }
*/

        Response termoDeFiscalizacao = (Response) fiscalizacaoServiceClient.gerarRelatorioDeFiscalizacao("Bearer "+ "" , codigoDeSeguranca, removeBarraDoCodigo(numero));

        if (termoDeFiscalizacao == null || termoDeFiscalizacao.status() != 200) {
            throw new FiscalizacaoRelatorioException("O relatório de fiscalização não foi gerado");
        }

        return IOUtils.toByteArray(termoDeFiscalizacao.body().asInputStream());
    }

    private String removeBarraDoCodigo(String codigo) {
        return codigo.replace("/", "");
    }

    private Map<String, String> getParamsSGIToken() {
        Map<String, String> params = new HashMap<>();
        params.put("client_id", HostClient.CLIENT_ID_FISCALIZACAO_SERVICE);
        params.put("client_secret", HostClient.SECRET_FISCALIZACAO_SERVICE);
        params.put("grant_type", "client_credentials");
        return params;
    }

    public void enviarEmail(Integer id, String tipo) {
        //String autenticacao = null;
        Response emailResponse = null;
        //autenticacao = this.autenticacaoClientImp.getTokenAutenticacaoSGI(getParamsSGIToken());
        //if (autenticacao != null && !autenticacao.trim().equals("")) {
            if(tipo.equals("Auto")) {
                emailResponse = this.fiscalizacaoServiceClient.enviarEmailAuto("Bearer " + "", id);
            }else if(tipo.equals("Notificacao")){
                emailResponse = this.fiscalizacaoServiceClient.enviarEmailNotificacao("Bearer " + "", id);
            }else{
                emailResponse = this.fiscalizacaoServiceClient.enviarEmailLaudo("Bearer " + "", id);
            }
            if (emailResponse == null || emailResponse.status() != 200) {
                throw new RuntimeException("Erro ao gerar o Termo de Apreensão." + emailResponse.reason());
            }
        //}
    }
}
