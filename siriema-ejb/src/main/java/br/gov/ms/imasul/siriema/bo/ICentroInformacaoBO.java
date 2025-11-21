package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Set;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.CentroInformacaoVisibilidade;
import br.gov.ms.imasul.siriema.entity.Grupo;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface ICentroInformacaoBO extends IBaseBO<CentroInformacao> {

	public List<CentroInformacao> getRootNodes() throws SGIException;
	public List<CentroInformacao> getNodes(Integer id) throws SGIException;
	public Integer getNodesCount(Integer id) throws SGIException;
	public CentroInformacao findBySigla(String sigla);
	public CentroInformacao getUcca();
	public List<CentroInformacao> getChildren(CentroInformacao centroInformacao);
	public List<PessoaFisica> getTecnicosByCentroInformacao(CentroInformacao model);
	
	public Set<CentroInformacao> getCIsPais(Set<CentroInformacao> pais,
			CentroInformacao centroInformacao);
	public List<Grupo> getGrupos(CentroInformacao model) throws SGIException;
	public List<CentroInformacaoVisibilidade> getCentroInformacaoVisibilidades(
			CentroInformacao model) throws SGIException;
	public CentroInformacao save(CentroInformacao model,
			List<CentroInformacaoVisibilidade> centroInformacaoVisibilidades)
			throws SGIException;
	public List<CentroInformacao> getCentrosInformacaoFromCentroVisibilidadeByGrupo(Grupo grupo)
			throws SGIException;
	public List<CentroInformacao> getCentrosInformacaoByGruposDoTecnico(Pessoa tecnico)
			throws SGIException;
}