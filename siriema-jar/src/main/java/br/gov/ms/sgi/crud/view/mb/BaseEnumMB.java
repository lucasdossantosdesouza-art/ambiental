/**
 * 
 */
package br.gov.ms.sgi.crud.view.mb;

import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.util.HashMap;
import java.util.Map;

import javax.inject.Named;

import org.apache.log4j.Logger;

/**
 * @author Helton M. Leite
 *
 */
@Named
public class BaseEnumMB<E extends Enum<E>> implements Serializable {

	
	private static Logger logger = Logger.getLogger(BaseEnumMB.class);
	
//	private E model;
	
	private static final long serialVersionUID = 1L;

	private final Class<E> list;
	
	private final E[] enumConstArray;
	
	private final Map<String, E> map;

	public BaseEnumMB() {
		this.list = getModelClass();
		this.map = new HashMap<String, E>();
		try {
			enumConstArray = (E[]) list.getEnumConstants();
		} catch (Exception e) {
			// Ignore like six different reflection-related exceptions
			logger.error("Ocorreu um erro inesperado, na classe :"+getClass().getName(),e);
			throw new IllegalStateException(e);
		}
		for (E enumConst : enumConstArray) {
			map.put(enumConst.name(), enumConst);
		}
	}

    public E[] getList() {
    	return enumConstArray;
    }

	@SuppressWarnings("unchecked")
	public Class<E> getModelClass() {
		if (getClass().getGenericSuperclass() instanceof ParameterizedType) {
			Class<E> clazz = (Class<E>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
			return clazz;
		}
		return null;		
	}
	
	public Map<String, E> getMap(){
		return map;
	}
}
