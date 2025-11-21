package br.gov.ms.imasul.siriema.domain;


public enum TipoDiligencia {

    VISTORIA (0, "Vistoria"),
    OUTROS (1, "Outros");

    private Integer id;
    private String valor;

    TipoDiligencia(Integer id, String valor) {
        this.id = id;
        this.valor = valor;
    }

    public Integer getId() {
        return id;
    }

    public String getValor() {
        return valor;
    }
}

