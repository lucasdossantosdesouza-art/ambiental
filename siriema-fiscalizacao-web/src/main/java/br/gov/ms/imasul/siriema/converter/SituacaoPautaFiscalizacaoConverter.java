package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.SituacaoPauta;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "situacaoPautaFiscalizacaoConverter")
public class SituacaoPautaFiscalizacaoConverter extends BaseEnumConverter<SituacaoPauta> {
	private static final long serialVersionUID = 1L;
}