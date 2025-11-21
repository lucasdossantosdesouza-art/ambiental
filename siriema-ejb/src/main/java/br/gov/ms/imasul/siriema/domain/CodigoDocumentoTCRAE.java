package br.gov.ms.imasul.siriema.domain;

import org.javers.common.collections.Sets;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public enum CodigoDocumentoTCRAE {

    DOADOR_TERMO_COMPROMISSO("DTCTER", "Termo de Compromisso de Instituição de Cota de Reserva Ambiental", "Termo de Compromisso"), //fase 1
    DOADOR_TITULO_COTAS("DTCTIT","Título de Cotas de Reserva Ambiental Estadual", "Título de Cotas"), //fase 2
    BENEFICIARIO_SOLICITACAO_COMPENSACAO("BTCSOL","Solicitação de Compensação de Reserva Legal", "Solicitação de Compensação"), //fase 1
    BENEFICIARIO_TERMO_COMPENSACAO("BTCTER","Termo de Compensação de Reserva Legal", "Termo de Compensação"), //fase 2
    BENEFICIARIO_SOLICITACAO_CANCELAMENTO_COMPENSACAO("BTCSL","Solicitação de Cancelamento de Compensação de Reserva Legal", "Solicitação de Cancelamento"), //fase 1
    BENEFICIARIO_TERMO_CANCELAMENTO_COMPENSACAO("BTCTC","Termo de Cancelamento de Compensação de Reserva Legal", "Termo de Cancelamento"), //fase 2
    DOADOR_CERTIDAO_NEGATIVA_ITR("DCNITR","Certidão Negativa de Débitos do Imposto sobre a Propriedade Territorial Rural","Certificado de ITR"), //fase 2
    TRANSFERENCIA_SOLICITACAO("STCOTAS","Solicitação de Transferência de Cotas","Solicitação de Transferência"),
    TRANSFERENCIA_TERMO("TTCOTAS","Termo de Transferência de Cotas","Termo de Transferência");

    private String codigo;
    private String descricao;
    private String descricaoReduzida;

    CodigoDocumentoTCRAE(String codigo, String descricao, String descricaoReduzida) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.descricaoReduzida = descricaoReduzida;
    }


    public static List<CodigoDocumentoTCRAE> getCodigosDocumentosTCRAECARParaAnalisarDocumentacao() {
        Set<CodigoDocumentoTCRAE> codigos = EnumSet.allOf(CodigoDocumentoTCRAE.class);
        codigos.removeAll(Sets.asSet(DOADOR_TERMO_COMPROMISSO, BENEFICIARIO_SOLICITACAO_COMPENSACAO));
        return new ArrayList(codigos);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricaoReduzida() {
        return descricaoReduzida;
    }

    public void setDescricaoReduzida(String descricaoReduzida) {
        this.descricaoReduzida = descricaoReduzida;
    }
}
