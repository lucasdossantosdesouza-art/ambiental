package br.gov.ms.imasul.siriema.domain;

public enum SituacaoTransferencia {

    PENDENTE(0,"Pendente"),
    ACEITA(1,"Aceita"),
    RECUSADA(2,"Recusada"),
    ENVIADA(3,"Enviada"),
    AGUARDANDODOCUMENTACAO(4,"Aguardando Documentação"),
    DOCUMENTACAORESPONDIDA(5,"Documentação Respondida"),
    APROVADA(6,"Aprovada"),
    CANCELADA(7, "Cancelada");

    private final Integer id;

    private final String valor;

    private SituacaoTransferencia(Integer id, String valor) {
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
