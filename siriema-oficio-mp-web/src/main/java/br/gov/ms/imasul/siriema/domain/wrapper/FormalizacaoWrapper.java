package br.gov.ms.imasul.siriema.domain.wrapper;


import java.util.Date;

public class FormalizacaoWrapper {
    private String nomeResponsavelFormacao;
    private String siglaSetorFormacao;
    private Date dataFormacao;

    public FormalizacaoWrapper() {
    }

    public FormalizacaoWrapper(String nomeResponsavelFormacao, String siglaSetorFormacao, Date dataFormacao) {
        this.nomeResponsavelFormacao = nomeResponsavelFormacao;
        this.siglaSetorFormacao = siglaSetorFormacao;
        this.dataFormacao = dataFormacao;
    }

    public String getNomeResponsavelFormacao() {
        return nomeResponsavelFormacao;
    }

    public void setNomeResponsavelFormacao(String nomeResponsavelFormacao) {
        this.nomeResponsavelFormacao = nomeResponsavelFormacao;
    }

    public String getSiglaSetorFormacao() {
        return siglaSetorFormacao;
    }

    public void setSiglaSetorFormacao(String siglaSetorFormacao) {
        this.siglaSetorFormacao = siglaSetorFormacao;
    }

    public Date getDataFormacao() {
        return dataFormacao;
    }

    public void setDataFormacao(Date dataFormacao) {
        this.dataFormacao = dataFormacao;
    }
}
