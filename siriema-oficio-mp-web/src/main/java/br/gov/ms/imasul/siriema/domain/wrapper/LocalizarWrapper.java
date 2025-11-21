package br.gov.ms.imasul.siriema.domain.wrapper;


import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublico;

import java.util.Date;
import java.util.List;

public class LocalizarWrapper {
    private String numeroOficio;
    private String numeroSolicitacao;
    private Integer idRequerente;
    private List<SituacaoOficioMinisterioPublico> situacaoOficio;
    private List<Integer> etapas;
    private Integer centrosInformacao;
    private Date dataInicial;
    private Date dataFinal;

    public LocalizarWrapper(String numeroOficio, String numeroSolicitacao, Integer idRequerente, List<SituacaoOficioMinisterioPublico> situacaoOficio,
                            List<Integer> etapas, Integer centrosInformacao, Date dataInicial, Date dataFinal) {
        this.numeroOficio = numeroOficio;
        this.numeroSolicitacao = numeroSolicitacao;
        this.idRequerente = idRequerente;
        this.situacaoOficio = situacaoOficio;
        this.etapas = etapas;
        this.centrosInformacao = centrosInformacao;
        this.dataInicial = dataInicial;
        this.dataFinal = dataFinal;
    }

    public LocalizarWrapper(){

    }

    public LocalizarWrapper(Integer id){

    }

    public String getNumeroOficio() {
        return numeroOficio;
    }

    public void setNumeroOficio(String numeroOficio) {
        this.numeroOficio = numeroOficio;
    }

    public String getNumeroSolicitacao() {
        return numeroSolicitacao;
    }

    public void setNumeroSolicitacao(String numeroSolicitacao) {
        this.numeroSolicitacao = numeroSolicitacao;
    }

    public Integer getIdRequerente() {
        return idRequerente;
    }

    public void setIdRequerente(Integer idRequerente) {
        this.idRequerente = idRequerente;
    }

    public List<SituacaoOficioMinisterioPublico> getSituacaoOficio() {
        return situacaoOficio;
    }

    public void setSituacaoOficio(List<SituacaoOficioMinisterioPublico> situacaoOficio) {
        this.situacaoOficio = situacaoOficio;
    }

    public List<Integer> getEtapas() {
        return etapas;
    }

    public void setEtapas(List<Integer> etapas) {
        this.etapas = etapas;
    }

    public Integer getCentrosInformacao() {
        return centrosInformacao;
    }

    public void setCentrosInformacao(Integer centrosInformacao) {
        this.centrosInformacao = centrosInformacao;
    }

    public Date getDataInicial() {
        return dataInicial;
    }

    public void setDataInicial(Date dataInicial) {
        this.dataInicial = dataInicial;
    }

    public Date getDataFinal() {
        return dataFinal;
    }

    public void setDataFinal(Date dataFinal) {
        this.dataFinal = dataFinal;
    }
}
