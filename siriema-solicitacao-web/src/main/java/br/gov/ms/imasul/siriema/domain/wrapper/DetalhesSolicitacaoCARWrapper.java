package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.imasul.siriema.domain.CondicaoAnaliseSicar;
import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetalhesSolicitacaoCARWrapper extends BaseWrapper {

    private String carOrigem;
    private String carDestino;
    private CondicaoAnaliseSicar condicaoAnaliseSicar;

}
