package br.gov.ms.imasul.siriema.converter;


import br.gov.ms.imasul.siriema.domain.SituacaoContestacaoColeta;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(forClass = SituacaoContestacaoColeta.class)
public class SituacaoContestacaoColetaConverterClass  extends BaseEnumConverter<SituacaoContestacaoColeta> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
}
