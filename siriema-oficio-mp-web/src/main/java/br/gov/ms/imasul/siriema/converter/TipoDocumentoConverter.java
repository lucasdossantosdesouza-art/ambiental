package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.TipoDocumento;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "tipoDocumentoConverter")
public class TipoDocumentoConverter extends BaseEnumConverter<TipoDocumento> {

    private static final long serialVersionUID = 1L;
}
