package br.gov.ms.imasul.siriema.domain.wrapper;


import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublico;

import java.util.Date;
import java.util.List;

public class DetalhesWrapper {

    private String numeroSolicitacao;
    private String numeroOficio;
    private String nomeRequerente;
    private String resumo;
    private SituacaoOficioMinisterioPublico situacaoOficio;
    private Date dataUltimaEdicao;
    private Boolean formalizado;
    private Boolean respondido;
    private String nomeEtapaAtual;
    private String nomeResponsavelAtual;
    private FormalizacaoWrapper formalizacaoWrapper;
    private RespostaOficioWrapper respostaOficioWrapper;
    private List<ParecerWrapper> pareceresWrapper;
    private List<DocumentoAnexadoWrapper> anexosWrapper;
    private List<DadosTramitacaoWrapper> dadosTramitacoesWrapper;
    private Date dataPrazoDilacao;
    private Integer diasPrazoFinalDeResposta;

    public DetalhesWrapper() {
    }

    public String getNumeroSolicitacao() {
        return numeroSolicitacao;
    }

    public void setNumeroSolicitacao(String numeroSolicitacao) {
        this.numeroSolicitacao = numeroSolicitacao;
    }

    public String getNumeroOficio() {
        return numeroOficio;
    }

    public void setNumeroOficio(String numeroOficio) {
        this.numeroOficio = numeroOficio;
    }

    public String getNomeRequerente() {
        return nomeRequerente;
    }

    public void setNomeRequerente(String nomeRequerente) {
        this.nomeRequerente = nomeRequerente;
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }

    public SituacaoOficioMinisterioPublico getSituacaoOficio() {
        return situacaoOficio;
    }

    public void setSituacaoOficio(SituacaoOficioMinisterioPublico situacaoOficio) {
        this.situacaoOficio = situacaoOficio;
    }

    public Boolean getRespondido() {
        return respondido;
    }

    public void setRespondido(Boolean respondido) {
        this.respondido = respondido;
    }

    public Date getDataUltimaEdicao() {
        return dataUltimaEdicao;
    }

    public void setDataUltimaEdicao(Date dataUltimaEdicao) {
        this.dataUltimaEdicao = dataUltimaEdicao;
    }

    public Boolean getFormalizado() {
        return formalizado;
    }

    public void setFormalizado(Boolean formalizado) {
        this.formalizado = formalizado;
    }

    public String getNomeEtapaAtual() {
        return nomeEtapaAtual;
    }

    public void setNomeEtapaAtual(String nomeEtapaAtual) {
        this.nomeEtapaAtual = nomeEtapaAtual;
    }

    public String getNomeResponsavelAtual() {
        return nomeResponsavelAtual;
    }

    public void setNomeResponsavelAtual(String nomeResponsavelAtual) {
        this.nomeResponsavelAtual = nomeResponsavelAtual;
    }

    public List<ParecerWrapper> getPareceresWrapper() {
        return pareceresWrapper;
    }

    public void setPareceresWrapper(List<ParecerWrapper> pareceresWrapper) {
        this.pareceresWrapper = pareceresWrapper;
    }

    public List<DocumentoAnexadoWrapper> getAnexosWrapper() {
        return anexosWrapper;
    }

    public void setAnexosWrapper(List<DocumentoAnexadoWrapper> anexosWrapper) {
        this.anexosWrapper = anexosWrapper;
    }

    public FormalizacaoWrapper getFormalizacaoWrapper() {
        return formalizacaoWrapper;
    }

    public void setFormalizacaoWrapper(FormalizacaoWrapper formalizacaoWrapper) {
        this.formalizacaoWrapper = formalizacaoWrapper;
    }

    public List<DadosTramitacaoWrapper> getDadosTramitacoesWrapper() {
        return dadosTramitacoesWrapper;
    }

    public void setDadosTramitacoesWrapper(List<DadosTramitacaoWrapper> dadosTramitacoesWrapper) {
        this.dadosTramitacoesWrapper = dadosTramitacoesWrapper;
    }

    public RespostaOficioWrapper getRespostaOficioWrapper() {
        return respostaOficioWrapper;
    }

    public void setRespostaOficioWrapper(RespostaOficioWrapper respostaOficioWrapper) {
        this.respostaOficioWrapper = respostaOficioWrapper;
    }

    public Date getDataPrazoDilacao() {
        return dataPrazoDilacao;
    }

    public void setDataPrazoDilacao(Date dataPrazoDilacao) {
        this.dataPrazoDilacao = dataPrazoDilacao;
    }

    public Integer getDiasPrazoFinalDeResposta() {
        return diasPrazoFinalDeResposta;
    }

    public void setDiasPrazoFinalDeResposta(Integer diasPrazoFinalDeResposta) {
        this.diasPrazoFinalDeResposta = diasPrazoFinalDeResposta;
    }
}
