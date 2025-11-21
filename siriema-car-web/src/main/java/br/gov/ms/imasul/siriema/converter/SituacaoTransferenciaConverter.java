package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.SituacaoTransferencia;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

import javax.faces.convert.FacesConverter;

@FacesConverter(value = "situacaoTransferenciaConverter")
public class SituacaoTransferenciaConverter extends BaseEnumConverter<SituacaoTransferencia> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
}
