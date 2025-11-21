package br.gov.ms.sgi.crud.dao;

import br.gov.ms.sgi.crud.dao.query.*;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.beanutils.BeanToPropertyValueTransformer;
import org.apache.commons.collections.CollectionUtils;
import org.apache.log4j.Logger;
import org.eclipse.persistence.jpa.JpaEntityManager;
import org.eclipse.persistence.sessions.CopyGroup;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.*;
import javax.persistence.criteria.*;
import javax.persistence.criteria.CriteriaBuilder.In;
import java.lang.reflect.Field;
import java.util.*;
import java.util.Map.Entry;

/**
 * Session Bean implementation class BaseDAO
 */
@Default
@Local(IBaseDAO.class)
@Stateless(name = "BaseDAO")
public class BaseDAO implements IBaseDAO {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getRootLogger();

	@PersistenceContext(unitName = "siriema")
	protected EntityManager em;

	@Override
	public <E extends IBaseEntity> E insertOrUpdate(E model) throws SGIException {
		try {
			if (isPersistent(model)){
				em.merge(model);
			}else {
				em.persist(model);
			}
			em.flush();
			return model;
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na inserção dos dados.");
		} catch(Exception e){
			e.printStackTrace();
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na inserção dos dados.");
		}
	}

	@Override
	public <E extends IBaseEntity> E insert(Class<E> clazz) throws SGIException {
		try {
			return clazz.cast(insertOrUpdate(clazz.cast(clazz)));
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na inserção dos dados.");
		}
	}

	@Override
	public <E extends IBaseEntity> E insert(E model) throws SGIException {
		try {
			model = insertOrUpdate(model);
			return model;
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na inserção dos dados.");
		}
	}
	
	@Override
	public <E extends IBaseEntity> E insertWithoutFlush(E model) throws SGIException {
		try {
			em.persist(model);
			return model;
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na inserção dos dados.");
		}
	}

	@Override
	public <E extends IBaseEntity> E update(E model) throws SGIException {
		try {
			return em.merge(model);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	@Override
	public <E extends IBaseEntity> void delete(E model) throws SGIException {
		try {
			if (model == null) {
				return;
			}
			if (!em.contains(model)) {
				model = em.merge(model);
			}
			em.remove(model);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na remoção dos dados.");
		}
	}

	@Override
	public <E extends IBaseEntity> boolean isPersistent(E model) throws SGIException {
		try {
			return em.contains(model);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na verificação de percistencia dos dados.");
		}
	}

	@Override
	public <E extends IBaseEntity> E findById(Class<E> clazz, Integer id) throws SGIException {
		try {
			return em.find(clazz, id);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro ao pequisar por id a classe.", e);
			throw new SGIErrorException("Ocorreu um erro ao pequisar por id a classe.");
		}
	}
	
	@Override
	public <E extends IBaseEntity> E findById(Class<E> clazz, Integer id, boolean detach) throws SGIException {
		try {
			E model = em.find(clazz, id);
			if (detach && isPersistent(model)) {
				em.detach(model);
			}
			return model;
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro ao pequisar por id a classe.", e);
			throw new SGIErrorException("Ocorreu um erro ao pequisar por id a classe.");
		}
	}

	@Override
	public <E extends IBaseEntity> BaseNamedQuery<E> runNamedQuery(String namedQuery)
			throws SGIException {
		return new BaseNamedQuery<E>(namedQuery, em);
	}

	@Override
	public <E extends IBaseEntity> BaseNativeQuery<E> runNativeQuery(String nativeQuery)
			throws SGIException {
		return new BaseNativeQuery<E>(nativeQuery, em);
	}

	@Override
	public <E extends IBaseEntity> BaseQuery<E> runQuery(String query)
			throws SGIException {
		return new BaseQuery<E>(query, em);
	}

	@Override
	public <E extends IBaseEntity> List<E> findAll(Class<E> clazz) throws SGIException {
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

	@Override
	public <E extends IBaseEntity> List<E> findAll(Class<E> clazz, String... orders)
			throws SGIException {
		try {
			CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
			CriteriaQuery<E> criteria = criteriaBuilder.createQuery(clazz);
			Root<E> root = criteria.from(clazz);
			criteria.select(root).from(clazz);
			
			for (int i = 0; i < orders.length; i++) {
				if (orders[i] != null) {
					String[] params = orders[i].split(" ");
					if (params.length > 1 && params[1].equalsIgnoreCase("desc")) {
						criteria.orderBy(criteriaBuilder.desc(root.get(params[0])));
					} else {
						criteria.orderBy(criteriaBuilder.asc(root.get(params[0])));
					}
				}
			}

			TypedQuery<E> query = em.createQuery(criteria);
			return query.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}

	@Override
	public <E extends IBaseEntity> List<E> findAll(Class<E> clazz, Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException {
		try {
			CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
			CriteriaQuery<E> criteria = criteriaBuilder.createQuery(clazz);
			Root<E> root = criteria.from(clazz);
			criteria.select(root).from(clazz);

			/*
			 * ORDENANDO
			 */
			sort = filterArray(sort);
			if(sort != null && sort.length > 0){
				for (int i = 0; i < sort.length; i++) {
					if(i == 0 && order != null){
						if(order.equals("DESCENDING")){
							criteria.orderBy(criteriaBuilder.desc(getRoot(root,sort[i])));
						}else{
							criteria.orderBy(criteriaBuilder.asc(getRoot(root,sort[i])));
						}
					}else{
						criteria.orderBy(criteriaBuilder.asc(getRoot(root,sort[i])));
					}
				}
			}

			TypedQuery<E> query = em.createQuery(criteria).setMaxResults(maxPerPage).setFirstResult(startingAt);
			return query.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}

	/**
	 * O método retorna a contagem de resultados da Entidade recebida
	 */
	@Override
	public <E extends IBaseEntity> Long getRowCount(Class<E> clazz) {
		try {
			CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
			CriteriaQuery<Long> criteria = criteriaBuilder.createQuery(Long.class);
			Root<E> root = criteria.from(clazz);
			CriteriaQuery<Long> select = criteria.select(criteriaBuilder.count(root));

			TypedQuery<Long> query = em.createQuery(select);
			return query.getSingleResult();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
    }

    public void flush() throws SGIException {
		try {
			em.flush();
		} catch (PersistenceException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro inesperado no flush. "+e.getMessage());
		}catch(Exception e){
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro inesperado no flush. "+e.getMessage());
		}
    }

    public void refresh(Object object) throws SGIException {
		try {
			em.refresh(object);
		} catch (PersistenceException e) {
			throw new SGIErrorException("Ocorreu um erro inesperado no refresh. "+e.getMessage());
		} catch(Exception e){
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro inesperado no refresh. "+e.getMessage());
		}
    }

	public EntityManager getEntityManager() {
		return em;
	}

	@Override
	public <E extends IBaseEntity> List<E> findAllUnique(Class<E> clazz, String field, Object value)
			throws SGIException {
		try {
			CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
			CriteriaQuery<E> criteria = criteriaBuilder.createQuery(clazz);
			Root<E> root = criteria.from(clazz);
			criteria.select(root).from(clazz);

			Predicate p = criteriaBuilder.equal(root.get(field), value);
			criteria.where(p);

			TypedQuery<E> query = em.createQuery(criteria);
			return query.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na inserção de dados.");
		}
	}

	@Override
	public <E extends IBaseEntity> List<E> findAllByFieldsAndValues(Class<E> clazz, E model, String[] fields, Object[] values)
			throws SGIException {
		try {
			CriteriaBuilder builder = em.getCriteriaBuilder();
			CriteriaQuery<E> criteria = builder.createQuery(clazz);
			Root<E> root = criteria.from(clazz);
			criteria.select(root).from(clazz);

			Predicate where = builder.conjunction();
			for (int i = 0; i < fields.length; i++) {
				if(fields[i]!=null){
					where = builder.and(where, builder.equal(root.get(fields[i]), values[i]));
				}
			}
			
			criteria.where(where);

			TypedQuery<E> query = em.createQuery(criteria);
			return query.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na inserção de dados.");
		}
	}

	/**
	 * O método recebe um Array de String, e retorna um novo array, sem os valores null
	 * @param array
	 * @return
	 */
	protected String[] filterArray(String[] array){
		String array2[] = null;
		if(array != null){
			//Criando lista a partir de array
			List<String> lista = new ArrayList<String>();
			for(int i = 0; i < array.length; i++){
				if(array[i] != null){
					lista.add(array[i]);
				}
			}
			//Criando novo array a partir da lista
			if(lista.size() > 0){
				array2 = new String[lista.size()];
				for(int i = 0; i < lista.size(); i++){
					array2[i] = lista.get(i);
				}
			}
		}
		return array2;
	}

	protected <E> Path<E> getRoot(Root<E> root, String sort){
		StringTokenizer st = new StringTokenizer(sort, ".",false);
		Path<E> retorno= null;

		if(st.hasMoreTokens()){
			retorno = root.get(st.nextToken());
		}
		while(st.hasMoreTokens()){
			String elemento = st.nextToken();
			retorno = retorno.get(elemento);
		}
		return retorno;
	}
	
	@Override
	public <E extends IBaseEntity> E copy(Class<E> clazz, E model) {
		CopyGroup group = new CopyGroup();
		group.setDepth(CopyGroup.CASCADE_ALL_PARTS);
		group.setShouldResetPrimaryKey(true);

		E copy = clazz.cast(em.unwrap(JpaEntityManager.class).copy(model, group));

		return copy;
	}
	
	@Override
	public <E extends IBaseEntity> E get(Class<E> clazz, E model) {
		return findById(clazz, model.getId());
	}

	/**
	 *	Remove os objetos da collectionClass onde o field to tipo de model seja igual a model  
	 */
	@Override
	public <E extends IBaseEntity, C extends IBaseEntity> void deleteCollection(E model, Class<C> collectionClass) {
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
			
			String query = String.format("Delete from %s c Where c.%s = :model",
								collectionClass.getSimpleName(), 
								mappedBy);
			
			try {
				em.createQuery(query).setParameter("model", model).executeUpdate();			
			} catch (PersistenceException e) {
				logger.error("Erro ao executar a query: " + query, e);
				throw new SGIErrorException("Ocorreu um erro inesperado durante a remoção de dados associados.");
			}			
		}
	}
	
	/**
	 *	Remove os objetos da collectionClass onde fieldName seja igual a model  
	 */
	@Override
	public <E extends IBaseEntity, C extends IBaseEntity> void deleteCollection(E model, Class<C> collectionClass, String fieldName) {
		if (model != null && model.isPersistent()) {
			Field[] fields = collectionClass.getDeclaredFields();
			String mappedBy = null;
			
           	for (Field field : fields) {
           		if (field.getName().equals(fieldName)) {
	    			mappedBy = field.getName();
	    			break;
	    		}
	    	}
			
			if (mappedBy == null) {
				throw new IllegalArgumentException("A entidade ["+collectionClass.getSimpleName()+"] não possui um atributo denominado ["+fieldName+"].");
			}
			
			String query = String.format("Delete from %s c Where c.%s = :model",
								collectionClass.getSimpleName(), 
								mappedBy);
			
			try {
				em.createQuery(query).setParameter("model", model).executeUpdate();			
			} catch (PersistenceException e) {
				logger.error("Erro ao executar a query: " + query, e);
				throw new SGIErrorException("Ocorreu um erro inesperado durante a remoção de dados associados.");
			}			
		}
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public <E extends IBaseEntity> void deleteFromList(List<E> listToRemove) throws SGIException {
		if (!listToRemove.isEmpty()) {
			Class<?> entityClass = listToRemove.get(0).getClass();
			
			List<Integer> ids = (List<Integer>) CollectionUtils.collect(
					listToRemove, new BeanToPropertyValueTransformer("id"));

			String query = String.format("Delete from %s e Where e.id In :ids",
								entityClass.getSimpleName(), 
								ids);
			
			try {
				em.createQuery(query).setParameter("ids", ids).executeUpdate();
			} catch (PersistenceException e) {
				logger.error("Erro ao executar a query: " + query, e);
				throw new SGIErrorException("Ocorreu um erro inesperado durante a remoção de dados associados.");
			}			
		}
	}
	
	@Override
    public <E extends IBaseEntity> E duplicate(E model) throws SGIException {
		try {
			em.persist(model);
			em.flush();
			return model;
		} catch (PersistenceException e) {
			logger.info("Ocorreu um erro inesperado na duplicação do dados. "+e.getMessage());
			throw new SGIErrorException("Ocorreu um erro inesperado na duplicação do dados. "+e.getMessage());
		}
    }
	
	@Override
	@SuppressWarnings("rawtypes")
	public <E extends IBaseEntity> E findOneByFilter(Class<E> clazz, Map<String, Object> filters) throws SGIException {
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
			
			TypedQuery<E> query = em.createQuery(criteria);
			return query.getSingleResult();
		} catch (NoResultException e) {
			logger.error(e);
			return null;
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException(
					"Ocorreu um erro inesperado na inserção de dados.");
		}
	}
	
	@Override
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
	
	@Override
	@SuppressWarnings("rawtypes")
	public <E extends IBaseEntity> Long countAllByFilter(Class<E> clazz, Map<String, Object> filters) {
		try {
			CriteriaBuilder builder = em.getCriteriaBuilder();
			CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
			Root<E> root = criteria.from(clazz);
			criteria.select(builder.count(root));
			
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

			TypedQuery<Long> query = em.createQuery(criteria);
			return query.getSingleResult();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
    }
	
	@Override
	public Query createNamedQuery(String namedQuery) throws SGIException {
		try {
			return em.createNamedQuery(namedQuery);
		} catch (PersistenceException e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public <E extends IBaseEntity> TypedQuery<E> createNamedQuery(String namedQuery, Class<E> clazz, QueryPaging paging) throws SGIException {
		try {
			return em.createNamedQuery(namedQuery, clazz)
						.setFirstResult(paging.getFirstResult())
						.setMaxResults(paging.getMaxResults());
		} catch (PersistenceException e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public Query createQuery(String sqlQuery) throws SGIException {
		try {
			return em.createQuery(sqlQuery);
		} catch (PersistenceException e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public <E extends IBaseEntity> TypedQuery<E> createQuery(String sqlQuery, Class<E> clazz, QueryPaging paging) throws SGIException {
		try {
			return em.createQuery(sqlQuery, clazz)
						.setFirstResult(paging.getFirstResult())
						.setMaxResults(paging.getMaxResults());
		} catch (PersistenceException e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	public void setEntityManager(EntityManager em) {
		this.em = em;
	}
}