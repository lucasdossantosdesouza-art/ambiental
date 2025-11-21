/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.entity.RamoAtividade;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;


/**
 * @author lcmaia
 *
 */
@Local(IRamoAtividadeBO.class)
@Stateless(name="RamoAtividadeBO")
public class RamoAtividadeBO extends BaseBO<RamoAtividade> implements IRamoAtividadeBO {

	@Override
	public List<RamoAtividade> getRootNodes() throws SGIException {
		return dao.<RamoAtividade>runNamedQuery("RamoAtividade.findRootNodes").getResultList();
	}

	@Override
	public List<RamoAtividade> getNodes(Integer id) throws SGIException {
    	return dao.<RamoAtividade>runNamedQuery("RamoAtividade.findAllByRamoAtividadeId").setParam("id", id).getResultList(); 
	}
	
	@Override
	public List<RamoAtividade> getAllLeaves() throws SGIException {
    	return dao.<RamoAtividade>runNamedQuery("RamoAtividade.findAllLeaves").getResultList(); 
	}
	
	@Override
	public Integer getNodesCount(Integer id) throws SGIException {
		Query query = dao.createQuery("SELECT COUNT(a) from RamoAtividade a Where a.ramoAtividade.id = :id And a.id != a.ramoAtividade.id");
		query.setParameter("id", id);
		Integer count = ((Number) query.getSingleResult()).intValue();
		return count;
	}
		
}
