package br.gov.ms.imasul.siriema.domain.wrapper;


import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class OficioMinisterioPublicoPrazoDilacaoWrapper extends BaseWrapper {

    private Integer idOficioMinisterioPublico;

    private Date dataAntesDilacao;

    private Integer diasDilacao;

    private Date dataPosDilacao;

    private Date dataSolicitacao;

    private Integer idUsuarioSolicitante;

    private String nomeUsuarioSolicitante;

    public OficioMinisterioPublicoPrazoDilacaoWrapper(){}

}
