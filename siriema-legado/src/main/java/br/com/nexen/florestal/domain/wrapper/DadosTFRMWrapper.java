package br.com.nexen.florestal.domain.wrapper;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

@XmlRootElement
public class DadosTFRMWrapper implements Serializable {

    private String inscricaoEstadual;
    private String cnpj;
    private String nomeContribuinte;
    private String dataVencimento;
    private String dataReferencia;
    private String dataPagamento;
    private String valorPrincipal;
    private String valorMulta;
    private String historico1;
    private String historico2;
    private String historico3;
    private String historico4;
    private String historico5;
    private String opcao;
    private String usuario;
    private String senha;

    public String getInscricaoEstadual() {
        return inscricaoEstadual;
    }

    public void setInscricaoEstadual(String inscricaoEstadual) {
        this.inscricaoEstadual = inscricaoEstadual;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNomeContribuinte() {
        return nomeContribuinte;
    }

    public void setNomeContribuinte(String nomeContribuinte) {
        this.nomeContribuinte = nomeContribuinte;
    }

    public String getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(String dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getDataReferencia() {
        return dataReferencia;
    }

    public void setDataReferencia(String dataReferencia) {
        this.dataReferencia = dataReferencia;
    }

    public String getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(String dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getValorPrincipal() {
        return valorPrincipal;
    }

    public void setValorPrincipal(String valorPrincipal) {
        this.valorPrincipal = valorPrincipal;
    }

    public String getHistorico1() {
        return historico1;
    }

    public void setHistorico1(String historico1) {
        this.historico1 = historico1;
    }

    public String getValorMulta() {
        return valorMulta;
    }

    public void setValorMulta(String valorMulta) {
        this.valorMulta = valorMulta;
    }

    public String getHistorico2() {
        return historico2;
    }

    public void setHistorico2(String historico2) {
        this.historico2 = historico2;
    }

    public String getHistorico3() {
        return historico3;
    }

    public void setHistorico3(String historico3) {
        this.historico3 = historico3;
    }

    public String getHistorico4() {
        return historico4;
    }

    public void setHistorico4(String historico4) {
        this.historico4 = historico4;
    }

    public String getHistorico5() {
        return historico5;
    }

    public void setHistorico5(String historico5) {
        this.historico5 = historico5;
    }

    public String getOpcao() {
        return opcao;
    }

    public void setOpcao(String opcao) {
        this.opcao = opcao;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
