/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.domain.TipoCultura;
import br.gov.ms.imasul.siriema.entity.Cultura;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author helton
 *
 */
public interface ICulturaBO extends IBaseBO<Cultura> {

	public List<Cultura> findAllByTipoCultura(TipoCultura tipoCultura) throws SGIException;
	
}
