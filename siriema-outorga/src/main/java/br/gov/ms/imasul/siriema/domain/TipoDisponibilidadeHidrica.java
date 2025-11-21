package br.gov.ms.imasul.siriema.domain;

public enum TipoDisponibilidadeHidrica {

    CAPTACAOSUPERFICIAL(0, "CAPTAÇÃO SUPERFICIAL"),
    BARRAMENTO(1, "BARRAMENTO"),
    LANCAMENTO(2, "LANÇAMENTO");

    private TipoDisponibilidadeHidrica(Integer id, String valor) {
        this.id = id;
        this.valor = valor;
    }

    private final Integer id;

    private final String valor;

    public String getValor() {
        return valor;
    }

    public Integer getId() {
        return id;
    }

}
