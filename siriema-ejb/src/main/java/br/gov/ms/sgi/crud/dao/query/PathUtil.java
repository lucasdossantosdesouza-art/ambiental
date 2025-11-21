package br.gov.ms.sgi.crud.dao.query;

import java.util.StringTokenizer;

import javax.persistence.criteria.Path;
import javax.persistence.criteria.Root;

import br.gov.ms.sgi.crud.entity.IBaseEntity;

public class PathUtil {

	private final static String PATH_DELIMITER = ".";

	public static <E extends IBaseEntity> Path<Object> get(Root<E> select, String field) {
		if (field.contains(PATH_DELIMITER)) {
			StringTokenizer token = new StringTokenizer(field, PATH_DELIMITER);
			Path<Object> path = select.get(token.nextToken());
			while (token.hasMoreTokens()) {
				path = path.get(token.nextToken());
			}
			return path;
		} else {
			return select.get(field);
		}
	}
}
