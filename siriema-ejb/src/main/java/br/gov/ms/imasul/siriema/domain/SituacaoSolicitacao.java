package br.gov.ms.imasul.siriema.domain;

public enum SituacaoSolicitacao {

    CRIADA(0, "Criada"),
    ACEITA(1, "Aceita"),
    INDEFERIDA(2, "Indeferida"),
    DEFERIDA(3, "Deferida");

    private Integer id;
    private String valor;

    SituacaoSolicitacao(Integer id, String valor) {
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
