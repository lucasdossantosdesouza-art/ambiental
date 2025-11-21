package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetalhesSolicitacaoWrapper extends BaseWrapper {

    private EnquadramentoPrioridade enquadramentoPrioridade;
    private String descricaoSolicitacao;
    private DetalhesSolicitacaoCARWrapper detalhesSolicitacaoCARWrapper;
    private DetalhesSolicitacaoPescaWrapper detalhesSolicitacaoPescaWrapper;

}
