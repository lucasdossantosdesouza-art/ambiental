package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa qual a situação do TCRAE
 */

public enum SituacaoLaudoTecnicoGRF {

    /*0*/	CRIADO(0, "Criado"),
    /*1*/	CONCLUIDO(1, "Concluído"),
    /*2*/	EXCLUIDO(2,"Excluído");



    private final Integer id;

    private final String valor;

    private SituacaoLaudoTecnicoGRF(Integer id, String valor) {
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
