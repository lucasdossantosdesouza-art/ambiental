package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.AreaInteresse;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "areaInteresseConverter")
public class AreaInteresseConverter extends BaseEnumConverter<AreaInteresse>{

    private static final long serialVersionUID = 1L;
}
