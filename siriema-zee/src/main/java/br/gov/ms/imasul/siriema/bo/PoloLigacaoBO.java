
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PoloLigacao;
import br.gov.ms.imasul.siriema.entity.PoloMunicipioInfluencia;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IPoloLigacaoBO.class)
@Stateless(name = "PoloLigacaoBO")
public class PoloLigacaoBO extends BaseBO<PoloLigacao> implements IPoloLigacaoBO {
	
	/**
	 * @return
	 */
	@Override
	public List<PoloLigacao> findAll() {
		return dao.<PoloLigacao> runNamedQuery("PoloLigacao.findAll").getResultList();
	}
	
	@Override
	public List<PoloLigacao> findAllByNomeAndAproximacao(String nome, Aproximacao aproximacao) throws SGIException {
		try {
			return dao.<PoloLigacao> runNamedQuery("PoloLigacao.findAllByNomeAndAproximacao")
						.setParam("nome", nome)
						.setParam("aproximacao", aproximacao)
						.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<PoloMunicipioInfluencia> getPoloMunicipioInfluencias(PoloLigacao model) throws SGIException {
		try {
			return dao.<PoloMunicipioInfluencia> runNamedQuery("PoloMunicipioInfluencia.findAllByPoloLigacao")
						.setParam("poloLigacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deletePoloMunicipioInfluencias(PoloLigacao model) throws SGIException {
		try {
			dao.deleteCollection(model, PoloMunicipioInfluencia.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPoloMunicipioInfluencias().clear();
	}

	/**
	 * 
	 */
	private void insertPoloMunicipioInfluencias(PoloLigacao model, List<PoloMunicipioInfluencia> list) throws SGIException {
		deletePoloMunicipioInfluencias(model);

		for (PoloMunicipioInfluencia item : list) {
			item.setPoloLigacao(model);
	        if (!model.getPoloMunicipioInfluencias().contains(item)) {
	        	model.getPoloMunicipioInfluencias().add(item);
	        }
		}
		if (model.getPoloMunicipioInfluencias().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public PoloLigacao save(PoloLigacao model, 
		List<PoloMunicipioInfluencia> poloMunicipioInfluencias) throws SGIException {
		try {
			model = super.save(model);
			
			insertPoloMunicipioInfluencias(model, poloMunicipioInfluencias);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Municipio> getMunicipios(PoloLigacao model) {
		List<PoloMunicipioInfluencia> poloMunicipios = getPoloMunicipioInfluencias(model);
		List<Municipio> municipios = new ArrayList<Municipio>();
		for(PoloMunicipioInfluencia pmi : poloMunicipios) {
			municipios.add(pmi.getMunicipio());
		}
		return municipios;		
	}

	@Override
	public PoloLigacao saveAll(PoloLigacao model,			
			List<Municipio> municipios) throws SGIException {		
	
		List<PoloMunicipioInfluencia> poloMunicipios = new ArrayList<PoloMunicipioInfluencia>();
		for(Municipio m : municipios) {
			PoloMunicipioInfluencia pmi = new PoloMunicipioInfluencia();
			pmi.setMunicipio(m);
			poloMunicipios.add(pmi);
		}
		
		validateSave(model, municipios);
		
		return save(model, poloMunicipios);
	}
	
	/**
	 * Validando método save, assegurando que os valores preenchidos sigam as regras de negócio
	 *
	 * @param model
	 * @param municipios 
	 * @param zonaEcologicas 
	 * @throws SGIException
	 */
	private void validateSave(PoloLigacao model, List<Municipio> municipios) throws SGIException{
		
		if(municipios == null || municipios.size() < 1){
			throw new SGIErrorException("É necessário no mínimo um Município de Influência associado.");
		}
		
		List<PoloLigacao> polosComMesmoNomeEAproximacao = findAllByNomeAndAproximacao(model.getNome(), model.getAproximacao());
		polosComMesmoNomeEAproximacao.remove(model);
		if(polosComMesmoNomeEAproximacao != null && polosComMesmoNomeEAproximacao.size() > 0){
			throw new SGIErrorException("Já existe um Pólo de Ligação com o mesmo nome e mesma Aproximação.");
		}
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<PoloLigacao> findFiltered(PoloLigacao model, Map<String, Object> filters) {

		String sql = "Select obj from PoloLigacao obj Where 1=1";
		
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("nome")) {
					sql += " AND obj.nome like :nome";
				}else if (filter.getKey().toString().equals("aproximacao")){
					sql += " AND obj.aproximacao = :aproximacao";
				} else if (filter.getKey().toString().equals("municipio")){
					sql += " AND obj.municipio = :municipio";
				} else if (filter.getKey().toString().equals("municipios")) { 
					List<Municipio> municipios = (List<Municipio>) filter.getValue();
					for(int i = 0; i < municipios.size(); i++){
						sql += " AND EXISTS (SELECT pmi" + i + ".municipio.id FROM PoloMunicipioInfluencia pmi" + i + " WHERE pmi" + i + ".poloLigacao.id = obj.id AND pmi" + i + ".municipio = :municipio" + i + ")";
					}
				} 
			}
		}
		
		sql += " ORDER BY obj.aproximacao.numero ASC, obj.nome ASC";
		
		BaseQuery<PoloLigacao> query = dao.<PoloLigacao> runQuery(sql);

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("nome")) {
					query.setParam("nome", "%"+filter.getValue()+"%");
				}else if(filter.getKey().toString().equals("municipios")){
					List<Municipio> municipios = (List<Municipio>) filter.getValue();
					for(int i = 0; i < municipios.size(); i++){
						query.setParam("municipio" + i, municipios.get(i));
					}
				}else {
					query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
		
		return query.getResultList();
	}
	
}
			