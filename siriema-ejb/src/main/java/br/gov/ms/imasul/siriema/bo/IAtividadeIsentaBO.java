package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.AtividadeIsentas;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface IAtividadeIsentaBO extends IBaseBO<AtividadeIsentas>{
	
	public List<AtividadeIsentas> getNodes(Integer id, Boolean tipoFilho) throws SGIException;
	public Integer getNodesCount(Integer id) throws SGIException;
	public List<AtividadeIsentas> getRootNodes() throws SGIException;
	public void toggle(AtividadeIsentas model);

}
