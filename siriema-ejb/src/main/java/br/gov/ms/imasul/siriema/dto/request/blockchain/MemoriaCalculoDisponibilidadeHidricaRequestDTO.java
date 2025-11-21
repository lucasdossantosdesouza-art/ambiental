package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;
import javax.persistence.*;

public class MemoriaCalculoDisponibilidadeHidricaRequestDTO {

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataCriacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataEnvioFila;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataRetornoFila;

    private Boolean statusFila;

    private PessoaRequestDTO tecnico;


    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Date getDataEnvioFila() {
        return dataEnvioFila;
    }

    public void setDataEnvioFila(Date dataEnvioFila) {
        this.dataEnvioFila = dataEnvioFila;
    }

    public Date getDataRetornoFila() {
        return dataRetornoFila;
    }

    public void setDataRetornoFila(Date dataRetornoFila) {
        this.dataRetornoFila = dataRetornoFila;
    }

    public Boolean getStatusFila() {
        return statusFila;
    }

    public void setStatusFila(Boolean statusFila) {
        this.statusFila = statusFila;
    }

    public PessoaRequestDTO getTecnico() {
        return tecnico;
    }

    public void setTecnico(PessoaRequestDTO tecnico) {
        this.tecnico = tecnico;
    }
}
