package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.CondicionanteEspecifica;
import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */

public class CondicionanteEspecificaBO extends BaseNonEjbBO<CondicionanteEspecifica> {
	
	public CondicionanteEspecificaBO() {

	}
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public List<CondicionanteEspecifica> findAllByIdProcesso(Integer idProcesso) {
		try {
			List<CondicionanteEspecifica> ce = dao.<CondicionanteEspecifica> runNamedQuery("CondicionanteEspecifica.findByProcesso")
					.setParam("pkProcesso", idProcesso).getResultList(); 
			return ce;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<CondicionanteEspecifica> findAllByLicenca(Licenca licenca) {
		try {
			List<CondicionanteEspecifica> ce = dao.<CondicionanteEspecifica> runNamedQuery("CondicionanteEspecifica.findByLicenca")
					.setParam("licenca", licenca).getResultList(); 
			return ce;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

}