
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.Produto;
import br.gov.ms.imasul.siriema.entity.Produto.Status;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */

public class ProdutoBO extends BaseNonEjbBO<Produto>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ProdutoBO() {
	}
	
	/*
	 * 
	 */
	public List<Produto> findAllHabilitados() throws SGIException {
		return dao.<Produto>runNamedQuery("Produto.findAllByStatus").setParam("status", Status.Habilitado).getResultList();
	}

}
	