package br.gov.ms.imasul.siriema.bo;

import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import br.gov.ms.imasul.siriema.domain.EstadoSaudeAnimal;
import br.gov.ms.imasul.siriema.entity.AdmissaoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.PropriedadesAnimal;
import br.gov.ms.imasul.siriema.model.AnimalDataModel;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 *
 */
@Local(IAdmissaoAnimalBO.class)
@Stateless(name = "AdmissaoAnimalBO")
public class AdmissaoAnimalBO extends BaseBO<AdmissaoAnimal> implements IAdmissaoAnimalBO {
	
	@EJB ISequenciaBO sequenciaBO;
	
	/**
	 * 
	 */
	@Override
	public List<Animal> getAnimais(AdmissaoAnimal model) throws SGIException {
		try {
			return dao.<Animal> runNamedQuery("Animal.findAllByAdmissaoAnimal")
						.setParam("admissaoAnimal", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteAnimais(AdmissaoAnimal model) throws SGIException {
		try {
			List<PropriedadesAnimal> propriedades = dao.getEntityManager()
					.createQuery("Select a.propriedadesAnimal from Animal a Where a.admissaoAnimal = :admissaoAnimal", PropriedadesAnimal.class)
							.setParameter("admissaoAnimal", model)
								.getResultList();
			
			dao.deleteCollection(model, Animal.class);
			dao.deleteFromList(propriedades);
		} catch (Exception e) {
			throw new SGIException("Este registro não pode ser excluído, pois pode estar associado a outro cadastro.", SGIException.Level.ERROR);
		} 
		model.getAnimais().clear();
	}

	/**
	 * 
	 */
	private void insertAnimais(AdmissaoAnimal model, List<AnimalDataModel> list) throws SGIException {
		for (AnimalDataModel item : list) {
			
			if(item.getId() != null){
				
				for (int qtde = 0; qtde < item.getQuantidade(); qtde++) {
					Animal animal = dao.<Animal> runNamedQuery("Animal.findById")
							.setParam("id", item.getId()).getSingleResult();
					animal.setAdmissaoAnimal(model);
					animal.setRecintoAdmissao(item.getRecintoAdmissao());
					PropriedadesAnimal propriedadesAnimal = new PropriedadesAnimal();
					propriedadesAnimal.setPresenteCRAS(true);
					propriedadesAnimal.setRecintoAtual(item.getRecintoAdmissao());
					if (item.getEstadoSaudeAdmissao().equals(EstadoSaudeAnimal.EM_ÓBITO)) {
						propriedadesAnimal.setObito(true);
					} else {
						propriedadesAnimal.setObito(false);
					}
					animal.setPropriedadesAnimal(propriedadesAnimal);
					
					model.getAnimais().add(animal);			
				}
				
			}else{
				for (int qtde = 0; qtde < item.getQuantidade(); qtde++) {
					Animal animal = new Animal();
					animal.setAdmissaoAnimal(model);
					animal.setEspecieAnimal(item.getEspecieAnimal());
					animal.setEstadoSaudeAdmissao(item.getEstadoSaudeAdmissao());
					animal.setIdadeAdmissao(item.getIdadeAdmissao());
					animal.setRecintoAdmissao(item.getRecintoAdmissao());
					animal.setSexo(item.getSexo());
					
					PropriedadesAnimal propriedadesAnimal = new PropriedadesAnimal();
					propriedadesAnimal.setPresenteCRAS(true);
					propriedadesAnimal.setRecintoAtual(item.getRecintoAdmissao());
					if (item.getEstadoSaudeAdmissao().equals(EstadoSaudeAnimal.EM_ÓBITO)) {
						propriedadesAnimal.setObito(true);
					} else {
						propriedadesAnimal.setObito(false);
					}
					animal.setPropriedadesAnimal(propriedadesAnimal);
					
					model.getAnimais().add(animal);				
			}
			
			}
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public AdmissaoAnimal save(AdmissaoAnimal model, 
		List<AnimalDataModel> animais) throws SGIException {
		try {
			if (animais.isEmpty() && getAnimais(model).isEmpty()) {
				throw new SGIErrorException("É necessário associar no mínimo um Animal.");
			}
			
			model = super.save(model);
			
			if (getAnimais(model).isEmpty()) {
				insertAnimais(model, animais);
			}
			
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<AdmissaoAnimal> findFiltered(Class<AdmissaoAnimal> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
		String sql = "SELECT obj FROM AdmissaoAnimal obj Where 1=1 ";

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

			TypedQuery<AdmissaoAnimal> query = dao.createQuery(sql, AdmissaoAnimal.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filters, query);

			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}

	private void setParameterFiltered(Map<String, Object> filters,
			Query query) {
		/**
		 *  Itera o HashMap para a definição dos parâmetros.
		 */
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("id")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
				} else {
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
				
				if (filter.getKey().toString().equals("especieAnimal")) {
					sql += " AND EXISTS (Select a1.admissaoAnimal From Animal a1 Where obj.id = a1.admissaoAnimal.id AND a1." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "") +")";
				} else if (filter.getKey().toString().equals("estadoSaudeAdmissao")) {
					sql += " AND EXISTS (Select a2.admissaoAnimal From Animal a2 Where obj.id = a2.admissaoAnimal.id AND a2." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "") +")";
				} else if (filter.getKey().toString().equals("dataEntradaInicio")) {
					sql += " AND obj.dataEntrada >= :dataEntradaInicio";
				} else if (filter.getKey().toString().equals("dataEntradaFim")) {
					sql += " AND obj.dataEntrada <= :dataEntradaFim";
				} else if (filter.getKey().toString().equals("estadoApreensao")) {
					sql += " AND obj.municipioApreensao.estado = :estadoApreensao";
				} else {
					sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
				}
			}
		}
		return sql;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<AdmissaoAnimal> clazz) throws ClassNotFoundException {
		try{
			
			String sql = "Select count(obj) from AdmissaoAnimal obj Where 1=1 ";
			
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
	@Audited
	public void delete(AdmissaoAnimal model) throws SGIException {
		deleteAnimais(model);
		super.delete(model);
	}

	/* (non-Javadoc)
	 * @see
	 * 		Método para imprimir o termo de depósito e guarda de animais. 
	 */
	@Override
	public JasperPrint imprimirTermoAdmissao(String caminhoRelatorio, AdmissaoAnimal model, Connection conn) 
			throws SGIException, JRException {
		Map<String,Object> params = new HashMap<String,Object>();
		if (model != null) {
			try {
				params.put("admissao_id", model.getId());
				
				return JasperFillManager.fillReport(caminhoRelatorio + "/" + "termo_admissao_animal.jasper", params, conn);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir o Termo de Depósito e Guarda de Animais.");
			}
		} else {
			throw new SGIException("Favor selecionar um item para esta operação.", Level.ERROR); 
		}
	}
}
			