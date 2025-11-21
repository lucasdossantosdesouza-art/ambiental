
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ModeloPendencia;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IModeloPendenciaBO extends IBaseBO<ModeloPendencia> {

	public List<ModeloPendencia> findAllByCategoria(CategoriaProcessoAdministrativo categoria) throws SGIException;
	
}
			