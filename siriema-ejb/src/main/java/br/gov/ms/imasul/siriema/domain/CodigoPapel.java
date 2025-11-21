package br.gov.ms.imasul.siriema.domain;


public enum CodigoPapel {

    REQUERENTE,
    REQUERENTE_TRANSFERENCIA,
    PROCURADOR,
    RESPONSAVEL_TECNICO;

    CodigoPapel() {
    }

    public String getValue() {
        return name().toLowerCase();
    }
}
