/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

@FacesConverter(value="processoConverter")
public class ProcessoConverter extends BaseConverter<Processo>{
	
	private static final long serialVersionUID = 1L;
}
