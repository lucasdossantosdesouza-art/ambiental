package br.gov.ms.sgi.crud.dao.query;

public enum SortingType {
	ASCENDING("ASC"),
	DESCENDING("DESC"),
	UNSORTED("");

	private String expression;

	private SortingType(String expression) {
		this.expression = expression;
	}

	/**
	 * @return the expression
	 */
	public String expression() {
		return expression;
	}
	
	public static SortingType convert(String args){
		for (SortingType value: values()) {
			if(value.expression().equals(args)){
				return value;
			}
		}
		return null;
	}
}
