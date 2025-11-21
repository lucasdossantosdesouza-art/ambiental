package br.gov.ms.imasul.siriema.domain.wrapper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarSolicitacaoWrapper implements Serializable {

    private Integer idCar;
    private String numero;

}
