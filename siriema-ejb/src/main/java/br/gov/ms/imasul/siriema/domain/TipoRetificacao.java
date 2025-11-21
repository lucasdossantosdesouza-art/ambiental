package br.gov.ms.imasul.siriema.domain;

public enum TipoRetificacao {

    TOTAL("Retificação Total"),
    DOCUMENTAL("Retificação Documental");

    private String descricao;

    public String getNome() {
        return descricao;
    }

    public void setNome(String descricao) {
        this.descricao = descricao;
    }

    TipoRetificacao(String descricao) {
        this.descricao = descricao;
    }
}
