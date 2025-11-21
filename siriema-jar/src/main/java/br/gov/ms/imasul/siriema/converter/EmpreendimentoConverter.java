/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

/**
 * @author Rafael César
 *
 */
@FacesConverter(value="empreendimentoConverter")
public class EmpreendimentoConverter extends BaseConverter<Empreendimento> {

	private static final long serialVersionUID = 1L;

}