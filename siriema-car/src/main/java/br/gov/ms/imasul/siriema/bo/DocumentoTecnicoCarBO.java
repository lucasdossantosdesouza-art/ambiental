package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.entity.DocumentoTecnicoCar;
import br.gov.ms.sgi.crud.bo.BaseBO;

@Default
@Stateless(name = "DocumentoTecnicoCarBO")
@Local(IDocumentoTecnicoCarBO.class)
public class DocumentoTecnicoCarBO extends BaseBO<DocumentoTecnicoCar> implements IDocumentoTecnicoCarBO {

}
