package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublicoDiligencia;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "f_OficioMinisterioPublicoDiligencia")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@JsonTypeInfo(use=JsonTypeInfo.Id.NAME, include=JsonTypeInfo.As.PROPERTY, property="@class")
public class Diligencia extends BaseEntity implements Serializable {

    @Column(name = "situacaoOficioMinisterioPublicoDiligencia_id")
    @Enumerated(EnumType.ORDINAL)
    private SituacaoOficioMinisterioPublicoDiligencia situacaoOficioMinisterioPublicoDiligencia;

    @JsonDeserialize
    @JoinColumn(name = "oficioMinisterioPublico_id")
    @ManyToOne
    private OficioMinisterioPublico oficioMinisterioPublico;

    private String descricaoDeSolicitacao;

    @JoinColumn(name = "usuarioSolicitante_id")
    @ManyToOne
    private Pessoa pessoaSolicitante;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataSolicitacao;

    private String descricaoRespostaMinisterioPublico;

    @JoinColumn(name = "usuarioSolicitante_id", insertable = false, updatable = false)
    @ManyToOne
    private Pessoa usuarioRespostaMinisterioPublico;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataRespostaMinisterioPublico;

    @JoinColumn(name = "usuarioExclusao_id", insertable = false, updatable = false)
    @ManyToOne
    private Pessoa usuarioExclusao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataExclusao;

    private boolean ativo;

    public Diligencia() {
    }

    public SituacaoOficioMinisterioPublicoDiligencia getSituacaoOficioMinisterioPublicoDiligencia() {
        return situacaoOficioMinisterioPublicoDiligencia;
    }

    public void setSituacaoOficioMinisterioPublicoDiligencia(SituacaoOficioMinisterioPublicoDiligencia situacaoOficioMinisterioPublicoDiligencia) {
        this.situacaoOficioMinisterioPublicoDiligencia = situacaoOficioMinisterioPublicoDiligencia;
    }

    public OficioMinisterioPublico getOficioMinisterioPublico() {
        return oficioMinisterioPublico;
    }

    public void setOficioMinisterioPublico(OficioMinisterioPublico oficioMinisterioPublico) {
        this.oficioMinisterioPublico = oficioMinisterioPublico;
    }

    public String getDescricaoDeSolicitacao() {
        return descricaoDeSolicitacao;
    }

    public void setDescricaoDeSolicitacao(String descricaoDeSolicitacao) {
        this.descricaoDeSolicitacao = descricaoDeSolicitacao;
    }

    public Pessoa getPessoaSolicitante() {
        return pessoaSolicitante;
    }

    public void setPessoaSolicitante(Pessoa pessoaSolicitante) {
        this.pessoaSolicitante = pessoaSolicitante;
    }

    public Date getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(Date dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public String getDescricaoRespostaMinisterioPublico() {
        return descricaoRespostaMinisterioPublico;
    }

    public void setDescricaoRespostaMinisterioPublico(String descricaoRespostaMinisterioPublico) {
        this.descricaoRespostaMinisterioPublico = descricaoRespostaMinisterioPublico;
    }

    public Pessoa getUsuarioRespostaMinisterioPublico() {
        return usuarioRespostaMinisterioPublico;
    }

    public void setUsuarioRespostaMinisterioPublico(Pessoa usuarioRespostaMinisterioPublico) {
        this.usuarioRespostaMinisterioPublico = usuarioRespostaMinisterioPublico;
    }

    public Date getDataRespostaMinisterioPublico() {
        return dataRespostaMinisterioPublico;
    }

    public void setDataRespostaMinisterioPublico(Date dataRespostaMinisterioPublico) {
        this.dataRespostaMinisterioPublico = dataRespostaMinisterioPublico;
    }

    public Pessoa getUsuarioExclusao() {
        return usuarioExclusao;
    }

    public void setUsuarioExclusao(Pessoa usuarioExclusao) {
        this.usuarioExclusao = usuarioExclusao;
    }

    public Date getDataExclusao() {
        return dataExclusao;
    }

    public void setDataExclusao(Date dataExclusao) {
        this.dataExclusao = dataExclusao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

}