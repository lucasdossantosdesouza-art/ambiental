package br.gov.ms.imasul.siriema.util;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.apache.log4j.Logger;

import br.gov.ms.sgi.crud.entity.BaseEntity;

public final class ObjectUtil {
	
	private ObjectUtil() {
    }

	/**
	 * Reseta de maneira recursiva o valor do atributo anotado com \@Id para o objeto 
	 * e para cada elemento de seus atributos do tipo List<?> 
	 * @param obj
	 */
	public static <E> void deepResetID(E obj) {
		try {
			if (obj != null) {
				Class<?> clazz = obj.getClass();
				iterateFields(obj, clazz.getDeclaredFields());
				
	            while (true) {
	                if (Object.class.equals(clazz)) {
	                    break;
	                }
	                clazz = clazz.getSuperclass();
					iterateFields(obj, clazz.getDeclaredFields());
	            }
	            
			}
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		}
	}

	private static <E> void iterateFields(E obj, Field[] fields) throws IllegalAccessException {
		for (int i = 0; i < fields.length; i++) {
			Field field = fields[i];
			if (!Modifier.isFinal(field.getModifiers())) {
				field.setAccessible(true);
				if (field.getAnnotation(javax.persistence.Id.class) != null) {
					field.set(obj, null);
				}
				if (field.get(obj) instanceof List<?>) {
					deepResetIDList((List<?>) field.get(obj));
				}
			}
		}
	}

	public static <E> void deepResetIDList(List<E> list) {
		if (list != null) {
			list.isEmpty();
			for (E item : list) {
				deepResetID(item);
			}
		}
	}
	
	/**
	 * Retorna a cópia do objeto recebido como parametro no método.
	 * @author dbsilva
	 * @param obj Objeto que será clonado
	 * @param resetID informa se o objeto será clonado com ID ou não.
	 * @return newObject novo Objeto.
	 * @throws InstantiationException
	 * @throws IllegalAccessException
	 * @throws NoSuchFieldException
	 * @throws SecurityException
	 */
	@SuppressWarnings("unchecked")
	public static <E extends Serializable> E cloneObject(E obj, boolean resetID) throws InstantiationException, 
						IllegalAccessException, NoSuchFieldException, SecurityException {
		
		E newObject = (E) obj.getClass().newInstance();
		
		Class<E> clazz = (Class<E>) obj.getClass();
		
		while(!clazz.equals(Object.class)){
			
			for(Field field: clazz.getDeclaredFields()){
				
				field.setAccessible(true);
				Object value = field.get(obj);
				
				if(value != null && !field.getName().equalsIgnoreCase("serialVersionUID") && !(value instanceof Logger)){
					if(Arrays.asList(clazz.getDeclaredFields()).contains(field)){
						Field fieldOfNewObject = clazz.getDeclaredField(field.getName());
						fieldOfNewObject.setAccessible(true);
						fieldOfNewObject.set(newObject, value);
					}
				}
			}
			clazz = (Class<E>) clazz.getSuperclass();
		}
		
		if(resetID){
			deepResetID(newObject);
		}
		
		return newObject;
	}
	
	public static boolean isMemberClass(Class<?> subClass, Class<?> superClass) {
		return superClass.isAssignableFrom(subClass);
	}
	
	public static void copyNonNullProperties(Object dest, Object orig) {
		try {
			BeanInfo beanInfo = Introspector.getBeanInfo(orig.getClass());
			
			PropertyDescriptor[] descriptors = beanInfo.getPropertyDescriptors();
			
			for(PropertyDescriptor propertyDescriptor : descriptors){
				Method writeMethod = propertyDescriptor.getWriteMethod();
				Method readMethod = propertyDescriptor.getReadMethod();
				
				if(writeMethod == null || readMethod == null){
					continue;
				}
				
				Object value = readMethod.invoke(orig);
				System.out.println(value);
				writeMethod.invoke(dest, value);
			}
				
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}
	
	private static boolean isValidBean(Object bean) {
		return bean != null;
	}
	
	public static Object getValue(Object bean, String nameField, Object value){
		if(!isValidBean(bean)){
			return false;
		}
		return getObjectFromValue(Arrays.asList(bean), nameField, value);
	}
	
	public static boolean containsValue(Object bean, String nameField, Object value){
		if(!isValidBean(bean)){
			return false;
		}
		return containsValue(Arrays.asList(bean), nameField, value);
	}
	
	public static boolean containsValue(List<?> list, String nameField, Object value){
		return getObjectFromValue(list, nameField, value) != null;
	}
	
	public static Object getObjectFromValue(List<?> list, String nameField, Object value){
		if(list == null){
			Logger.getLogger(ObjectUtil.class).debug("O Objeto passado para consulta está nulo.");
			return false;
		}
		
		if(nameField == null){
			throw new NullPointerException("Não foi passado o nome da field do bean.");
		}
		
		if(list.isEmpty()){
			return null;
		}
		
		try {
			for(Object o: list){
				Class<?> clazz = o.getClass();
				
				while(!clazz.equals(Object.class)){
					for(Field field: clazz.getDeclaredFields()){
						if(field.getName().equalsIgnoreCase(nameField)){
							field.setAccessible(true);

							Object obj = field.get(o);
							
							if(obj != null && obj.equals(value)){
								return o;
							}
						}
					}
					
					clazz = clazz.getSuperclass();
				}
			}
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	/**
	 * Recupera lista de tipos parametrizados no tipo informado
	 */
	public static List<Type> extractTypeArguments(Type javaType) {
		if (!(javaType instanceof ParameterizedType)) {
			return Collections.emptyList();
		}

		ParameterizedType parameterizedType = (ParameterizedType) javaType;
		List<Type> result = new ArrayList<Type>();

		for (Type t : parameterizedType.getActualTypeArguments()) {
			if (t instanceof Class || t instanceof ParameterizedType) {
				result.add(t);
			}
		}

		return Collections.unmodifiableList(result);
	}
	
	/**
	 * Recupera a lista dos atributos modificáveis de uma classe informada
	 * @return
	 */
	public static List<Field> getDeclaredFields(Class<?> javaClass) {
		List<Field> result = new ArrayList<Field>();

		while(!javaClass.equals(BaseEntity.class)){
			for (Field f : javaClass.getDeclaredFields()) {
				if (!Modifier.isFinal(f.getModifiers())) {
					f.setAccessible(true);
					result.add(f);
				}
			}
			
			javaClass = javaClass.getSuperclass();
		}

		return Collections.unmodifiableList(result);
	}
	
	/**
	 * Recebe uma lista de Strings e retorna todos os elementos da lista em uma unica String separada pelo <b>separator<b> 
	 * 
	 * @param list
	 * @param separator
	 * @return 
	 */
	public static String makeStringFromList(List<String> list, String separator){
		String retorno = list.toString();
		retorno = retorno.replace("[", "").replace("]", "");
		if(retorno.equals("")){
			return "";
		}
		
		if(!separator.equals(",")){
			return retorno.replace(",", separator);
		}
		
		return retorno;
	}
	
	public static void setPropertie(Object bean, String field, Object value){
		for(Field f: bean.getClass().getDeclaredFields()){
			if(f.getName().equalsIgnoreCase(field)){
				f.setAccessible(true);
				try {
					f.set(bean, value);
				} catch (IllegalArgumentException | IllegalAccessException e) {
					e.printStackTrace();
				}
			}
		}
	}

	public static <T> T firstNonNull(T... params)
	{
		if(params != null && params.length > 0) {
			for (T param : params) {
				if (param != null) {
					return param;
				}
			}
		}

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