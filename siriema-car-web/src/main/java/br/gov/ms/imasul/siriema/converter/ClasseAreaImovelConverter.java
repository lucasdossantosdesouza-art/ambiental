package br.gov.ms.imasul.siriema.converter;


import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;



@FacesConverter(value = "tipoClasseAreaImovelConverter")
public class ClasseAreaImovelConverter extends BaseEnumConverter<ClasseAreaImovel> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

}
