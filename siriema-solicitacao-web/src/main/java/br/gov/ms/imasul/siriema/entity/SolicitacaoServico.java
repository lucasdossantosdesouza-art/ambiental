package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.SituacaoSolicitacao;
import br.gov.ms.imasul.siriema.domain.TipoSolicitacao;
import br.gov.ms.imasul.siriema.domain.wrapper.EnquadramentoPrioridade;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "f_SolicitacaoServico")
@DiscriminatorValue(value = "solse")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@Data
@AllArgsConstructor
public class SolicitacaoServico extends ProcessoAdministrativo implements Serializable{

    @JoinColumn(name = "usuarioSolicitante_id")
    @ManyToOne
    @JsonBackReference
    private Pessoa usuarioSolicitante;

    private String descricaoSolicitacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataEdicao;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "situacaoSolicitacao_id")
    private SituacaoSolicitacao situacaoSolicitacao;

    @Transient
    private TipoSolicitacao tipoSolicitacao;

    private String arquivoResposta;

    private String descricaoResposta;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataResposta;

    @JoinColumn(name = "tecnicoResponsavel")
    @ManyToOne
    @JsonManagedReference
    private Pessoa tecnicoResponsavel;

    @Column(name = "detalhesSolicitacao_id")
    private DetalhesSolicitacao detalhesSolicitacao;

    public SolicitacaoServico() {
        super();
    }

    public TipoSolicitacao getTipoSolicitacao() {
        for(TipoSolicitacao tipoSolicitacao : TipoSolicitacao.values()) {
            if(tipoSolicitacao.toString().equals(this.getTipoProcesso().getSigla())) {
                return tipoSolicitacao;
            }
        }
        return null;
    }
}
