package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.imasul.siriema.domain.TipoParecer;

import java.util.Date;

public class ParecerWrapper {
    private Integer idParecer;
    private Integer idTecnico;
    private Integer idOficio;
    private String arquivo;
    private Boolean parecerPublico;
    private Date dataCriacao;
    private TipoParecer tipoParecer;
    private String nomeTecnico;
    private String numero;
    private String observacao;

    public ParecerWrapper() {
    }

    public ParecerWrapper(Integer idTecnico, Integer idOficio, String arquivo, Boolean parecerPublico, String nomeTecnico,
                                                                                                        String observacao) {
        this.idTecnico = idTecnico;
        this.idOficio = idOficio;
        this.arquivo = arquivo;
        this.parecerPublico = parecerPublico;
        this.nomeTecnico = nomeTecnico;
        this.observacao = observacao;
    }

    public Integer getIdTecnico() {
        return idTecnico;
    }

    public void setIdTecnico(Integer idTecnico) {
        this.idTecnico = idTecnico;
    }

    public Integer getIdOficio() {
        return idOficio;
    }

    public void setIdOficio(Integer idOficio) {
        this.idOficio = idOficio;
    }

    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public Boolean getParecerPublico() {
        return parecerPublico;
    }

    public void setParecerPublico(Boolean parecerPublico) {
        this.parecerPublico = parecerPublico;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public TipoParecer getTipoParecer() {
        return tipoParecer;
    }

    public void setTipoParecer(TipoParecer tipoParecer) {
        this.tipoParecer = tipoParecer;
    }

    public Integer getIdParecer() {
        return idParecer;
    }

    public void setIdParecer(Integer idParecer) {
        this.idParecer = idParecer;
    }

    public String getNomeTecnico() {
        return nomeTecnico;
    }

    public void setNomeTecnico(String nomeTecnico) {
        this.nomeTecnico = nomeTecnico;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getObservacao() { return observacao; }

    public void setObservacao(String observacao) { this.observacao = observacao; }
}
