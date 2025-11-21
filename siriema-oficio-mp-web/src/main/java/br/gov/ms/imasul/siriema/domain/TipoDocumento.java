package br.gov.ms.imasul.siriema.domain;

public enum TipoDocumento {

    CPF(1, "CPF", "999.999.999-99"),
    CNPJ(2, "CNPJ", "99.999.999/9999-99");

    private Integer id;
    private String valor;
    private String mask;

    private TipoDocumento(Integer id, String valor) {
        this.id = id;
        this.valor = valor;
    }

    private TipoDocumento(Integer id, String valor, String mask) {
        this.id = id;
        this.valor = valor;
        this.mask = mask;
    }

    public Integer getId() {
        return id;
    }

    public String getValor() {
        return valor;
    }


    public String getMask() {
        return mask;
    }

}
