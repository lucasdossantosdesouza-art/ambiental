package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoProcessoSolicitacaoServicoWrapper extends BaseWrapper {

    private String nome;
    private String descricao;
    private String sigla;
    private String path;

}
