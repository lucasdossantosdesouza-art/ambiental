package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa qual a situação do TCRAE
 */

public enum SituacaoTcraeCar {

    /*0*/	PENDENTE(0, "Pendente"),
    /*1*/	REGULAR(1, "Regular"),
    /*2*/	AGUARDANDODOCUMENTACAO(2,"Aguardando Documentação"),
    /*3*/	CANCELADO(3,"Cancelado"),
    /*4*/	VENCIDO(4,"Vencido"),
    /*5*/	DOCUMENTACAORESPONDIDA(5,"Documentação Respondida"),
    /*6*/	EXCLUIDO(6,"Excluído"),
    /*7*/	RECUSADO(7,"Recusado"),
    /*8*/	SUSPENSO(8,"Suspenso");


    private final Integer id;

    private final String valor;

    private SituacaoTcraeCar(Integer id, String valor) {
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
