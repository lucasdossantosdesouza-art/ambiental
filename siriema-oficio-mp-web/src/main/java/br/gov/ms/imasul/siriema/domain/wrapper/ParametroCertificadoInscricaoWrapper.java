package br.gov.ms.imasul.siriema.domain.wrapper;

/**
 * Created by jcafure on 22/02/18.
 */
public class ParametroCertificadoInscricaoWrapper {

    private String msgPendenciaPradaApp;
    private String msgPendenciaPradaRL;
    private String msgPendenciaCompensacao;
    private String msgExcedenteVegetacaoRemanescente;
    private String secretaria;

    public ParametroCertificadoInscricaoWrapper() {
    }

    public ParametroCertificadoInscricaoWrapper(String msgPendenciaPradaApp, String msgPendenciaPradaRL,
             String msgPendenciaCompensacao, String msgExcedenteVegetacaoRemanescente, String secretaria) {
        this.msgPendenciaPradaApp = msgPendenciaPradaApp;
        this.msgPendenciaPradaRL = msgPendenciaPradaRL;
        this.msgPendenciaCompensacao = msgPendenciaCompensacao;
        this.msgExcedenteVegetacaoRemanescente = msgExcedenteVegetacaoRemanescente;
        this.secretaria = secretaria;
    }

    public String getMsgPendenciaPradaApp() {
        return msgPendenciaPradaApp;
    }

    public void setMsgPendenciaPradaApp(String msgPendenciaPradaApp) {
        this.msgPendenciaPradaApp = msgPendenciaPradaApp;
    }

    public String getMsgPendenciaPradaRL() {
        return msgPendenciaPradaRL;
    }

    public void setMsgPendenciaPradaRL(String msgPendenciaPradaRL) {
        this.msgPendenciaPradaRL = msgPendenciaPradaRL;
    }

    public String getMsgPendenciaCompensacao() {
        return msgPendenciaCompensacao;
    }

    public void setMsgPendenciaCompensacao(String msgPendenciaCompensacao) {
        this.msgPendenciaCompensacao = msgPendenciaCompensacao;
    }

    public String getMsgExcedenteVegetacaoRemanescente() {
        return msgExcedenteVegetacaoRemanescente;
    }

    public void setMsgExcedenteVegetacaoRemanescente(String msgExcedenteVegetacaoRemanescente) {
        this.msgExcedenteVegetacaoRemanescente = msgExcedenteVegetacaoRemanescente;
    }

    public String getSecretaria() {
        return secretaria;
    }

    public void setSecretaria(String secretaria) {
        this.secretaria = secretaria;
    }
}
