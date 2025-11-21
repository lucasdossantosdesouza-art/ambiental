package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.Etapa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import com.fasterxml.jackson.annotation.*;
import br.gov.ms.imasul.siriema.domain.SituacaoTramitacao;
import br.gov.ms.imasul.siriema.domain.TipoTramitacao;
import br.gov.ms.sgi.crud.annotation.SQLDate;

public class TramitacaoRequestDTO {

    private Integer id;

    /**
     * Comentário da tramitação
     */
    private String comentario;

    /**
     * Data de Criação dessa tramitação
     */
    private Date dataCriacao;

    /**
     * Data de Saída dessa tramitação
     */
    private Date dataSaida;

    /**
     * Data de Retenção dessa tramitação
     */
    private Date dataRetencao;

    /**
     * Identifica se a tramitação é pública ou não
     */
    private Boolean publico;

    /**
     * Parecer para justificar a Recusa
     */
    private String parecerRecusa;

    /**
     * Data de Aceitação dessa tramitação
     */
    private Date dataAceite;

    /**
     * Em que centro de Informação se encontra a Tramitação Atual
     */
    private CentroInformacaoRequestDTO centroInformacao;

    /**
     * Tecnico que está responsável pela Tramitação Atual do Processo Administrativo
     */
    private PessoaFisicaRequestDTO tecnico;

    /**
     * Tipo da Tramitação do Processo Administrativo
     */
    @Enumerated(EnumType.ORDINAL)
    private TipoTramitacao tipo;

    /**
     *
     */
    private EtapaRequestDTO etapa;

    /**
     * Status da Tramitação do Processo Administrativo
     */
    @Enumerated(EnumType.ORDINAL)
    private SituacaoTramitacao situacao;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Date getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(Date dataSaida) {
        this.dataSaida = dataSaida;
    }

    public Date getDataRetencao() {
        return dataRetencao;
    }

    public void setDataRetencao(Date dataRetencao) {
        this.dataRetencao = dataRetencao;
    }

    public Boolean getPublico() {
        return publico;
    }

    public void setPublico(Boolean publico) {
        this.publico = publico;
    }

    public String getParecerRecusa() {
        return parecerRecusa;
    }

    public void setParecerRecusa(String parecerRecusa) {
        this.parecerRecusa = parecerRecusa;
    }

    public Date getDataAceite() {
        return dataAceite;
    }

    public void setDataAceite(Date dataAceite) {
        this.dataAceite = dataAceite;
    }

    public CentroInformacaoRequestDTO getCentroInformacao() {
        return centroInformacao;
    }

    public void setCentroInformacao(CentroInformacaoRequestDTO centroInformacao) {
        this.centroInformacao = centroInformacao;
    }

    public PessoaFisicaRequestDTO getTecnico() {
        return tecnico;
    }

    public void setTecnico(PessoaFisicaRequestDTO tecnico) {
        this.tecnico = tecnico;
    }

    public TipoTramitacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoTramitacao tipo) {
        this.tipo = tipo;
    }

    public EtapaRequestDTO getEtapa() {
        return etapa;
    }

    public void setEtapa(EtapaRequestDTO etapa) {
        this.etapa = etapa;
    }

    public SituacaoTramitacao getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoTramitacao situacao) {
        this.situacao = situacao;
    }
}
