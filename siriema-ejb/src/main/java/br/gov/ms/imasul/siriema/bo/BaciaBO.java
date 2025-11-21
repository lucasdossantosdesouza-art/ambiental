/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Set;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.entity.Bacia;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;


/**
 * @author fcorrea
 *
 */
@Default
@Local(IBaciaBO.class)
@Stateless(name="BaciaBO")
public class BaciaBO extends BaseBO<Bacia> implements IBaciaBO {
	
	@Override 
	public List<Bacia> getRootNodes() throws SGIException {
		return dao.<Bacia>runNamedQuery("Bacia.findRootNodes").getResultList();
	}

	@Override
	public List<Bacia> getNodes(Integer id) throws SGIException {
    	return dao.<Bacia>runNamedQuery("Bacia.findAllByBaciaId").setParam("id", id).getResultList(); 
	}
	
	@Override
	public Integer getNodesCount(Integer id) throws SGIException {
		Query query= dao.createQuery("SELECT COUNT(a) from Bacia a Where a.bacia.id = :id And a.id != a.bacia.id");
		query.setParameter("id", id);
		Integer count = ((Number) query.getSingleResult()).intValue();
		return count;
	}

	@Override
	public List<Bacia> getChildren(Bacia bacia){
		return dao.<Bacia>runNamedQuery("Bacia.getChildren")
				.setParam("bacia", bacia)
				.getResultList();
	}
	
	@Override
	public List<PessoaFisica> getTecnicosByBacia(Bacia model){
		List<PessoaFisica> list = dao.<PessoaFisica> runNamedQuery("PessoaFisica.findAllTecnicosByBacia")
				.setParam("bacia", model)
				.getResultList();
		return list;
	}
	
	@Override
	public Set<Bacia> getBaciasPais(Set<Bacia> pais, Bacia bacia){
		if(bacia.getBacia() != null && !pais.contains(bacia.getBacia())){
			pais.add(bacia);
			getBaciasPais(pais, bacia.getBacia());
		}
		return pais;
	}
}