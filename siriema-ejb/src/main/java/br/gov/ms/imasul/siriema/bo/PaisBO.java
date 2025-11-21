package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Pais;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

public class PaisBO extends BaseNonEjbBO<Pais> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	public PaisBO() {

	}

	/**
	 * 
	 */
	public Pais findByNome(String nome) throws SGIException {
		return dao.<Pais> runNamedQuery("Pais.findByNome")
							.setParam("nome", nome)
								.getSingleResult();
	}

}
