package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.wrapper.EnquadramentoPrioridade;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

@Entity
@Table(name = "f_DetalhesSolicitacao")
@DiscriminatorValue(value = "desol")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetalhesSolicitacao extends BaseEntity implements Serializable {

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "enquadramentoPrioridade_id")
    private EnquadramentoPrioridade enquadramentoPrioridade;

    private String descricaoSolicitacao;

}
