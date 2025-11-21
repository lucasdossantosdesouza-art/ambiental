package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.imasul.siriema.domain.AreaInteresse;
import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaServicoWrapper extends BaseWrapper {

    private String valor;
    private AreaInteresse areaInteresse;
}
