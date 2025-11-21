package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.TipoDiligencia;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "tipoDiligenciaConverter")
public class TipoDiligenciaConverter extends BaseEnumConverter<TipoDiligencia> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

}
