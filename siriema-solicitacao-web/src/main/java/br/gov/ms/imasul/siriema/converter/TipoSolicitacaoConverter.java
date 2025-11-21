package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.TipoSolicitacao;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "tipoSolicitacaoConverter")
public class TipoSolicitacaoConverter extends BaseEnumConverter<TipoSolicitacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
