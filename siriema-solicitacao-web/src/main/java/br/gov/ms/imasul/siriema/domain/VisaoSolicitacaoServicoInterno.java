package br.gov.ms.imasul.siriema.domain;

public enum VisaoSolicitacaoServicoInterno {

    MINHA_PAUTA(0, "Minha Pauta", "minha_pauta.xhtml"),
    PAUTA_GERAL(1, "Pauta Geral", "pauta_geral.xhtml"),
    NOVAS_SOLICITACOES(2, "Novas Solicitações", "novas_solicitacoes.xhtml"),
    PESQUISAR(3, "Pesquisar", "localizar.xhtml");


    private int codigo;
    private String nome;
    private String path;

    VisaoSolicitacaoServicoInterno(int codigo, String nome, String path) {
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
