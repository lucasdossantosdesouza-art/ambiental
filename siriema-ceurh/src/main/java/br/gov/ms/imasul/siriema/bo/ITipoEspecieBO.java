/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.TipoEspecie;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author helton
 *
 */
public interface ITipoEspecieBO extends IBaseBO<TipoEspecie> {

	public List<TipoEspecie> getTipoEspecie() throws SGIException;
	
}
