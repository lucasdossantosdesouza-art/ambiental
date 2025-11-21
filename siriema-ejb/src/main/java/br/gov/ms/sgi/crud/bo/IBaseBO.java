package br.gov.ms.sgi.crud.bo;

import java.util.List;
import java.util.Map;

import javax.validation.ConstraintViolationException;

import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author lcmaia
 *
 * @param <E>
 */
public interface IBaseBO<E extends IBaseEntity> {

	/**
	 * @param clazz
	 * @param id
	 * @return
	 * @throws Exception
	 */
	E findById(Class<E> clazz, Integer id) throws SGIException;

	/**
	 * @param clazz
	 * @return
	 * @throws Exception
	 */
	List<E> findAll(Class<E> clazz) throws SGIException;

	/**
	 * @param clazz
	 * @param orders
	 * @return
	 * @throws Exception
	 */
	List<E> findAll(Class<E> clazz, String... orders) throws SGIException;

	/**
	 *
	 * @param clazz
	 * @param startingAt
	 * @param maxPerPage
	 * @param orders
	 * @return
	 * @throws SGIException
	 */
	List<E> findAll(Class<E> clazz, Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException;

	/**
	 *
	 * @param clazz
	 * @return
	 * @throws SGIException
	 */
	Long getRowCount(Class<E> clazz) throws SGIException;

	/**
	 * @param model
	 * @return
	 * @throws Exception
	 */
	E save(E model) throws SGIException;

	/**
	 * @param model
	 * @throws Exception
	 */
	void delete(E model) throws SGIException;

	List<E> findFiltered(Class<E> clazz, Map<String, Object> filters) throws ClassNotFoundException;

	List<E> findFiltered(Class<E> clazz, Map<String, Object> filters, String... orderBy) throws ClassNotFoundException;
	
	void resetAttrBean(Object bean, String... attr);

	List<E> autocomplete(Class<E> clazz, String paramName, String value);

	List<E> runNamedQuery(String namedQuery) throws SGIException;

	@Deprecated
	List<E> findFiltered(Class<E> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException;

	List<E> findFiltered(Class<E> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException;
	
	Long getRowCountFiltered(Map<String, Object> filters, Class<E> clazz) throws ClassNotFoundException;
	
	String formataSequence(Integer sequencia, String prefixo,String separador, String formato, String str1, String str2) throws SGIException;

	E saveWithoutFlush(E model) throws SGIException,
			ConstraintViolationException;

	<E extends IBaseEntity> List<E> saveAll(List<E> models) throws SGIException;

	List<E> saveAllWithoutFlush(List<E> models);
}
