package br.gov.ms.imasul.siriema.domain;

public enum TipoDocumentoTCRAE {

    /*0*/	TCRAE_CAR("Tcrae"),
    /*1*/	TRANSFERENCIA_COTAS("Transferência de Cotas");

    TipoDocumentoTCRAE(String valor) {
        this.valor = valor;
    }

    private final String valor;

    public String getValor() {
        return valor;
    }
}
