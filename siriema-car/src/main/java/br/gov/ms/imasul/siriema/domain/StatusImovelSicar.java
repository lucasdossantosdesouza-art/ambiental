package br.gov.ms.imasul.siriema.domain;

public enum StatusImovelSicar {

    ATIVO(0, "ATIVO"),
    PENDENTE(1, "PENDENTE"),
    CANCELADO(2, "CANCELADO");

    private Integer id;
    private String valor;

    StatusImovelSicar(Integer id, String valor) {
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
