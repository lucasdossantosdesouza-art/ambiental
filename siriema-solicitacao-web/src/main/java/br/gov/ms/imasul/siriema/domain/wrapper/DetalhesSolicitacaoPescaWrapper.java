package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.imasul.siriema.domain.TipoRequerimento;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetalhesSolicitacaoPescaWrapper extends BaseWrapper {

    private String rios;
    private String numeroAutorizacao;
    private TipoRequerimento tipoRequerimento;
    private List<Municipio> municipios = new ArrayList<>();

}
