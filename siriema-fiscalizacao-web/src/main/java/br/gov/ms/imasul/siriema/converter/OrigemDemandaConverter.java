
package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.OrigemDemanda;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "origemDemandaConverter")
public class OrigemDemandaConverter extends BaseEnumConverter<OrigemDemanda> {
	private static final long serialVersionUID = 1L;
}