package br.gov.ms.imasul.siriema.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public enum TipoSolicitacao {
    SERVICO_TCRAE(0, "Cancelamento de Transação de TCRAE"),
    RETIF_REMEMBRAMENTO(1, "Liberação de Retificação"),
    RETIF_TCRAE(2, "Outras Solicitações"),
    PRIORI_CAR(3, "Prioridade de Análise de CAR"),
    CANCELAMENTO_CAR(4, "Autorização para Cancelamento de CAR"),
    PESCA_COMERCIAL(5, "Solicitação de Guia de Recolhimento para Autorização Ambiental de Pesca Comercial");

    private Integer id;
    private String valor;

    TipoSolicitacao(int id, String valor) {
        this.id = id;
        this.valor = valor;
    }
}
