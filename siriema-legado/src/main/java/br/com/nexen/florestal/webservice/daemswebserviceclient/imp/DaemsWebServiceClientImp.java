package br.com.nexen.florestal.webservice.daemswebserviceclient.imp;

import br.com.nexen.florestal.domain.wrapper.*;
import br.com.nexen.florestal.webservice.daemswebserviceclient.DaemsWebServiceClient;
import feign.Feign;
import feign.Response;
import feign.codec.Decoder;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.apache.axis.encoding.Base64;
import org.apache.log4j.Logger;

import javax.enterprise.context.RequestScoped;
import javax.inject.Named;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

@Named
@RequestScoped
public class DaemsWebServiceClientImp {

    private String URI_MICRO_SERVICE;

    private static Logger logger = Logger.getRootLogger();

    private DaemsWebServiceClient daemsWebServiceClient;

    public DaemsWebServiceClientImp() {
        URI_MICRO_SERVICE = "http://efazenda.servicos.ms.gov.br/EmissorDAEMS/Servico/DaemsWebService.asmx";
        logger.debug(URI_MICRO_SERVICE);
    }

    private DaemsWebServiceClient getDaemsWebServiceClient() {
        try {
            daemsWebServiceClient = Feign.builder().encoder(new JacksonEncoder())
                    .decoder(new JacksonDecoder()).target(DaemsWebServiceClient.class, URI_MICRO_SERVICE);
        }catch (Exception e){
            e.printStackTrace();
        }
        return daemsWebServiceClient;
    }

    public Double consultarValorUAM(int mes, int ano) {
        daemsWebServiceClient = getDaemsWebServiceClient();
        Response response = daemsWebServiceClient.consultarValorUAM(String.valueOf(mes), String.valueOf(ano));
        if(response.status() == 200) {
            String valorUAM = response.body().toString().split("<decimal xmlns=\"http://tempuri.org/\">")[1].split("</decimal>")[0];
            return Double.valueOf(valorUAM);
        }
        return null;
    }

    public Double consultarValorUFERMS(Date data) {
        daemsWebServiceClient = getDaemsWebServiceClient();
        DateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
        String dataFormatada = formatDate.format(data);
        Response response = daemsWebServiceClient.consultarValorUFERMS(dataFormatada);
        if(response.status() == 200) {
            String valorUFERMS = response.body().toString().split("<decimal xmlns=\"http://tempuri.org/\">")[1].split("</decimal>")[0];
            return Double.valueOf(valorUFERMS);
        }
        return null;
    }

    public String obterTributo515Siriema(DadosTMFWrapper dadosTMFWrapper) {
        daemsWebServiceClient = getDaemsWebServiceClient();

        Response response = daemsWebServiceClient.obterTributos515Siriema(
                dadosTMFWrapper.getNome(),
                dadosTMFWrapper.getNumeroIdentificacao(),
                dadosTMFWrapper.getReferencia(),
                dadosTMFWrapper.getVencimento(),
                dadosTMFWrapper.getPagamento(),
                dadosTMFWrapper.getValorJuros(),
                dadosTMFWrapper.getValorPrincipal(),
                dadosTMFWrapper.getValorMulta(),
                dadosTMFWrapper.getHistoricos(),
                "E",
                "IMASUL",
                "IMASUL"
        );
        if(response.status() == 200) {
            return response.body().toString().split("<string xmlns=\"http://tempuri.org/\">")[1].split("</string>")[0];
        }
        return null;
    }

    public ConsultaDAEMSWrapper consultaDAEMSNumero(String numeroDocumento) {
        daemsWebServiceClient = getDaemsWebServiceClient();
        ConsultaDAEMSWrapper consultaDAEMSWrapper = new ConsultaDAEMSWrapper();

        Response response = daemsWebServiceClient.consultaDAEMSNumero(numeroDocumento);

        if(response.status() == 200) {
            consultaDAEMSWrapper.setNumeroTarjaEditada(response.body().toString().split("<NumeroTarjaEditada>")[1].split("</NumeroTarjaEditada>")[0]);
            consultaDAEMSWrapper.setLinhaDigitavelComDv(response.body().toString().split("<LinhaDigitavelcomDv>")[1].split("</LinhaDigitavelcomDv>")[0]);
            consultaDAEMSWrapper.setRazaoSocial(response.body().toString().split("<RazaoSocial>")[1].split("</RazaoSocial>")[0]);
            return consultaDAEMSWrapper;
        }
        return null;
    }

    public byte[] obteNumeroDAEMSEmFormatoBinario(String numeroDaems) throws IOException {
        daemsWebServiceClient = getDaemsWebServiceClient();
        Decoder decoder = new Decoder.Default();

        Response response = daemsWebServiceClient.obterDAEMSEmFormatoBinario(numeroDaems);

        if(response.status() == 200) {
            Object decodedObject = decoder.decode(response, String.class);
            String binary =  decodedObject.toString().split("<base64Binary xmlns=\"http://tempuri.org/\">")[1].split("</base64Binary>")[0];
            return Base64.decode(binary);
        }
        return null;
    }

    public DadosTFRMRespostaWrapper obterTributo518(DadosTFRMWrapper dadosTMFWrapper) {
        daemsWebServiceClient = getDaemsWebServiceClient();

        Response response = daemsWebServiceClient.obterTributos518(
                dadosTMFWrapper.getInscricaoEstadual(),
                dadosTMFWrapper.getCnpj(),
                dadosTMFWrapper.getNomeContribuinte(),
                dadosTMFWrapper.getDataVencimento(),
                dadosTMFWrapper.getDataReferencia(),
                dadosTMFWrapper.getDataPagamento(),
                dadosTMFWrapper.getValorPrincipal(),
                dadosTMFWrapper.getHistorico1(),
                dadosTMFWrapper.getHistorico2(),
                dadosTMFWrapper.getHistorico3(),
                dadosTMFWrapper.getHistorico4(),
                dadosTMFWrapper.getHistorico5(),
                dadosTMFWrapper.getOpcao(),
                dadosTMFWrapper.getUsuario(),
                dadosTMFWrapper.getSenha()
        );
        if (response.status() == 200) {
            return new DadosTFRMRespostaWrapper(response);
        }
        return null;
    }

    public InfoDAEMSPagasWrapper consultarDAEMSPagos(String tributo, String usuario, String senha, String dias) {
        daemsWebServiceClient = getDaemsWebServiceClient();

        Response response = daemsWebServiceClient.consultarDAEMSPagos(tributo, usuario, senha, dias);
        if (response.status() == 200) {
            return new InfoDAEMSPagasWrapper(response);
        }
        return null;
    }
}
