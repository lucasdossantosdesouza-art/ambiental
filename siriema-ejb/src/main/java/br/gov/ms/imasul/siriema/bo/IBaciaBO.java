package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Set;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Bacia;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface IBaciaBO extends IBaseBO<Bacia> {

	public List<Bacia> getRootNodes() throws SGIException;
	public List<Bacia> getNodes(Integer id) throws SGIException;
	public Integer getNodesCount(Integer id) throws SGIException;
	public List<Bacia> getChildren(Bacia bacia);
	public List<PessoaFisica> getTecnicosByBacia(Bacia model);
	
	public Set<Bacia> getBaciasPais(Set<Bacia> pais,
			Bacia bacia);
}