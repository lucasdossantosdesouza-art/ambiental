package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.TipoEspecie;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(ITipoEspecieBO.class)
@Stateless(name = "TipoEspecieBO")
public class TipoEspecieBO extends BaseBO<TipoEspecie> implements ITipoEspecieBO {
	
	/**
	 * 
	 */
	@Override
	public List<TipoEspecie> getTipoEspecie() throws SGIException {
		try {
			return dao.<TipoEspecie> runNamedQuery("TipoEspecie.findAll").getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
}