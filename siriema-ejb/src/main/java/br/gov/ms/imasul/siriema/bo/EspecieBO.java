/**
 *
 */
package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Especie;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local(IEspecieBO.class)
@Stateless(name="EspecieBO")
public class EspecieBO extends BaseBO<Especie> implements IEspecieBO {

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.BaseBO#save(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	@Audited
	public Especie save(Especie model) throws SGIException {
		/*List<Especie> especies = dao.<Especie>runNamedQuery("Especie.findAllByNome").setParam("nome", model.getNome()).getResultList();
		if (especies != null && especies.size() > 0) {
			throw new SGIErrorException("Já existe Espécie cadastrada com esse nome.");
		}*/
		return super.save(model);
	}



}
