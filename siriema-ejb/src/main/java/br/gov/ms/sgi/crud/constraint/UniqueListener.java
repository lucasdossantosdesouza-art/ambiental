package br.gov.ms.sgi.crud.constraint;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.ArrayUtils;
import org.apache.log4j.Logger;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.annotation.Uniques;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.UniqueViolationException;

public class UniqueListener {

	private static final Logger log = Logger.getRootLogger();
	
	private static final String BASEDAO_JNDI_PATH = "java:app/siriema-ejb/BaseDAO!br.gov.ms.sgi.crud.dao.IBaseDAO";
	private IBaseDAO dao;
	
	@PrePersist
	@PreUpdate
	public void validate(IBaseEntity entity) {
		if (entity.getClass().isAnnotationPresent(Uniques.class)) {
			Uniques u = entity.getClass().getAnnotation(Uniques.class);
			handleUniques(entity, u.value());
		} else if (entity.getClass().isAnnotationPresent(Unique.class)) {
			Unique u = entity.getClass().getAnnotation(Unique.class);
			handleUnique(entity, u);
		}
	}
	
	private void handleUniques(IBaseEntity entity, Unique... uniques) {
		for (int i = 0; i < uniques.length; i++) {
			Unique unique = uniques[i];
			handleUnique(entity, unique);
		}
	}
	
	@SuppressWarnings("unchecked")
	private void handleUnique(IBaseEntity entity, Unique unique) {
		String[] fields = unique.attributes();
		Object[] values = new Object[fields.length];
		
		try {
			// Carrega array de valores para pesquisa e comparação
			for (int i = 0; i < fields.length; i++) {
				String field = fields[i];
				Object tmpValue = PropertyUtils.getProperty(entity, field);
				// caso o valor não seja nulo seu valor será validado
				if (tmpValue != null) {
					values[i] = tmpValue;
				} else {
					// de outro modo deve ser desconsiderado
					fields = (String[]) ArrayUtils.remove(fields, i);
					i = 0;
				}
			}
		} catch (IllegalAccessException e) {
			log.error("Erro IllegalAccessException na validação de unique", e);
		} catch (InvocationTargetException e) {
			log.error("Erro InvocationTargetException na validação de unique", e);
		} catch (NoSuchMethodException e) {
			log.error("Erro NoSuchMethodException na validação de unique", e);
		}
		
		if (dao == null) { 
			setDao();
		}
		
		if (!ArrayUtils.isEmpty(fields)) {
			List<IBaseEntity> list = dao.findAllByFieldsAndValues(
					((Class<IBaseEntity>) entity.getClass()), entity, fields,values);
			
			if (entity.isPersistent()) {
				if (list.size() > 0 && !list.contains(entity)) {
					throw new UniqueViolationException(unique.message());
				}
			} else {
				if (list.size() > 0) {
					throw new UniqueViolationException(unique.message());
				}
			}
		}
	}
	
	private void setDao() {
		try {
			Context ctx = new InitialContext();
			this.dao = (IBaseDAO) ctx.lookup(BASEDAO_JNDI_PATH);
		} catch (NamingException e) {
			log.error("Erro de lookup para o recurso ["+BASEDAO_JNDI_PATH+"].",e);
		}
	}
	
}
