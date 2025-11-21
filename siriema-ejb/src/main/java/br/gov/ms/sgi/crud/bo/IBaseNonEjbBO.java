package br.gov.ms.sgi.crud.bo;

import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

public interface IBaseNonEjbBO<E extends IBaseEntity> extends Serializable {

	E findById(Class<E> clazz, Integer id) throws SGIException;

	List<E> findAll(Class<E> clazz) throws SGIException;

	List<E> findAll(Class<E> clazz, String... order) throws SGIException;
	
	List<E> findAll(Class<E> clazz, Map<String, Object> filters) throws SGIException;

	List<E> findAll(Class<E> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging) throws SGIException;
	
	void setDao(IBaseDAO dao);

}
