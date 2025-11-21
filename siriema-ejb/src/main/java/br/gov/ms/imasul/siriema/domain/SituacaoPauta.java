package br.gov.ms.imasul.siriema.domain;

public enum SituacaoPauta {

    EM_ELABORACAO("Em Elaboração"),
    AGUARDANDO_RECEBIMENTO_NA_FISCALIZACAO_MOVEL("Aguardando Recebimento na Fiscalização Móvel"),
    AGUARDANDO_REALIZACAO("Aguardando Realização"),
    REALIZANDO("Realizando"),
    NAO_REALIZADA("Não Realizada"),
    REALIZADA("Realizada"),
    EXCLUIDA("Excluída");

    private final String valor;

    SituacaoPauta(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
