
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.entity.DependenciaTipoProcessoOutorga;
import br.gov.ms.imasul.siriema.entity.TipoProcessoOutorga;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "DependenciaTipoProcessoOutorgaBO")
@Local(IDependenciaTipoProcessoOutorgaBO.class)
public class DependenciaTipoProcessoOutorgaBO extends BaseBO<DependenciaTipoProcessoOutorga> implements IDependenciaTipoProcessoOutorgaBO {
	
	/**
	 * 
	 */
	@Override
	public List<DependenciaTipoProcessoOutorga> findAllByTipoProcessoOutorgaDependente(TipoProcessoOutorga tipoProcessoOutorga) throws SGIException {
		try {
			return dao.<DependenciaTipoProcessoOutorga> runNamedQuery("DependenciaTipoProcessoOutorga.findAllByTipoProcessoOutorgaDependente")
						.setParam("tipoProcessoOutorgaDependente", tipoProcessoOutorga).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
}
			