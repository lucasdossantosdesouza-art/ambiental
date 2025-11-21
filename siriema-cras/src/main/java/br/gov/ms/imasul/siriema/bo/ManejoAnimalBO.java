package br.gov.ms.imasul.siriema.bo;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.apache.commons.beanutils.BeanUtils;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.ManejoAnimal;
import br.gov.ms.imasul.siriema.entity.Obito;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PropriedadesAnimal;
import br.gov.ms.imasul.siriema.entity.RecintoAnimal;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 * @author lcmaia
 *
 */
@Local(IManejoAnimalBO.class)
@Stateless(name = "ManejoAnimalBO")
public class ManejoAnimalBO extends BaseBO<ManejoAnimal> implements IManejoAnimalBO {

	private static final String CENTRO_INFORMACAO_CRAS = "CRAS";
	
	@EJB
	IAnimalBO animalBO;
	
	@EJB ISequenciaBO sequenciaBO;
	
	
	@Override
	public List<ManejoAnimal> findAll() {
		return dao.<ManejoAnimal> runNamedQuery("ManejoAnimal.findAll").getResultList();
	}
	/* 
	 * Método para salvar Manejo de Animal com um único animal
	 * @see br.gov.ms.sgi.crud.bo.BaseBO#save(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Audited
	@Override
	public ManejoAnimal save(ManejoAnimal manejo) {
		validateSave(manejo);
		adicionarRecinto(manejo);				
		manejo = super.save(manejo);		
		return manejo;		
	}

	
	/** 
	 * Método de validação para os manejos que aceitam um único animal
	 * @param manejo
	 */
	private void validateSave(ManejoAnimal manejo) {
		if (manejo.getAnimal() == null) {
			throw new SGIErrorException("É necessário um Animal associado.");
		}
		if(manejo instanceof Obito){
			manejo.setTipoManejo(TipoManejoAnimal.OBITO);
			manejo.getAnimal().getPropriedadesAnimal().setObito(true);
			dao.update(manejo.getAnimal().getPropriedadesAnimal());
		}
	}

	/* 
	 * Método para salvar Manejo de Animal com uma lista de animais
	 * @see br.gov.ms.imasul.siriema.bo.IManejoAnimalBO#save(br.gov.ms.imasul.siriema.entity.ManejoAnimal, java.util.List)
	 */
	@Audited
	@Override
	public ManejoAnimal save(ManejoAnimal manejo, List<Animal> animais) throws IllegalAccessException, InstantiationException, InvocationTargetException, NoSuchMethodException {
		
		if (manejo.getId() != null) {
			return save(manejo);
		}
		
		
		validateSave(manejo, animais);		
						
		// pra cada animal, gerar um manejo		
		for (Animal a : animais) {
			ManejoAnimal m = new ManejoAnimal();
			m = (ManejoAnimal) BeanUtils.cloneBean(manejo);
			if(manejo.getTipoManejo().equals(TipoManejoAnimal.OBITO)){
				a.getPropriedadesAnimal().setObito(true);
				dao.update(a.getPropriedadesAnimal());
			}

			m.setAnimal(a);		
			m = adicionarRecinto(m);
			super.save(m);
		}				
		return manejo;		
	}

	
	/**
	 * Método de validação para os manejos que aceitam uma Lista de animais
	 * @param manejo
	 * @param animais
	 */
	private void validateSave(ManejoAnimal manejo, List<Animal> animais) {
		if(animais == null || animais.size() < 1){
			throw new SGIErrorException("É necessário no mínimo um Animal associado.");
		}
		
	}

	/**
	 * Método que associa o recinto atual do animal ao manejo de um único animal
	 * @param manejo
	 */
	private ManejoAnimal adicionarRecinto(ManejoAnimal manejo) {
		if (manejo.getId() == null) {			
			// adicionar recinto atual			
			PropriedadesAnimal propriedade = manejo.getAnimal().getPropriedadesAnimal();
			if (propriedade != null) {
				RecintoAnimal recintoOrigem = propriedade.getRecintoAtual();
				manejo.setRecintoOrigem(recintoOrigem);
			}
		}	
		return manejo;
	}	
	
	
	@Override
	public List<ManejoAnimal> findFiltered(Class<ManejoAnimal> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {

		String sql = "Select obj from ManejoAnimal obj Where 1=1 ";
		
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
		
		TypedQuery<ManejoAnimal> query = dao.createQuery(sql, ManejoAnimal.class, new DefaultPaging(startingAt, maxPerPage));

		setParameterFiltered(filters, query);
		
		return query.getResultList();
	}
	private void setParameterFiltered(Map<String, Object> filters,
			Query query) {
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("animal.id")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
				} else if (filter.getKey().toString().equals("numeroMarcacao")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
				}
				else {
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
	}
	private String getSqlFiltered(Map<String, Object> filters) {
		String sql = "";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			
			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("numeroMarcacao")) {
					sql += " AND EXISTS (SELECT m.id FROM MarcacaoAnimal m WHERE m.id = obj.id AND m.numeroMarcacao LIKE :numeroMarcacao)";
				} else if (filter.getKey().toString().equals("tipoMarcacao")) {
					sql += " AND EXISTS (SELECT ma.id FROM MarcacaoAnimal ma WHERE ma.id = obj.id AND ma.tipoMarcacao = :tipoMarcacao)";
				} else if (filter.getKey().toString().equals("dataInicio")) {
					sql += " AND obj.dataManejo >= :dataInicio";
				} else if (filter.getKey().toString().equals("dataFim")) {
					sql += " AND obj.dataManejo <= :dataFim";
				} 
				else {
					sql += " AND obj."+filter.getKey().toString()+" = :"+filter.getKey().toString().replace(".", "");
				}
			}
		}
		return sql;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<ManejoAnimal> clazz) throws ClassNotFoundException {
		
		try {
			String sql = "Select count(obj) from ManejoAnimal obj Where 1=1 ";
			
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
	public List<PessoaFisica> autoCompleteByNomeAndCentroInformacaoIsCRAS(String nome) throws SGIException, Exception {
		if (nome != null && nome.length() > 0 && !nome.equals("")) {
			return this.dao.<PessoaFisica>runNamedQuery("PessoaFisica.findAllTecnicosByNomeAndCentroInformacao")
					.setParam("nome", "%" + nome + "%")
					.setParam("sigla", CENTRO_INFORMACAO_CRAS).getResultList();
		} else {
			throw new SGIException("Técnico não encontrado!", Level.WARNING);
		}
	}
	
}
			