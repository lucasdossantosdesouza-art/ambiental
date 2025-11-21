
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.DependenciaTipoProcessoOutorga;
import br.gov.ms.imasul.siriema.entity.TipoProcessoOutorga;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDependenciaTipoProcessoOutorgaBO extends IBaseBO<DependenciaTipoProcessoOutorga> {

	public List<DependenciaTipoProcessoOutorga> findAllByTipoProcessoOutorgaDependente(
			TipoProcessoOutorga tipoProcessoOutorga) throws SGIException;
	
}
			