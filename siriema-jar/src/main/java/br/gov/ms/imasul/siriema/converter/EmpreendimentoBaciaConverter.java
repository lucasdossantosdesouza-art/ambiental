/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.EmpreendimentoBacia;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

/**
 * @author lcmaia
 *
 */
@FacesConverter(forClass=EmpreendimentoBacia.class)
public class EmpreendimentoBaciaConverter extends BaseConverter<EmpreendimentoBacia> {

	private static final long serialVersionUID = 1L;

}
