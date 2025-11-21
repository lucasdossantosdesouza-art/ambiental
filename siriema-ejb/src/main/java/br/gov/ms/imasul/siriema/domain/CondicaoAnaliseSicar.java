package br.gov.ms.imasul.siriema.domain;

import java.util.Arrays;
import java.util.List;

public enum CondicaoAnaliseSicar {

    AGUARDANDO_ANALISE(0, "Aguardando Análise", ""),
    EM_ANALISE(1, "Em análise", ""),
    ANALISADO_SEM_PENDENCIAS(2, "Analisado sem pendências", ""),
    ANALISADO_COM_PENDENCIAS_AGUARDANDO_RETIFICACAO(3, "Analisado com pendências, aguardando retificação", ""),
    ANALISADO_COM_PENDENCIAS_AGUARDANDO_APRESENTACAO_DOCUMENTOS(4, "Analisado com pendências, aguardando apresentação de documentos", ""),
    ANALISADO_COM_PENDENCIAS_AGUARDANDO_RETIFICACAO_E_OU_DOCUMENTOS(5, "Analisado com pendências, aguardando retificação e/ou apresentação de documentos", ""),
    ANALISADO_AGUARDANDO_REGULARIZACAO_AMBIENTAL(6, "Analisado, aguardando regularização ambiental (Lei 12.651/12)", ""),
    ANALISADO_COM_PENDENCIAS_AGUARDANDO_ATENDIMENTO_OUTRAS_RESTRICOES(7, "Analisado com pendências , aguardando atendimento a outras restrições", ""),
    CANCELADO_DECISAO_JUDICIAL(8, "Cancelado por decisão judicial", "Decisão Judicial"),
    CANCELADO_DECISAO_ADMINISTRATIVA(9, "Cancelado por decisão administrativa", "Decisão Administrativa"),
    CANCELADO_SOLICITACAO_PROPRIETARIO(10,"Cancelado por solicitação do proprietário", "Solicitação do Proprietário");

    private Integer id;
    private String valor;
    private String descricao;

    public static List<CondicaoAnaliseSicar> getGrupoCancelados(){
        return Arrays.asList(CondicaoAnaliseSicar.CANCELADO_DECISAO_JUDICIAL,
                CondicaoAnaliseSicar.CANCELADO_DECISAO_ADMINISTRATIVA);
    }

    CondicaoAnaliseSicar() {
    }

    CondicaoAnaliseSicar(Integer id, String valor, String descricao) {
        this.id = id;
        this.valor = valor;
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
