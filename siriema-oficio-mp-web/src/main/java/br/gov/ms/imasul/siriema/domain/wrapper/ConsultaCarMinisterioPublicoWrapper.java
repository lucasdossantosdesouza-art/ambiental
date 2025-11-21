package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultaCarMinisterioPublicoWrapper extends BaseWrapper {

    private Integer idcar;
    private String numero;
    private String nomeImovel;
    private String municipio;
    private List<ParticipeCarWrapper> participes;
    private SituacaoCar situacaoCar;
    private String etapa;
    private String codigoImovelSicar;

}
