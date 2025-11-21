package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.AreaInteresse;
import br.gov.ms.imasul.siriema.domain.wrapper.EnquadramentoPrioridade;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "enquadramentoPrioridadeConverter")
public class EnquadramentoPrioridadeConverter extends BaseEnumConverter<EnquadramentoPrioridade>{

    private static final long serialVersionUID = 1L;
}
