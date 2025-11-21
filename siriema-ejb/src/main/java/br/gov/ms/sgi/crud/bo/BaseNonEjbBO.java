package br.gov.ms.sgi.crud.bo;

import br.gov.ms.imasul.siriema.util.cdi.CDIServiceObjectLookup;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.log4j.Logger;

import javax.inject.Named;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.util.List;
import java.util.Map;

@Named
public class BaseNonEjbBO<E extends IBaseEntity> implements IBaseNonEjbBO<E> {

	/**
	 * 
	 */
	protected static Logger logger = Logger.getRootLogger();
	
	private static final long serialVersionUID = 1L;

	protected IBaseDAO dao;

	public BaseNonEjbBO() {
		CDIServiceObjectLookup<IBaseDAO> cdiServiceObjectLookup = new CDIServiceObjectLookup<IBaseDAO>();
        Context cx;
        try {
            cx = new InitialContext();
            dao = (IBaseDAO) cx.lookup("java:global/siriema-ear/siriema-ejb/BaseDAO!br.gov.ms.sgi.crud.dao.IBaseDAO");
        } catch (NamingException e) {
            logger.info("Ocorreu um erro ao tentar iniciar o contexto - " + e.getMessage());
        }

	}

	@Override
	public E findById(Class<E> clazz, Integer id) throws SGIException {
		return dao.findById(clazz, id);
	}

	@Override
	public List<E> findAll(Class<E> clazz) throws SGIException {
		return dao.findAll(clazz);
	}

	@Override
	public List<E> findAll(Class<E> clazz, String... order) throws SGIException {
		return dao.findAll(clazz, order);
	}

	@Override
	public List<E> findAll(Class<E> clazz, Map<String, Object> filters) throws SGIException {
		return dao.findAllByFilter(clazz, filters, new DefaultSorting(), new DefaultPaging());
	}

	@Override
	public List<E> findAll(Class<E> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging) throws SGIException {
		return dao.findAllByFilter(clazz, filters, sorting, paging);
	}

	public void setDao(IBaseDAO dao) {
		this.dao = dao;
	}

}
