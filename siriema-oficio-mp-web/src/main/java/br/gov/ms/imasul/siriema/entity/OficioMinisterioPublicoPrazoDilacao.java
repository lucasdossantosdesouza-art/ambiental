package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.Date;


@Entity
@Table(name = "f_OficioMinisterioPublicoPrazoDilacao")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@JsonTypeInfo(use=JsonTypeInfo.Id.NAME, include=JsonTypeInfo.As.PROPERTY, property="@class")
public class OficioMinisterioPublicoPrazoDilacao  extends BaseEntity {

    @JsonDeserialize
    @JoinColumn(name = "oficioMinisterioPublico_id")
    @ManyToOne
    private OficioMinisterioPublico oficioMinisterioPublico;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataAntesDilacao;

    private Integer diasDilacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataPosDilacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataSolicitacao;

    @JoinColumn(name = "usuarioSolicitante_id")
    @ManyToOne
    @JsonDeserialize
    private Pessoa usuarioSolicitante;


    public OficioMinisterioPublico getOficioMinisterioPublico() {
        return oficioMinisterioPublico;
    }

    public void setOficioMinisterioPublico(OficioMinisterioPublico oficioMinisterioPublico) {
        this.oficioMinisterioPublico = oficioMinisterioPublico;
    }

    public Date getDataAntesDilacao() {
        return dataAntesDilacao;
    }

    public void setDataAntesDilacao(Date dataAntesDilacao) {
        this.dataAntesDilacao = dataAntesDilacao;
    }

    public Integer getDiasDilacao() {
        return diasDilacao;
    }

    public void setDiasDilacao(Integer diasDilacao) {
        this.diasDilacao = diasDilacao;
    }

    public Date getDataPosDilacao() {
        return dataPosDilacao;
    }

    public void setDataPosDilacao(Date dataPosDilacao) {
        this.dataPosDilacao = dataPosDilacao;
    }

    public Date getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(Date dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public Pessoa getUsuarioSolicitante() {
        return usuarioSolicitante;
    }

    public void setUsuarioSolicitante(Pessoa usuarioSolicitante) {
        this.usuarioSolicitante = usuarioSolicitante;
    }
}
