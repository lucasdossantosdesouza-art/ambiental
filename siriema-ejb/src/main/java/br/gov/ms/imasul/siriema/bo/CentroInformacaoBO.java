/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.enterprise.inject.Produces;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.CentroInformacaoVisibilidade;
import br.gov.ms.imasul.siriema.entity.Grupo;
import br.gov.ms.imasul.siriema.entity.GrupoAlternativo;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.annotation.Ucca;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;


/**
 * @author lcmaia
 *
 */
@Default
@Local(ICentroInformacaoBO.class)
@Stateless(name="CentroInformacaoBO")
public class CentroInformacaoBO  extends BaseBO<CentroInformacao> implements ICentroInformacaoBO {
	
	private static final String UNIDADE_COLETORA_LABORATORIO = "UNILAB";

	@Override 
	public List<CentroInformacao> getRootNodes() throws SGIException {
		return dao.<CentroInformacao>runNamedQuery("CentroInformacao.findRootNodes").getResultList();
	}

	@Override
	public List<CentroInformacao> getNodes(Integer id) throws SGIException {
    	return dao.<CentroInformacao>runNamedQuery("CentroInformacao.findAllByCentroInformacaoId").setParam("id", id).getResultList(); 
	}
	
	@Override
	public Integer getNodesCount(Integer id) throws SGIException {
		Query query= dao.createQuery("SELECT COUNT(a) from CentroInformacao a Where a.centroInformacao.id = :id And a.id != a.centroInformacao.id");
		query.setParameter("id", id);
		Integer count = ((Number) query.getSingleResult()).intValue();
		return count;
	}
	
	@Override
	public CentroInformacao findBySigla(String sigla){
		return dao.<CentroInformacao>runNamedQuery("CentroInformacao.findBySigla")
				.setParam("sigla", sigla)
				.getSingleResult();
	}
	
	@Produces @Ucca
	public CentroInformacao getUcca(){
		return this.findBySigla(UNIDADE_COLETORA_LABORATORIO);
	}
	
	@Override
	public List<CentroInformacao> getChildren(CentroInformacao centroInformacao){
		return dao.<CentroInformacao>runNamedQuery("CentroInformacao.getChildren")
				.setParam("centroInformacao", centroInformacao)
				.getResultList();
	}
	
	@Override
	public List<PessoaFisica> getTecnicosByCentroInformacao(CentroInformacao model){
		List<PessoaFisica> list = dao.<PessoaFisica> runNamedQuery("PessoaFisica.findAllTecnicosByCentroInformacao")
				.setParam("centroInformacao", model)
				.getResultList();
		return list;
	}
	
	@Override
	public Set<CentroInformacao> getCIsPais(Set<CentroInformacao> pais, CentroInformacao centroInformacao){
		if(centroInformacao.getCentroInformacao() != null && !pais.contains(centroInformacao.getCentroInformacao())){
			pais.add(centroInformacao);
			getCIsPais(pais, centroInformacao.getCentroInformacao());
		}
		return pais;
	}
	
	/**
	 * 
	 */
	@Override
	public List<CentroInformacaoVisibilidade> getCentroInformacaoVisibilidades(CentroInformacao model) throws SGIException {
		try {
			return dao.<CentroInformacaoVisibilidade> runNamedQuery("CentroInformacaoVisibilidade.findAllByCentroInformacao")
						.setParam("centroInformacao", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<CentroInformacao> getCentrosInformacaoFromCentroVisibilidadeByGrupo(Grupo grupo) throws SGIException {
		try {
			return dao.<CentroInformacao> runNamedQuery("CentroInformacaoVisibilidade.findAllCentroInformacaoByGrupo")
						.setParam("grupo", grupo).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<CentroInformacao> getCentrosInformacaoByGruposDoTecnico(Pessoa tecnico) throws SGIException {
		try {
			
			List<Grupo> grupos = new ArrayList<Grupo>();
			
			grupos.add(tecnico.getUser().getGroup());
			
			for(GrupoAlternativo ga: tecnico.getUser().getGrupoAlternativos()){
				if(!grupos.contains(ga.getGrupo())){
					grupos.add(ga.getGrupo());
				}
			}
			
			List<CentroInformacao> listCentroInformacaos = new ArrayList<CentroInformacao>();

			for(Grupo grupo: grupos){
				listCentroInformacaos.removeAll(getCentrosInformacaoFromCentroVisibilidadeByGrupo(grupo));
				listCentroInformacaos.addAll(getCentrosInformacaoFromCentroVisibilidadeByGrupo(grupo));
			}
			
			return listCentroInformacaos;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Grupo> getGrupos(CentroInformacao model) throws SGIException {
		try {
			List<Grupo> pairs = new ArrayList<Grupo>();
			for (CentroInformacaoVisibilidade item : getCentroInformacaoVisibilidades(model)) {
				pairs.add(item.getGrupo());
			}
			return pairs;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public CentroInformacao save(CentroInformacao model, 
		List<CentroInformacaoVisibilidade> centroInformacaoVisibilidades) throws SGIException {
		try {
			model = super.save(model);
			
			insertCentroInformacaoVisibilidades(model, centroInformacaoVisibilidades);
    	
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	private void insertCentroInformacaoVisibilidades(CentroInformacao model, List<CentroInformacaoVisibilidade> list) throws SGIException {
		deleteCentroInformacaoVisibilidades(model);

		for (CentroInformacaoVisibilidade item : list) {
			item.setCentroInformacao(model);
	        if (!model.getCentroInformacaoVisibilidades().contains(item)) {
	        	model.getCentroInformacaoVisibilidades().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	private void deleteCentroInformacaoVisibilidades(CentroInformacao model) throws SGIException {
		try {
			dao.deleteCollection(model, CentroInformacaoVisibilidade.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
		model.getCentroInformacaoVisibilidades().clear();
	}
}