package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.CondicaoAnaliseSicar;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "condicaoAnaliseSicarConverter")
public class CondicaoAnaliseSicarConverter extends BaseEnumConverter<CondicaoAnaliseSicar> {

    private static final long serialVersionUID = 1L;

}
