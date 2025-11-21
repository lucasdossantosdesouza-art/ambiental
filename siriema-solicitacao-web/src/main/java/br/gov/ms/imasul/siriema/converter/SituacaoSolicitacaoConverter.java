package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.SituacaoSolicitacao;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "situacaoSolicitacaoConverter")
public class SituacaoSolicitacaoConverter extends BaseEnumConverter<SituacaoSolicitacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
