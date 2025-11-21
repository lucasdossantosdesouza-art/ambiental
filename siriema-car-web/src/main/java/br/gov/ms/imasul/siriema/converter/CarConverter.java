package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "carConverter")
public class CarConverter extends BaseConverter<CAR> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
}
