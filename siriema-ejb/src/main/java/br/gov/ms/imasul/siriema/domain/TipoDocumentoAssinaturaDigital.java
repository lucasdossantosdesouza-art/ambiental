package br.gov.ms.imasul.siriema.domain;

public enum TipoDocumentoAssinaturaDigital {

    LICENCA("Licença"),
    PORTARIA("Portaria");

    private String valor;

    TipoDocumentoAssinaturaDigital(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }


}
