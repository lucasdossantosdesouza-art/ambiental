package br.com.nexen.florestal.domain.wrapper;

import feign.Response;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
public class DadosTFRMRespostaWrapper implements Serializable {

    private String daems;
    private String inscricaoEstadualEditada;
    private String razaoSocial;
    private String tributo;
    private String referencia;
    private String vencimentoEditado;
    private String periodo;
    private String dataPagamento;
    private String valorPrincipal;
    private String valorPrincipalEditado;
    private String valorMultaEditado;
    private String valorJurosEditado;
    private String valorCorrecaoMonetariaEditado;
    private String valorTotalEditado;
    private String numeroTarjaEditado;
    private List<String> historicos = new ArrayList<>();
    private String erro;
    private String inscricaoEstadual;
    private String referenciaEditada;
    private String dataPagamentoEditada;
    private String cnpjCpfEditada;
    private String mensagemPgDinheiro;
    private String linhaDigitavelSemDv;
    private String linhaDigitavelComDv;

    public DadosTFRMRespostaWrapper(Response response){
//        this.daems = response.body().toString().split("<infoDAEMS Id=\">")[1].split("\" versao=\"\">")[0];
        this.inscricaoEstadualEditada = response.body().toString().split("<InscricaoEstadualEditada>")[1].split("</InscricaoEstadualEditada>")[0];
        this.razaoSocial = response.body().toString().split("<RazaoSocial>")[1].split("</RazaoSocial>")[0];
        this.tributo = response.body().toString().split("<Tributo>")[1].split("</Tributo>")[0];
        this.referencia = response.body().toString().split("<Referencia>")[1].split("</Referencia>")[0];
        this.vencimentoEditado = response.body().toString().split("<VencimentoEditado>")[1].split("</VencimentoEditado>")[0];
        this.periodo = response.body().toString().split("<Periodo>")[1].split("</Periodo>")[0];
        this.dataPagamento = response.body().toString().split("<DataPagamento>")[1].split("</DataPagamento>")[0];
        this.valorPrincipal = response.body().toString().split("<ValorPrincipal>")[1].split("</ValorPrincipal>")[0];
        this.valorPrincipalEditado = response.body().toString().split("<ValorPrincipalEditado>")[1].split("</ValorPrincipalEditado>")[0];
        this.valorMultaEditado = response.body().toString().split("<ValorMultaEditado>")[1].split("</ValorMultaEditado>")[0];
        this.valorJurosEditado = response.body().toString().split("<ValorJurosEditado>")[1].split("</ValorJurosEditado>")[0];
        this.valorCorrecaoMonetariaEditado = response.body().toString().split("<ValorCorrecaoMonetariaEditado>")[1].split("</ValorCorrecaoMonetariaEditado>")[0];
        this.valorTotalEditado = response.body().toString().split("<ValorTotalEditado>")[1].split("</ValorTotalEditado>")[0];
        this.numeroTarjaEditado = response.body().toString().split("<NumeroTarjaEditada>")[1].split("</NumeroTarjaEditada>")[0];
        this.erro = response.body().toString().split("<Erro>")[1].split("</Erro>")[0];
        this.inscricaoEstadual = response.body().toString().split("<InscricaoEstadual>")[1].split("</InscricaoEstadual>")[0];
        this.referenciaEditada = response.body().toString().split("<ReferenciaEditada>")[1].split("</ReferenciaEditada>")[0];
        this.dataPagamentoEditada = response.body().toString().split("<DataPagamentoEditada>")[1].split("</DataPagamentoEditada>")[0];
        this.cnpjCpfEditada = response.body().toString().split("<CnpjCpfEditada>")[1].split("</CnpjCpfEditada>")[0];
        this.mensagemPgDinheiro = response.body().toString().split("<MensagemPagDinheiro>")[1].split("</MensagemPagDinheiro>")[0];
        this.linhaDigitavelSemDv = response.body().toString().split("<LinhaDigitavelsemDv>")[1].split("</LinhaDigitavelsemDv>")[0];
        this.linhaDigitavelComDv = response.body().toString().split("<LinhaDigitavelcomDv>")[1].split("</LinhaDigitavelcomDv>")[0];
    }

    public String getDaems() {
        return daems;
    }

    public void setDaems(String daems) {
        this.daems = daems;
    }

    public String getInscricaoEstadualEditada() {
        return inscricaoEstadualEditada;
    }

    public void setInscricaoEstadualEditada(String inscricaoEstadualEditada) {
        this.inscricaoEstadualEditada = inscricaoEstadualEditada;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getTributo() {
        return tributo;
    }

    public void setTributo(String tributo) {
        this.tributo = tributo;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getVencimentoEditado() {
        return vencimentoEditado;
    }

    public void setVencimentoEditado(String vencimentoEditado) {
        this.vencimentoEditado = vencimentoEditado;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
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

    public String getValorPrincipalEditado() {
        return valorPrincipalEditado;
    }

    public void setValorPrincipalEditado(String valorPrincipalEditado) {
        this.valorPrincipalEditado = valorPrincipalEditado;
    }

    public String getValorMultaEditado() {
        return valorMultaEditado;
    }

    public void setValorMultaEditado(String valorMultaEditado) {
        this.valorMultaEditado = valorMultaEditado;
    }

    public String getValorJurosEditado() {
        return valorJurosEditado;
    }

    public void setValorJurosEditado(String valorJurosEditado) {
        this.valorJurosEditado = valorJurosEditado;
    }

    public String getValorCorrecaoMonetariaEditado() {
        return valorCorrecaoMonetariaEditado;
    }

    public void setValorCorrecaoMonetariaEditado(String valorCorrecaoMonetariaEditado) {
        this.valorCorrecaoMonetariaEditado = valorCorrecaoMonetariaEditado;
    }

    public String getValorTotalEditado() {
        return valorTotalEditado;
    }

    public void setValorTotalEditado(String valorTotalEditado) {
        this.valorTotalEditado = valorTotalEditado;
    }

    public String getNumeroTarjaEditado() {
        return numeroTarjaEditado;
    }

    public void setNumeroTarjaEditado(String numeroTarjaEditado) {
        this.numeroTarjaEditado = numeroTarjaEditado;
    }

    public List<String> getHistoricos() {
        return historicos;
    }

    public void setHistoricos(List<String> historicos) {
        this.historicos = historicos;
    }

    public String getErro() {
        return erro;
    }

    public void setErro(String erro) {
        this.erro = erro;
    }

    public String getInscricaoEstadual() {
        return inscricaoEstadual;
    }

    public void setInscricaoEstadual(String inscricaoEstadual) {
        this.inscricaoEstadual = inscricaoEstadual;
    }

    public String getReferenciaEditada() {
        return referenciaEditada;
    }

    public void setReferenciaEditada(String referenciaEditada) {
        this.referenciaEditada = referenciaEditada;
    }

    public String getDataPagamentoEditada() {
        return dataPagamentoEditada;
    }

    public void setDataPagamentoEditada(String dataPagamentoEditada) {
        this.dataPagamentoEditada = dataPagamentoEditada;
    }

    public String getCnpjCpfEditada() {
        return cnpjCpfEditada;
    }

    public void setCnpjCpfEditada(String cnpjCpfEditada) {
        this.cnpjCpfEditada = cnpjCpfEditada;
    }

    public String getMensagemPgDinheiro() {
        return mensagemPgDinheiro;
    }

    public void setMensagemPgDinheiro(String mensagemPgDinheiro) {
        this.mensagemPgDinheiro = mensagemPgDinheiro;
    }

    public String getLinhaDigitavelSemDv() {
        return linhaDigitavelSemDv;
    }

    public void setLinhaDigitavelSemDv(String linhaDigitavelSemDv) {
        this.linhaDigitavelSemDv = linhaDigitavelSemDv;
    }

    public String getLinhaDigitavelComDv() {
        return linhaDigitavelComDv;
    }

    public void setLinhaDigitavelComDv(String linhaDigitavelComDv) {
        this.linhaDigitavelComDv = linhaDigitavelComDv;
    }
}
