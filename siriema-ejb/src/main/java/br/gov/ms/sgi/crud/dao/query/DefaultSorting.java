package br.gov.ms.sgi.crud.dao.query;

import java.util.ArrayList;

import org.apache.commons.lang.StringUtils;

public class DefaultSorting implements QuerySorting {

	private ArrayList<String> fields = new ArrayList<String>();
	
	public DefaultSorting() {
	}

	public DefaultSorting(String[] fields, SortingType type) {
		for (String field : fields) {
			this.sort(field, type.name());
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QuerySorting#asc(java.lang.String)
	 */
	@Override
	public QuerySorting asc(String field) {
		fields.add(field + " " + SortingType.ASCENDING.expression());
		return this;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QuerySorting#desc(java.lang.String)
	 */
	@Override
	public QuerySorting desc(String field) {
		fields.add(field + " " + SortingType.DESCENDING.expression());
		return this;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QuerySorting#sort(java.lang.String,java.lang.String)
	 */
	@Override
	public QuerySorting sort(String field, String type) {
		switch (SortingType.valueOf(type)) {
		case ASCENDING:
			asc(field);
			break;
			
		case DESCENDING:
			desc(field);
			break;

		default:
			break;
		}

		return this;
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QuerySorting#getAscending()
	 */
	@Override
	public String[] getAscending() {
		ArrayList<String> ascending = new ArrayList<String>();
		for (int i = 0; i < fields.size(); i++) {
			if (fields.get(i).contains(SortingType.ASCENDING.expression())) {
				ascending.add(fields.get(i)
								.replace(SortingType.ASCENDING.expression(), "")
								.trim());
			}
		}
		return ascending.toArray(new String[ascending.size()]);
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QuerySorting#getDescending()
	 */
	@Override
	public String[] getDescending() {
		ArrayList<String> descending = new ArrayList<String>();
		for (int i = 0; i < fields.size(); i++) {
			if (fields.get(i).contains(SortingType.DESCENDING.expression())) {
				descending.add(fields.get(i)
								.replace(SortingType.DESCENDING.expression(), "")
								.trim());
			}
		}
		return descending.toArray(new String[descending.size()]);
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.dao.query.QuerySorting#orderBy(java.lang.String)
	 */
	@Override
	public String orderBy(String prefix) {
		ArrayList<String> orderBy = new ArrayList<String>(fields);
		for (int i = 0; i < orderBy.size(); i++) {
			orderBy.set(i, prefix + "." + orderBy.get(i));
		}
		return StringUtils.join(orderBy, ",");
	}
	
	@Override
	public Boolean isEmpty() {
		return this.fields.isEmpty();
	}

}
