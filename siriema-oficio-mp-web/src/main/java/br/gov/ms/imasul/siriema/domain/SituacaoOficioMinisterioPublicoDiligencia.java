package br.gov.ms.imasul.siriema.domain;

public enum SituacaoOficioMinisterioPublicoDiligencia {
    ABERTA(0, "Aberta"),
    EM_APROVACAO(1,"Em Aprovação"),
    CANCELADA(2, "Cancelada"),
    RESOLVIDA(3, "Resolvida"),
    RESPONDIDA(4, "Respondida"),
    ENVIADA(5, "Enviada");


    private Integer id;
    private String valor;

    SituacaoOficioMinisterioPublicoDiligencia(Integer id, String valor) {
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
