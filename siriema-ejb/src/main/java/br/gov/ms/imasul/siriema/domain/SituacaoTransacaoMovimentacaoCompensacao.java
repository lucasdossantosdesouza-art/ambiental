package br.gov.ms.imasul.siriema.domain;

public enum SituacaoTransacaoMovimentacaoCompensacao {

    PENDENTE(0,"Pendente"),
    ACEITA(1,"Aceita"),
    RECUSADA(2,"Recusada"),
    AGUARDANDODOCUMENTACAO(3,"Aguardando Documentação"),
    DOCUMENTACAORESPONDIDA(4,"Documentação Respondida"),
    APROVADA(5,"Aprovada"),
    CANCELADA(6, "Cancelada");


    private final Integer id;

    private final String valor;

    private SituacaoTransacaoMovimentacaoCompensacao(Integer id, String valor) {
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
