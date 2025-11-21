package br.gov.ms.imasul.siriema.domain;

public enum OrigemDemanda {

    PODER_JUDICIARIO("Poder Judiciário"),
    MINISTERIO_PUBLICO_ESTADUAL("Ministério Público Estadual"),
    MINISTERIO_PUBLICO_FEDERAL("Ministério Público Federal"),
    MINISTERIO_PUBLICO_TRABALHO("Ministério Público Trabalho"),
    POLICIA_FEDERAL("Polícia Federal"),
    CCR("CCR"),
    E_OUV("e-OUV"),
    DENUNCIA("Denúncia"),
    PMA("PMA"),
    IBAMA("IBAMA"),
    SEMAGRO("SEMAGRO"),
    PGE("PGE"),
    DECAT("DECAT"),
    DNPM("DNPM"),
    INCRA("INCRA"),
    FUNAI("FUNAI"),
    PREFEITURAS("Prefeituras"),
    IMASUL_CI("IMASUL/C.I."),
    AUTO_DE_INFRACAO("Auto de Infração"),
    ATIVIDADES_LICENCIAVEIS_RECURSOS_FLORESTAIS("Atividades Licenciáveis - Recursos Florestais"),
    ATIVIDADES_LICENCIAVEIS_RESIDUOS_SOLIDOS("Atividades Licenciáveis - Resíduos Sólidos"),
    ATIVIDADES_LICENCIAVEIS_AGROPASTORIL("Atividades Licenciáveis - Agropastoril"),
    ATIVIDADES_LICENCIAVEIS_INDUSTRIAL("Atividades Licenciáveis - Industrial"),
    ATIVIDADES_LICENCIAVEIS_INFRAESTRUTURA("Atividades Licenciáveis - Infraestrutura"),
    ATIVIDADES_LICENCIAVEIS_MINERACAO("Atividades Licenciáveis - Mineração"),
    ATIVIDADES_LICENCIAVEIS_TURISMO("Atividades Licenciáveis - Turismo"),
    OPERACOES("Operações"),
    EMERGENCIAIS_AMBIENTAIS("Emergências Ambientais"),
    GEPOA("GEPOA"),
    OUTROS("Outros");

    private final String valor;

    OrigemDemanda(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
