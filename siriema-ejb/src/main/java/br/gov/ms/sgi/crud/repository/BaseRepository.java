package br.gov.ms.sgi.crud.repository;

import br.gov.ms.imasul.siriema.util.cdi.CDIServiceObjectLookup;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.dao.query.*;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.log4j.Logger;

import javax.persistence.*;
import javax.persistence.criteria.*;
import javax.persistence.criteria.CriteriaBuilder.In;
import javax.validation.*;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.*;
import java.util.Map.Entry;

public class BaseRepository implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	protected static final Logger logger = Logger.getRootLogger();

	protected EntityManager em;
	
	public BaseRepository() {
		CDIServiceObjectLookup<IBaseDAO> cdiServiceObjectLookup = new CDIServiceObjectLookup<IBaseDAO>();
		IBaseDAO dao = cdiServiceObjectLookup.getServiceObjectWithJNDI("java:app/siriema-ejb/BaseDAO!br.gov.ms.sgi.crud.dao.IBaseDAO");
		em = dao.getEntityManager();
	}
	
	public BaseRepository(EntityManager em) {
		setEntityManager(em);
	}
	
	@Deprecated
	public <E extends IBaseEntity> E save(EntityManager em, E model) throws SGIException, ConstraintViolationException {
		this.setEntityManager(em);
		return this.save(model);
	}

	public <E extends IBaseEntity> E save(E model) throws SGIException, ConstraintViolationException {
		// Processa a validação de constraints JSR303
		validateConstraints(model);
		
		E newModel = null;
		
		if (model.getId() == null) {
			newModel = this.insert(model);
		} else {
			newModel = this.update(model);
		}
		return newModel;
	}
	
	public <E extends IBaseEntity> E insert(EntityManager em, E model) throws SGIException {
		setEntityManager(em);
		return this.insert(model);
	}
	
	public <E extends IBaseEntity> E insert(E model) throws SGIException {
		try {
			em.persist(model);
			return model;
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na inserção dos dados.");
		}
	}
	
	@Deprecated
	public <E extends IBaseEntity> E update(EntityManager em, E model) throws SGIException {
		setEntityManager(em);
		return this.update(model);
	}
	
	public <E extends IBaseEntity> E update(E model) throws SGIException {
		try {
			return em.merge(model);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}
	
	public <E extends IBaseEntity> List<E> saveAll(List<E> models) throws SGIException {
		for (E e : models) {	
			if (e.isPersistent()) {
				em.merge(e);
			} else {
				em.persist(e);
			}
		}
		return models;
	}

	public <E extends IBaseEntity> E delete(EntityManager em, E model) throws SGIException {
		remove(model);
		return null;
	}

	public <E extends IBaseEntity> E delete(E model) throws SGIException {
		remove(model);
		return null;
	}

	private <E extends IBaseEntity> E remove(E model) throws SGIErrorException {
		try {
			if (model == null) {
				return null;
			}
			if (!em.contains(model)) {
				model = em.merge(model);
			}
			em.remove(model);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na remoção dos dados.");
		}
		return null;
	}
	
	public <E extends IBaseEntity> List<E> findAll(EntityManager em, Class<E> clazz) throws SGIException {
		try {
			CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
			CriteriaQuery<E> criteria = criteriaBuilder.createQuery(clazz);
			Root<E> root = criteria.from(clazz);
			criteria.select(root).from(clazz);
			criteria.orderBy(criteriaBuilder.asc(root.get("id")));

			TypedQuery<E> query = em.createQuery(criteria);
			return query.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}
	
	public <E extends IBaseEntity, C extends IBaseEntity> void deleteCollection(EntityManager em, E model, Class<C> collectionClass) {
		if (model != null && model.isPersistent()) {
			Class<?> modelClass = model.getClass();
			Field[] fields = collectionClass.getDeclaredFields();
			String mappedBy = null;
			
	        while (true) {
	            if (Object.class.equals(modelClass)) {
	                break;
	            }
	            
	    		for (Field field : fields) {
	    			if (field.getType().equals(modelClass)) {
	    				mappedBy = field.getName();
	    				break;
	    			}
	    		}
	    		
	    		if (mappedBy == null) {
	    			modelClass = modelClass.getSuperclass();
	    		} else {
	    			break;
	    		}
	        }
			
			if (mappedBy == null) {
				throw new IllegalArgumentException("A entidade ["+collectionClass.getSimpleName()+"] não possui um atributo do tipo ["+modelClass.getSimpleName()+"].");
			}
			
			String query = String.format("Delete from %s c Where c.%s = :model", collectionClass.getSimpleName(), mappedBy);
			
			try {
				em.createQuery(query).setParameter("model", model).executeUpdate();			
			} catch (PersistenceException e) {
				logger.error("Erro ao executar a query: " + query, e);
				throw new SGIErrorException("Ocorreu um erro inesperado durante a remoção de dados associados.");
			}			
		}
	}
	
	public <E extends IBaseEntity> E findOneByFilter(EntityManager em, Class<E> clazz, Map<String, Object> filters) throws SGIException {
		this.setEntityManager(em);
		return this.findOneByFilter(clazz, filters);
	}
	
	@SuppressWarnings("rawtypes")
	public <E extends IBaseEntity> E findOneByFilter(Class<E> clazz, Map<String, Object> filters) throws SGIException {
		TypedQuery<E> query = null;
		try {
			CriteriaBuilder builder = em.getCriteriaBuilder();
			CriteriaQuery<E> criteria = builder.createQuery(clazz);
			Root<E> root = criteria.from(clazz);
			criteria.select(root).from(clazz);

			Predicate where = builder.conjunction();
			for (Entry<String, Object> param : filters.entrySet()) {
				if (param.getValue() instanceof Set && !((Set)param.getValue()).isEmpty()) {
					In<Object> in = builder.in(PathUtil.get(root, param.getKey()));
					for (Object element : (Set)param.getValue()) {
						in.value(element);
					}
					where = builder.and(where, in);
				} else if (param.getValue() == null) {
					where = builder.and(where, builder.isNull(PathUtil.get(root, param.getKey())));
				} else {
					where = builder.and(where, builder.equal(PathUtil.get(root, param.getKey()), param.getValue()));					
				}
			}
			criteria.where(where);
			
			query = em.createQuery(criteria);
			return query.getSingleResult();
		} catch (NoResultException e) {
			logger.error(e);
			return null;
		}catch (NonUniqueResultException e) {
			logger.error(e);
			return query.getResultList().get(0);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException(
					"Ocorreu um erro inesperado na inserção de dados.");
		}
	}
	
	@Deprecated
	public <E extends IBaseEntity> List<E> findAllByFilter(EntityManager em, Class<E> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging)
			throws SGIException {
		setEntityManager(em);
		return this.findAllByFilter(clazz, filters, sorting, paging);
	}
	
	@SuppressWarnings("rawtypes")
	public <E extends IBaseEntity> List<E> findAllByFilter(Class<E> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging)
			throws SGIException {
		try {
			CriteriaBuilder builder = em.getCriteriaBuilder();
			CriteriaQuery<E> criteria = builder.createQuery(clazz);
			Root<E> root = criteria.from(clazz);
			criteria.select(root).from(clazz);

			Predicate where = builder.conjunction();
			for (Entry<String, Object> param : filters.entrySet()) {
				if (param.getValue() instanceof Set && !((Set)param.getValue()).isEmpty()) {
					In<Object> in = builder.in(PathUtil.get(root, param.getKey()));
					for (Object element : (Set)param.getValue()) {
						in.value(element);
					}
					where = builder.and(where, in);
				} else if (param.getValue() == null) {
					where = builder.and(where, builder.isNull(PathUtil.get(root, param.getKey())));
				} else {
					where = builder.and(where, builder.equal(PathUtil.get(root, param.getKey()), param.getValue()));					
				}
			}
			criteria.where(where);
			
			List<Order> orderBy = new ArrayList<Order>();
			for (String ascending : sorting.getAscending()) {
				orderBy.add(builder.asc(PathUtil.get(root, ascending)));
			}
			for (String descending : sorting.getDescending()) {
				orderBy.add(builder.desc(PathUtil.get(root, descending)));
			}
			criteria.orderBy(orderBy);

			TypedQuery<E> query = em.createQuery(criteria);
			query.setFirstResult(paging.getFirstResult());
			query.setMaxResults(paging.getMaxResults());
			
			return query.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na inserção de dados.");
		}
	}
	
	public <E extends IBaseEntity> boolean validateConstraints(E object) {
		ValidatorFactory vf = Validation.buildDefaultValidatorFactory();
		Validator validator = vf.getValidator();
		Set<ConstraintViolation<E>> constraintViolations = validator.validate(object);
		if (constraintViolations.size() > 0) {
			throw new ConstraintViolationException(new HashSet<ConstraintViolation<?>>(constraintViolations));
		}

		return true;
	}
	
	public <E extends IBaseEntity> E findById(Class<E> clazz, Integer id) throws SGIException {
		try {
			return em.find(clazz, id);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro ao pequisar por id a classe.", e);
			throw new SGIErrorException("Ocorreu um erro ao pequisar por id a classe.");
		}
	}
	
	public <E extends IBaseEntity> BaseNamedQuery<E> runNamedQuery(String namedQuery)
			throws SGIException {
		return new BaseNamedQuery<E>(namedQuery, em);
	}

	public <E extends IBaseEntity> BaseNativeQuery<E> runNativeQuery(String nativeQuery)
			throws SGIException {
		return new BaseNativeQuery<E>(nativeQuery, em);
	}

	public <E extends IBaseEntity> BaseQuery<E> runQuery(String query)
			throws SGIException {
		return new BaseQuery<E>(query, em);
	}
	
	private void setEntityManager(EntityManager em) {
		this.em = em;
	}
	
	public EntityManager getEntityManager() {
		return em;
	}
}
