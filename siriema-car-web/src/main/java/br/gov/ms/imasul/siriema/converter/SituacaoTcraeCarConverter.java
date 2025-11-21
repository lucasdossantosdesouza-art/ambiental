package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "situacaoTcraeCarConverter")
public class SituacaoTcraeCarConverter extends BaseEnumConverter<SituacaoTcraeCar> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
}
