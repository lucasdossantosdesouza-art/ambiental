package br.gov.ms.imasul.siriema.domain;

/**
 * Created by vtagliaferro on 27/08/18.
 */
public enum MotivoCancelamentoDeclaracaoUso {

    EXCLUSAO_PROCESSO("EXCLUSÃO DO PROCESSO"),
    VENCIMENTO_BOLETO("NÃO PAGAMENTO DO BOLETO DO PROCESSO"),
    CANCELAMENTO_PROCESSO("CANCELAMENTO DO PROCESSO"),
    NAO_CUMPRIMENTO_OFICIO_PENDENCIA("NAO CUMPRIMENTO DO PRAZO DO OFICIO DE PENDÊNCIA DO PROCESSO");

    private MotivoCancelamentoDeclaracaoUso(String valor) {
        this.valor = valor;
    }

    private final String valor;

    public String getValor() {
        return valor;
    }

}
