package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.RamoAtividade;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface IRamoAtividadeBO extends IBaseBO<RamoAtividade>{

	public List<RamoAtividade> getRootNodes() throws SGIException;
	public List<RamoAtividade> getNodes(Integer id) throws SGIException;
	public List<RamoAtividade> getAllLeaves() throws SGIException;
	Integer getNodesCount(Integer id) throws SGIException;
	
}
