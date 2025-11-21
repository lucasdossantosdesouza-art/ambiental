package br.gov.ms.imasul.siriema.domain;

public enum SituacaoItemPauta {

    AGUARDANDO_REALIZACAO("Aguardando Realização"),
    NAO_REALIZADA("Não Realizada"),
    REALIZADA("Realizada");

    private final String valor;

    SituacaoItemPauta(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
