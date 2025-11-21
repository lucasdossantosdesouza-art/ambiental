package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Modalidade;
import br.gov.ms.imasul.siriema.entity.ModalidadePeriodo;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author Helton M. Leite
 *
 */
@Local
public interface IModalidadePeriodoBO extends IBaseBO<ModalidadePeriodo>{

	public List<ModalidadePeriodo> getListPeriodoModalidadePesca(Modalidade modalidade) throws SGIException;
}