package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.converter.CondicaoAnaliseSicarConverter;
import br.gov.ms.imasul.siriema.domain.CondicaoAnaliseSicar;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "f_DetalhesSolicitacaoCAR")
@DiscriminatorValue(value = "dscar")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetalhesSolicitacaoCAR extends DetalhesSolicitacao {

    @JoinColumn(name = "carOrigem_id")
    @ManyToOne(targetEntity = Car.class)
    private Car carOrigem;

    @JoinColumn(name = "carDestino_id")
    @ManyToOne(targetEntity = Car.class)
    private Car carDestino;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "condicaoAnaliseSicar_id")
    private CondicaoAnaliseSicar condicaoAnaliseSicar;

}
