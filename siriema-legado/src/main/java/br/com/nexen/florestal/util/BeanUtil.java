package br.com.nexen.florestal.util;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.Id;
import javax.persistence.metamodel.Attribute;
import javax.persistence.metamodel.EntityType;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.xfweb.util.QueryBuilder;

public class BeanUtil {

	private static final Logger logger = Logger.getLogger(BeanUtil.class);

	public Object copy(Object bean, Licenca licenca, EntityManager em)
			throws IllegalAccessException, InvocationTargetException,
			NoSuchMethodException {
		Integer oldId = getId(bean);
		String idName = getIdName(bean, em);

		em.detach(bean);
		setId(bean, null, em);
		em.persist(bean);
		em.flush();

		Set<EntityType<?>> entities = em.getMetamodel().getEntities();
	
		for (EntityType<?> entityType : entities) {
			Set<?> attrs = entityType.getAttributes();

			for (Object object : attrs) {
				Attribute<?, ?> attr = (Attribute<?, ?>) object;
				if (attr.getJavaType().equals(bean.getClass())) {
					List<?> beans = loadRelation(entityType.getJavaType(),
							idName, attr.getName(), oldId, em);
					for (Object tmpBean : beans) {
						duplicateCascade(tmpBean, attr.getName(), bean, em);
					}
				}
			}
		}
		// Aponta o bean pra licenca.
		PropertyUtils.setSimpleProperty(bean, "processo", null);
		PropertyUtils.setSimpleProperty(bean, "licenca", licenca);

		return bean;
	}

	private void duplicateCascade(Object beanAtual, String relationAttr,
			Object beanAlvo, EntityManager em) throws IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {
		
		Integer oldId = getId(beanAtual);
		String idName = getIdName(beanAtual, em);

		em.detach(beanAtual);
		setId(beanAtual, null, em);
		PropertyUtils.setSimpleProperty(beanAtual, relationAttr, beanAlvo);
		em.persist(beanAtual);
		em.flush();

		Set<EntityType<?>> entities = em.getMetamodel().getEntities();

		for (EntityType<?> entityType : entities) {
			Set<?> attrs = entityType.getAttributes();

			for (Object object : attrs) {
				Attribute<?, ?> attr = (Attribute<?, ?>) object;
				if (attr.getJavaType().equals(beanAtual.getClass())) {
					List<?> beans = loadRelation(entityType.getJavaType(),
							idName, attr.getName(), oldId, em);
					for (Object tmpBean : beans) {
						duplicateCascade(tmpBean, attr.getName(), beanAtual, em);
					}
				} 
			}
		}


	}

	public Integer getId(Object bean) {
		Class<?> cls = bean.getClass();
		try {
			for (Field field : cls.getDeclaredFields()) {
				if (field.isAnnotationPresent(Id.class)) {
					return (Integer) PropertyUtils.getSimpleProperty(bean,
							field.getName());
				}
			}
		} catch (SecurityException e) {
			logger.error("Não foi possível acessar o ID do bean.", e);
			return null;
		} catch (IllegalAccessException e) {
			logger.error("Não foi possível acessar o ID do bean.", e);
			return null;
		} catch (InvocationTargetException e) {
			logger.error("Não foi possível acessar o ID do bean.", e);
			return null;
		} catch (NoSuchMethodException e) {
			logger.error("O bean não possui uma propriedade marcada como ID.",
					e);
			return null;
		}
		return null;
	}

	public List<?> loadRelation(Class<?> beanClass, String idName,
			String attrName, Integer id, EntityManager em) {
		return QueryBuilder.buildRelationLoadQuery(beanClass, idName, attrName,
				id, em).getResultList();
	}

	public void setId(Object bean, Integer id, EntityManager em) {

		String idName = em.getMetamodel().entity(bean.getClass())
				.getId(Integer.class).getName();
		try {
			PropertyUtils.setSimpleProperty(bean, idName, id);
		} catch (IllegalAccessException e) {
			logger.error("Não foi possível acessar o ID do bean.", e);
		} catch (InvocationTargetException e) {
			logger.error("Não foi possível acessar o ID do bean.", e);
		} catch (NoSuchMethodException e) {
			logger.error("O bean não possui uma propriedade marcada como ID.",
					e);
		}
	}

	public String getIdName(Object bean, EntityManager em) {
		return em.getMetamodel().entity(bean.getClass()).getId(Integer.class)
				.getName();
	}

	public static <T> T firstNonNull(T... params)
	{
		for (T param : params)
			if (param != null)
				return param;
		return null;
	}

	public static boolean allNotNull(final Object... values) {
		if (values == null) {
			return false;
		}
		for (final Object val : values) {
			if (val == null) {
				return false;
			}
		}
		return true;
	}
}
