package br.gov.ms.imasul.siriema.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public enum SituacaoSolicitacao {

    CRIADA(0, "Criada"),
    ACEITA(1, "Aceita"),
    INDEFERIDA(2, "Indeferida"),
    DEFERIDA(3, "Deferida");

    private Integer id;
    private String valor;
}
