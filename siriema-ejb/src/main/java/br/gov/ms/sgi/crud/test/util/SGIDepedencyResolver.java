package br.gov.ms.sgi.crud.test.util;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.ArrayUtils;

import br.com.nexen.xfweb.model.Group;
import br.com.nexen.xfweb.model.Module;
import br.com.nexen.xfweb.model.User;
import br.gov.ms.imasul.siriema.bo.GrupoBO;
import br.gov.ms.imasul.siriema.bo.IUsuarioBO;
import br.gov.ms.imasul.siriema.bo.UsuarioBO;
import br.gov.ms.imasul.siriema.entity.AuditEntry;
import br.gov.ms.imasul.siriema.entity.Grupo;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.imasul.siriema.interceptor.AuditInterceptor;
import br.gov.ms.imasul.xfweb.controller.UserController;
import br.gov.ms.imasul.xfweb.qualifier.LoggedIn;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.annotation.CNPJ;
import br.gov.ms.sgi.crud.annotation.CPF;
import br.gov.ms.sgi.crud.annotation.Email;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.BaseDAO;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.entity.BaseEntity;


public class SGIDepedencyResolver {
	
	private Class<?>[] baseClasses = { IBaseBO.class, BaseBO.class,
			IBaseDAO.class, BaseDAO.class, BaseEntity.class };

	private Class<?>[] auditClasses = { Usuario.class, Module.class, Grupo.class,
			br.com.nexen.xfweb.model.System.class, Group.class, AuditInterceptor.class, Audited.class, AuditEntry.class, User.class,
			IUsuarioBO.class, UsuarioBO.class, GrupoBO.class, GrupoBO.class, LoggedIn.class, UserController.class };

	private Class<?>[] validationClasses = { CNPJ.class, CPF.class, Unique.class, Email.class, SQLDate.class };
	
	//classe base de entidades
	private static final Class<BaseEntity> BASE_ENTITY = BaseEntity.class;


	public static SGIDepedencyResolver getInstance(){
		return new SGIDepedencyResolver();
	}

	
	public Class<?>[] getBaseClasses() {
		return baseClasses;
	}

	public void setBaseClasses(Class<?>[] baseClasses) {
		this.baseClasses = baseClasses;
	}

	public Class<?>[] getAuditClasses() {
		return auditClasses;
	}

	public void setAuditClasses(Class<?>[] auditClasses) {
		this.auditClasses = auditClasses;
	}

	public Class<?>[] getValidationClasses() {
		return validationClasses;
	}

	public void setValidationClasses(Class<?>[] validationClasses) {
		this.validationClasses = validationClasses;
	}

	public Class<?>[] resolveDependency(Class<?>... clazzez){
		Class<?>[] tmpClazzez = null;
		Class<?>[] resClazzez = null;

		for (int i = 0; i < clazzez.length; i++) {
			Class<?> class1 = clazzez[i];
			tmpClazzez =(Class<?>[]) ArrayUtils.addAll(baseClasses, resolve(class1).toArray());
			tmpClazzez =(Class<?>[]) ArrayUtils.addAll(tmpClazzez, auditClasses);
			tmpClazzez =(Class<?>[]) ArrayUtils.addAll(tmpClazzez, validationClasses);
			resClazzez = addClasses(resClazzez,tmpClazzez);
		}
		return resClazzez;
	}

	/**
	 * Adiciona dois arrays de classes sem duplicar classes no array final
	 * @param clazzez1
	 * @param clazzez2
	 * @return
	 */
	private Class<?>[] addClasses(Class<?>[] clazzez1, Class<?>[] clazzez2){
		for (int i = 0; i < clazzez2.length; i++) {
			Class<?> tmpClass = clazzez2[i];
			if(!ArrayUtils.contains(clazzez1, tmpClass)){
				clazzez1 = (Class<?>[]) ArrayUtils.add(clazzez1, tmpClass);
			}
		}
		return clazzez1;
	}

	private List<Class<?>> resolve(Class<?> clazz){
		List<Class<?>> clazzez = new ArrayList<Class<?>>(10);
		clazzez.addAll(resolveHierarchy(clazz));
		clazzez.addAll(resolveAssociation(clazz));

		return clazzez;
	}

	private List<Class<?>> resolveHierarchy(Class<?> clazz){
		List<Class<?>> clazzez = new ArrayList<Class<?>>(10);
		if(clazz.getSuperclass()!=Object.class && clazz.getSuperclass()!=BASE_ENTITY){
			clazzez.add(clazz);
			clazzez.addAll(resolve(clazz.getSuperclass()));
			return clazzez;
		}
		clazzez.add(clazz);
		return clazzez;
	}

	private List<Class<?>> resolveAssociation(Class<?> clazz){
		return resolveDependencieFromFields(clazz.getDeclaredFields());
	}

	private List<Class<?>> resolveDependencieFromFields(Field[] fields){
		List<Class<?>> clazzez = new ArrayList<Class<?>>(10);
		for (int i = 0; i < fields.length; i++) {
			Field field = fields[i];
			if (!field.getType().equals(field.getDeclaringClass())
					&& field.getType().getCanonicalName().startsWith("br.gov.ms")
					&& !field.getType().isEnum()) {
				clazzez.addAll(resolve(field.getType()));
			} else if (!field.getType().equals(field.getDeclaringClass())
					&& field.getType().getCanonicalName().startsWith("br.gov.ms")
					&& field.getType().isEnum()) {
				clazzez.add(field.getType());
			}
		}
		return clazzez;
	}

}
