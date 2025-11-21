/**
 * 
 */
package br.gov.ms.sgi.crud.view.util;

import java.util.Map;

/**
 * @author gcameschi
 *
 */
public class FiltersUtil {
	
	public static boolean isValid(Map<String, Object> filters) {
		
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "" ) {
				return true;
			}
		}
		
		return false;

	}

}
