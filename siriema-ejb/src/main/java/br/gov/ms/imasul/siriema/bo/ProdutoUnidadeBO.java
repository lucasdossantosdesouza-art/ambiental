/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.ProdutoUnidade;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author lcmaia
 *
 */
public class ProdutoUnidadeBO  extends BaseNonEjbBO<ProdutoUnidade>{

	public ProdutoUnidadeBO() {
	}
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public List<ProdutoUnidade> findAllByProdutoId(Integer id) throws SGIException {
		return dao.<ProdutoUnidade>runNamedQuery("ProdutoUnidade.findAllByProdutoId").setParam("id", id).getResultList();
	}

}
