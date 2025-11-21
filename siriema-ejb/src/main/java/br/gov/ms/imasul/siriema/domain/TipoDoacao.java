package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

@Named
public enum TipoDoacao {

    DE_PESCADO("De Pescado"),
    FLORESTAL("Florestal"),
    OUTROS("Outros");

    private final String valor;

    TipoDoacao(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
