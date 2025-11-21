package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;


@FacesConverter(value = "biomaConverter")
public class BiomaConverter extends BaseConverter<Bioma>{
	
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
}
