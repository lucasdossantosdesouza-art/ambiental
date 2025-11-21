package br.gov.ms.imasul.siriema.converter;


import br.gov.ms.imasul.siriema.domain.TipoRequerimento;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter( value="tipoRequerimentoConverter" )
public class TipoRequerimentoConverter extends BaseEnumConverter<TipoRequerimento> {

    private static final long serialVersionUID = 1L;
}

