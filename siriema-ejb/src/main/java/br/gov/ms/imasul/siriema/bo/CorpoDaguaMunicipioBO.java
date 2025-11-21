/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.CorpoDaguaMunicipio;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;


/**
 * @author lcmaia
 *
 */
public class CorpoDaguaMunicipioBO  extends BaseNonEjbBO<CorpoDaguaMunicipio>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public CorpoDaguaMunicipioBO() {
	}
	
	
	public List<CorpoDaguaMunicipio> findAllByCorpoDagua(CorpoDagua model) throws SGIException {
		if (model != null) {
			return dao.<CorpoDaguaMunicipio>runNamedQuery("CorpoDaguaMunicipio.findAllByCorpoDagua").setParam("corpoDagua", model).getResultList();
		}
		return null;
	}

	
}
