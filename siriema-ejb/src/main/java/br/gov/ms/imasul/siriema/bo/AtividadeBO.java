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

import br.gov.ms.imasul.siriema.entity.Atividade;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;


/**
 * @author fcorrea
 *
 */
@Default
@Local(IAtividadeBO.class)
@Stateless(name="AtividadeBO")
public class AtividadeBO extends BaseBO<Atividade> implements IAtividadeBO {
	
	@Override 
	public List<Atividade> getRootNodes() throws SGIException {
		return dao.<Atividade>runNamedQuery("Atividade.findRootNodes").getResultList();
	}

	@Override
	public List<Atividade> getNodes(Integer id) throws SGIException {
    	return dao.<Atividade>runNamedQuery("Atividade.findAllByAtividadeId").setParam("id", id).getResultList(); 
	}
	
	@Override
	public Integer getNodesCount(Integer id) throws SGIException {
		Query query= dao.createQuery("SELECT COUNT(a) from Atividade a Where a.atividade.id = :id And a.id != a.atividade.id");
		query.setParameter("id", id);
		Integer count = ((Number) query.getSingleResult()).intValue();
		System.out.println("count#: " +  count);
		return count;
	}

	@Override
	public List<Atividade> getChildren(Atividade atividade){
		return dao.<Atividade>runNamedQuery("Atividade.getChildren")
				.setParam("atividade", atividade)
				.getResultList();
	}
	
	@Override
	public Set<Atividade> getAtividadesPais(Set<Atividade> pais, Atividade atividade){
		if(atividade.getAtividade() != null && !pais.contains(atividade.getAtividade())){
			pais.add(atividade);
			getAtividadesPais(pais, atividade.getAtividade());
		}
		return pais;
	}
}