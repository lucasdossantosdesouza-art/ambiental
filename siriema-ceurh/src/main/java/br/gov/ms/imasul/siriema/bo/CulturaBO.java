/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoCultura;
import br.gov.ms.imasul.siriema.entity.Cultura;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author helton
 *
 */
@Local(ICulturaBO.class)
@Stateless(name="CulturaBO")
public class CulturaBO extends BaseBO<Cultura> implements ICulturaBO {

	@Override
	public List<Cultura> findAllByTipoCultura(TipoCultura tipoCultura) throws SGIException {
		return dao.<Cultura>runNamedQuery("Cultura.findAllByTipoCultura").setParam("tipoCultura", tipoCultura).getResultList();
	}
}
