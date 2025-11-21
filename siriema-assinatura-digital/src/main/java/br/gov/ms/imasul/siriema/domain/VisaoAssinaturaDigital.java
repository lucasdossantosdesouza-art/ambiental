package br.gov.ms.imasul.siriema.domain;

public enum VisaoAssinaturaDigital {

    MINHA_PAUTA(0, "Minha Pauta", "minha_pauta.xhtml");

    private int codigo;
    private String nome;
    private String path;

    VisaoAssinaturaDigital(int codigo, String nome, String path) {
        this.codigo = codigo;
        this.nome = nome;
        this.path = path;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getPath() {
        return path;
    }
}
