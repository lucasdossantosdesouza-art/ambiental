package br.gov.ms.imasul.siriema.domain.wrapper;

/**
 * Created by jcafure on 22/02/18.
 */
public class ParametroCertificadoRegularidadeWrapper {

    private Boolean possuiPrada;
    private Boolean possuiTCRAE;
    private Boolean possuiAlternativaCompensacaoCotas;
    private Boolean possuiAlternativaCompensacaoDoacao;
    private String secretaria;

    public ParametroCertificadoRegularidadeWrapper() {
    }

    public ParametroCertificadoRegularidadeWrapper(Boolean possuiPrada, Boolean possuiTCRAE,
           Boolean possuiAlternativaCompensacaoCotas, Boolean possuiAlternativaCompensacaoDoacao, String secretaria) {
        this.possuiPrada = possuiPrada;
        this.possuiTCRAE = possuiTCRAE;
        this.possuiAlternativaCompensacaoCotas = possuiAlternativaCompensacaoCotas;
        this.possuiAlternativaCompensacaoDoacao = possuiAlternativaCompensacaoDoacao;
        this.secretaria = secretaria;
    }

    public Boolean getPossuiPrada() {
        return possuiPrada;
    }

    public void setPossuiPrada(Boolean possuiPrada) {
        this.possuiPrada = possuiPrada;
    }

    public Boolean getPossuiTCRAE() {
        return possuiTCRAE;
    }

    public void setPossuiTCRAE(Boolean possuiTCRAE) {
        this.possuiTCRAE = possuiTCRAE;
    }

    public Boolean getPossuiAlternativaCompensacaoCotas() {
        return possuiAlternativaCompensacaoCotas;
    }

    public void setPossuiAlternativaCompensacaoCotas(Boolean possuiAlternativaCompensacaoCotas) {
        this.possuiAlternativaCompensacaoCotas = possuiAlternativaCompensacaoCotas;
    }

    public Boolean getPossuiAlternativaCompensacaoDoacao() {
        return possuiAlternativaCompensacaoDoacao;
    }

    public void setPossuiAlternativaCompensacaoDoacao(Boolean possuiAlternativaCompensacaoDoacao) {
        this.possuiAlternativaCompensacaoDoacao = possuiAlternativaCompensacaoDoacao;
    }

    public String getSecretaria() {
        return secretaria;
    }

    public void setSecretaria(String secretaria) {
        this.secretaria = secretaria;
    }
}
