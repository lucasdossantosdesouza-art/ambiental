package br.gov.ms.sgi.crud.dao;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import br.gov.ms.sgi.crud.dao.query.BaseNamedQuery;
import br.gov.ms.sgi.crud.dao.query.BaseNativeQuery;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface IBaseDAO extends Serializable{

    <E extends IBaseEntity> E insertOrUpdate(E model) throws SGIException;

    public <E extends IBaseEntity> E insert(Class<E> model) throws SGIException;

	public <E extends IBaseEntity> E insert(E model) throws SGIException;

	public <E extends IBaseEntity> E update(E model) throws SGIException;

	public <E extends IBaseEntity> void delete(E model) throws SGIException;

	public <E extends IBaseEntity> boolean isPersistent(E model) throws SGIException;

	public <E extends IBaseEntity> E findById(Class<E> clazz, Integer id) throws SGIException;

	public <E extends IBaseEntity> E findById(Class<E> clazz, Integer id, boolean detach) throws SGIException;

	public <E extends IBaseEntity> BaseNamedQuery<E> runNamedQuery(String namedQuery) throws SGIException;

	public <E extends IBaseEntity> BaseNativeQuery<E> runNativeQuery(String nativeQuery) throws SGIException;

	public <E extends IBaseEntity> BaseQuery<E> runQuery(String query) throws SGIException;

	public <E extends IBaseEntity> Long getRowCount(Class<E> clazz);

	public <E extends IBaseEntity> List<E> findAll(Class<E> clazz) throws SGIException;

	public <E extends IBaseEntity> List<E> findAll(Class<E> clazz, String... order) throws SGIException;

	public <E extends IBaseEntity> List<E> findAll(Class<E> clazz, Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException;

	public void flush() throws SGIException;

	public void refresh(Object object) throws SGIException;

	public EntityManager getEntityManager() throws SGIException;
	
	public <E extends IBaseEntity> List<E> findAllUnique(Class<E> clazz, String field, Object value) throws SGIException;
	
	public <E extends IBaseEntity> List<E> findAllByFieldsAndValues(Class<E> clazz, E model, String[] fields, Object[] values) throws SGIException;

	public <E extends IBaseEntity> E copy(Class<E> clazz, E model);

	public <E extends IBaseEntity> E get(Class<E> clazz, E model);

	public <E extends IBaseEntity, C extends IBaseEntity> void deleteCollection(E model, Class<C> collectionClass);
	
	public <E extends IBaseEntity, C extends IBaseEntity> void deleteCollection(E model, Class<C> collectionClass, String fieldName);
	
	public <E extends IBaseEntity> void deleteFromList(List<E> listToRemove) throws SGIException;

	public <E extends IBaseEntity> E duplicate(E model) throws SGIException;

	public <E extends IBaseEntity> List<E> findAllByFilter(Class<E> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging)
			throws SGIException;

	public <E extends IBaseEntity> Long countAllByFilter(Class<E> clazz, Map<String, Object> filters);

	public <E extends IBaseEntity> E findOneByFilter(Class<E> clazz, Map<String, Object> filters) throws SGIException;

	public Query createNamedQuery(String namedQuery) throws SGIException;
	
	public <E extends IBaseEntity> TypedQuery<E> createNamedQuery(String namedQuery, Class<E> clazz, QueryPaging paging) throws SGIException;

	public Query createQuery(String sqlQuery) throws SGIException;
	
	public <E extends IBaseEntity> TypedQuery<E> createQuery(String sqlQuery, Class<E> clazz, QueryPaging paging) throws SGIException;

	public <E extends IBaseEntity> E insertWithoutFlush(E model) throws SGIException;
}
