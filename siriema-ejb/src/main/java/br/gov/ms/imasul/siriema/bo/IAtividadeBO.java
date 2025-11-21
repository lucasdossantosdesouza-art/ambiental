package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Set;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Atividade;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface IAtividadeBO extends IBaseBO<Atividade> {

	public List<Atividade> getRootNodes() throws SGIException;
	public List<Atividade> getNodes(Integer id) throws SGIException;
	public Integer getNodesCount(Integer id) throws SGIException;
	public List<Atividade> getChildren(Atividade atividade);
	
	public Set<Atividade> getAtividadesPais(Set<Atividade> atividadesPais,
			Atividade atividade);
}