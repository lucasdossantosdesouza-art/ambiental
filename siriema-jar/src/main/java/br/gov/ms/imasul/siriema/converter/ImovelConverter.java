/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

@FacesConverter(value="imovelConverter")
public class ImovelConverter extends BaseConverter<Imovel> {

	private static final long serialVersionUID = 1L;

}