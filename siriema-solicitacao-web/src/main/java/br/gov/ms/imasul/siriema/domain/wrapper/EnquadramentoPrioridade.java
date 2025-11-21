package br.gov.ms.imasul.siriema.domain.wrapper;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum EnquadramentoPrioridade {
    ESTATUTO_IDOSO(1, "Estatuto do Idoso"),
    OUTRO(0, "Outro");

    private Integer id;
    private final String valor;

}
