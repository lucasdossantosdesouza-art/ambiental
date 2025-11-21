package br.com.nexen.florestal.model;

public enum DocumentoReferente {
    PESSOA("Pessoa"),
    IMOVEL("Imóvel"),
    EMPREENDIMENTO("Empreendimento"),
    PROCESSO("Processo"),
    MUDANCA_DE_NOME_RAZAO_SOCIAL("Mudança de Nome/Razão Social"),
    PESSOA_GRF("Pessoa GRF");

    DocumentoReferente(String valor) {
        this.valor = valor;
    }

    /**
     *
     */
    private final String valor;

    /**
     *
     */
    public String getValor() {
        return valor;
    }

}