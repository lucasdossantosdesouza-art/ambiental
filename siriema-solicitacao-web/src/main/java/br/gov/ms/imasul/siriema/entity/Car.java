package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import lombok.AllArgsConstructor;
import lombok.Data;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;


@Entity
@Table(name = "f_CAR")
@DiscriminatorValue(value = "carro")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@Data
@AllArgsConstructor
public class Car extends ProcessoAdministrativo {

    private static final long serialVersionUID = 1L;

    public Car() {
        super();
    }

    @JoinColumn(name = "pessoaCadastrante_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa pessoaCadastrante;

    @Column(name = "situacaoCar_id")
    @Enumerated(EnumType.ORDINAL)
    private SituacaoCar situacaoCar;

    private Boolean solicitacaoDeCancelamentoDeferida;

}