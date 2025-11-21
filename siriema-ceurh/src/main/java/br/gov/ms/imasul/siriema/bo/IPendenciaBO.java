/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.Pendencia;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author helton
 *
 */
public interface IPendenciaBO extends IBaseBO<Pendencia> {

	public List<Pendencia> findAllByDeclaracaoUsoId(Integer id) throws SGIException;

	public List<Pendencia> findAllAbertasByDeclaracaoUsoId(Integer id) throws SGIException;
}
