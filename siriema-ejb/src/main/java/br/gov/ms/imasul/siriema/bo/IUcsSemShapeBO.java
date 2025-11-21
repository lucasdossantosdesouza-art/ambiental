package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.UcsSemShape;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.List;

@Local
public interface IUcsSemShapeBO extends IBaseBO<UcsSemShape> {

    List<UcsSemShape> findAllInMunicipio(String codigoIBGE) throws SGIException;

}