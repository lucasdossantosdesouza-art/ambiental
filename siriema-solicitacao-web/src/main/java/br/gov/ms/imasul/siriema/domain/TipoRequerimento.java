package br.gov.ms.imasul.siriema.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum TipoRequerimento {

    AUTORIZACAO(0, "Autorização Ambiental - AA"),
    SEGUNDA_VIA(1,"2ª Via da Autorização Ambiental"),
    RENOVACAO(2, "Renovação de Autorização Ambiental - RAA");

    private Integer id;
    private String descricao;
}
