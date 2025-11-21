package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import br.gov.ms.imasul.siriema.domain.EstadoSaudeAnimal;
import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.ManejoAnimal;
import br.gov.ms.imasul.siriema.entity.PropriedadesAnimal;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IAnimalBO.class)
@Stateless(name = "AnimalBO")
public class AnimalBO extends BaseBO<Animal> implements IAnimalBO {
	
	/**
	 * 
	 */
	@Override
	public List<ManejoAnimal> getManejoAnimais(Animal model) throws SGIException {
		try {
			return dao.<ManejoAnimal> runNamedQuery("ManejoAnimal.findAllByAnimal")
						.setParam("animal", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteManejoAnimais(Animal model) throws SGIException {
		try {
			dao.deleteCollection(model, ManejoAnimal.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getManejoAnimais().clear();
	}

	/**
	 * 
	 */
	private void insertManejoAnimais(Animal model, List<ManejoAnimal> list) throws SGIException {
		deleteManejoAnimais(model);

		for (ManejoAnimal item : list) {
			item.setAnimal(model);
	        if (!model.getManejoAnimais().contains(item)) {
	        	model.getManejoAnimais().add(item);
	        }
		}
		if (model.getManejoAnimais().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	
	/**
	 * 
	 */
	@Audited
	@Override
	public Animal save(Animal model) throws SGIException {
		try {
			if (model.getEstadoSaudeAdmissao().equals(EstadoSaudeAnimal.EM_ÓBITO)) {
				model.getPropriedadesAnimal().setObito(true);
			} else {
				model.getPropriedadesAnimal().setObito(false);
			}
			dao.update(model.getPropriedadesAnimal());
			
			model = super.save(model);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	

	/**
	 * 
	 */
	@Audited
	@Override
	public Animal save(Animal model, 
		List<ManejoAnimal> manejoAnimais,
		List<PropriedadesAnimal> propriedadesAnimais) throws SGIException {
		try {
			
			model = super.save(model);
			
			insertManejoAnimais(model, manejoAnimais);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Animal> findFiltered(Class<Animal> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
		String sql = "SELECT obj FROM Animal obj Where 1=1 ";

		try {

			sql += getSqlFiltered(filters);
			
			if (orderBy.length > 0) {
				sql += " Order By";

				for (int i = 0; i < orderBy.length; i++) {
					sql += " obj." + orderBy[i] + " " + order;
					if (i < orderBy.length-1) {
						sql += ",";
					}
				}
			}

			TypedQuery<Animal> query = dao.createQuery(sql, Animal.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filters, query);
			
			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}

	private void setParameterFiltered(Map<String, Object> filters, Query query) {
		/**
		 *  Itera o HashMap para a definição dos parâmetros.
		 */
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("id")  || filter.getKey().toString().equals("admissaoAnimal.id")) {
					logger.debug("===> "+filter.getValue());
					query.setParameter(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
				} else if (filter.getKey().toString().equals("propriedadesAnimal.presenteCRAS")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), Boolean.parseBoolean((String)filter.getValue()));
				}else if(filter.getKey().toString().equals("propriedadesAnimal.obito")){
					query.setParameter(filter.getKey().toString().replace(".", ""), Boolean.parseBoolean((String)filter.getValue()));				
				}else if (filter.getKey().toString().equals("propriedadesAnimal.numeroMarcacao")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
				} else if (filter.getKey().toString().equals("tipoDestinacao")) {
					query.setParameter("tipoManejo", TipoManejoAnimal.DESTINACAO).setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}else if(filter.getKey().toString().equals("dataSolturaInicio")){
					query.setParameter("dataManejo", filter.getValue());
				}else if(filter.getKey().toString().equals("dataSolturaFim")){
					query.setParameter("dataManejo", filter.getValue());
				}
				else {
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
	}

	private String getSqlFiltered(Map<String, Object> filters) {
		/**
		 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
		 */
		String sql = "";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				
				if (filter.getKey().toString().equals("propriedadesAnimal.numeroMarcacao")) {
					sql += " AND obj." + filter.getKey().toString() + " like :" + filter.getKey().toString().replace(".", "");
				} else if (filter.getKey().toString().equals("dataEntradaInicio")) {
					sql += " AND obj.admissaoAnimal.dataEntrada >= :dataEntradaInicio";
				} else if (filter.getKey().toString().equals("dataEntradaFim")) {
					sql += " AND obj.admissaoAnimal.dataEntrada <= :dataEntradaFim";
				}else if(filter.getKey().toString().equals("dataSolturaInicio")){
					sql += " AND EXISTS (SELECT d.animal FROM DestinacaoAnimal d "
							+ "WHERE obj = d.animal "
							+ " 	AND d.tipoDestinacao = br.gov.ms.imasul.siriema.domain.TipoDestinacaoAnimal.SOLTURA "
							+ "		AND d.dataManejo >= :dataManejo)";
				}else if(filter.getKey().toString().equals("dataSolturaFim")){
					sql += " AND EXISTS (SELECT d.animal FROM DestinacaoAnimal d "
							+ "WHERE obj = d.animal "
							+ "		AND d.tipoDestinacao = br.gov.ms.imasul.siriema.domain.TipoDestinacaoAnimal.SOLTURA"
							+ "		AND d.dataManejo <= :dataManejo)";
				} else if (filter.getKey().toString().equals("tipoDestinacao")) {
					sql += " AND EXISTS (Select a1.animal From ManejoAnimal a1, DestinacaoAnimal a2 Where obj.id = a1.animal.id AND a1.tipoManejo = :tipoManejo AND a1.id = a2.id AND a2." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "") +")";
				} else {
					sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
				}
			}
		}
		return sql;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<Animal> clazz) throws ClassNotFoundException {
		try {
			String sql = "Select count(obj) from Animal obj Where 1=1 ";
			
			sql += getSqlFiltered(filters);
			
			Query query = dao.createQuery(sql);
			
			setParameterFiltered(filters, query);
			
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}
	
	@Override
	public List<Animal> findFilteredManejo(Map<String, Object> filters) {

		String sql = "Select obj from Animal obj Where 1=1";
		
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				sql += " AND obj."+filter.getKey().toString()+" = :"+filter.getKey().toString().replace(".", "");
			}
		}
		
		BaseQuery<Animal> query = dao.<Animal> runQuery(sql);

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("numeroRegistro") || filter.getKey().toString().equals("id")) {
					query.setParam(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
				} else {
					query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
		
		return query.getResultList();
	}
	
	@Override
	public List<Animal> findFilteredAnimalSemAdmissao(Map<String, Object> filters) {

		String sql = "Select obj from Animal obj Where 1=1";
		
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				sql += " AND obj."+filter.getKey().toString()+" = :"+filter.getKey().toString().replace(".", "");
			}
		}
		
		sql += " AND obj.admissaoAnimal IS NULL ";
		
		BaseQuery<Animal> query = dao.<Animal> runQuery(sql);

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("numeroRegistro") || filter.getKey().toString().equals("id")) {
					query.setParam(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
				} else {
					query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
		
		return query.getResultList();
	}
	
}
			