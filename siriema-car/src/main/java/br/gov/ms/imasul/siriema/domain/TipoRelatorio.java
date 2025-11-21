package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa qual a sigla dos Relatórios de TCRAE
 */
public enum TipoRelatorio {

    TERMO_COMPROMISSO_INSTITUICAO_DE_COTAS_DE_RESERVA_AMBIENTAL_ESTADUAL("TCICRAE"),
    TITULO_COTAS_RESERVA_AMBIENTAL_ESTADUAL("TCRAE"),
    TERMO_TRANSFERENCIA_COTAS_RESERVA_AMBIENTAL("TTCRAE"),
    TERMO_COMPENSACAO_RL("TCRL"),
    TERMO_CANCELAMENTO_RL("TCANRL"),
    TERMO_SOLICITACAO_COMPENSACAO_RL("TSCRL");

    private String siglaRelatorio;

    TipoRelatorio(String siglaRelatorio) {
        this.siglaRelatorio = siglaRelatorio;
    }

    public String getSiglaRelatorio() {
        return siglaRelatorio;
    }
}
