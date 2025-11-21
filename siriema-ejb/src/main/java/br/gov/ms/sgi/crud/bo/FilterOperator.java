package br.gov.ms.sgi.crud.bo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import br.gov.ms.sgi.crud.entity.IBaseEntity;

public class FilterOperator {
	private String key;
	private Object value;
	private String keyParam;
	private Class<?> associationClass;
	private String associationField1;
	private String associationField2;
	private String searchField;
	private String searchFieldParam;
	private Class<?> classCastValue;
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public Object getValue() {
		return value;
	}

	public void setValue(Object value) {
		this.value = value;
	}


	private Operator operator;
	private Operator operatorAssociation;
	
	

	public Operator getOperator() {
		return operator;
	}

	public void setOperator(Operator operator) {
		this.operator = operator;
	}	
	
	public static List<FilterOperator> serialize(Map<String, Object> filters) throws ClassNotFoundException {
		List<FilterOperator> serializedFilters = new ArrayList<FilterOperator>();
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "" ) {
				
				String[] key = filter.getKey().split(":");
				
				Operator operator = Operator.EQUALS;
				String associationClass = null;
				String associationField1 = null;
				String associationField2 = null;
				String searchField = null;
				String classCastValue = null;
				Operator operatorAssociation = Operator.EQUALS;
				
				/* Chave */
				if (key.length > 1) {
					// se possuir virgula, o valor da direita eh o operador da query da associacao
					// nome:IN,LIKE:PessoaImovel:imovel:(PessoaFisica)pessoa.nome (deve buscar o pessoa.nome com LIKE nao com equals
			
					String[] keyAssociation = key[1].split(",");
					if (keyAssociation.length == 1)
						operator = Operator.valueOf(key[1]);
					if (keyAssociation.length == 2) {
						operator = Operator.valueOf(keyAssociation[0]);
						operatorAssociation = Operator.valueOf(keyAssociation[1]);
					}
				}
				/* Class da Associação */
				if (key.length > 2) {
					associationClass = key[2];
				}
				
				/* Campo da Associação */
				if (key.length > 3) {
					associationField1 = key[3];
				}
				
				/* Campo que irá buscar na associação */
				if (key.length > 4) {
					searchField = key[4];
					
					
					
					/* No caso pessoa.cpf, eu preciso informar se é PessoaFisica ou Juridica para Cast */
					if (searchField.startsWith("(")) {
						Matcher matcher = Pattern.compile("\\((.*?)\\)").matcher(searchField);
						matcher.find();
						classCastValue  = matcher.group(1).toString();
						searchField = searchField.replace(matcher.group(0), "");
					}
					String[] searchFields = searchField.split("\\."); 
					
					if (searchFields.length > 1) {
						searchField = searchFields[1];
						associationField2 = searchFields[0];
					}
				}
				
				Object wrappedValue = null;
				
				if (filter.getValue() instanceof IBaseEntity
						|| filter.getValue() instanceof Enum
							|| filter.getValue() instanceof ArrayList
								|| filter.getValue() instanceof Integer
									|| filter.getValue() instanceof Boolean) {
					wrappedValue = filter.getValue();
				} else {
					wrappedValue = operator.getWrap().replaceAll("\\$", String.valueOf(filter.getValue()));
					if (!operatorAssociation.equals(Operator.EQUALS)) {
						wrappedValue = operatorAssociation.getWrap().replaceAll("\\$", String.valueOf(filter.getValue()));
					}
				}
				
				
				FilterOperator filterOperator = new FilterOperator();
				filterOperator.setKey(key[0]);
				filterOperator.setValue(wrappedValue);
				filterOperator.setOperator(operator);
				filterOperator.setOperatorAssociation(operatorAssociation);
				filterOperator.setKeyParam(filterOperator.getKey().replace(".", ""));
				
				if (associationClass != null)
					filterOperator.setAssociationClass(Class.forName("br.gov.ms.imasul.siriema.entity."+associationClass));
				
				filterOperator.setAssociationField1(associationField1);
				filterOperator.setAssociationField2(associationField2);
				filterOperator.setSearchField(searchField);
				
				if (searchField != null)
					filterOperator.setSearchFieldParam(key[0]);
				
				if (classCastValue != null)
					filterOperator.setClassCastValue(Class.forName("br.gov.ms.imasul.siriema.entity."+classCastValue));
				
				serializedFilters.add(filterOperator);
			}	
		}
		return serializedFilters;
		
	}

	/*public Class<?> getParameterType(String associationClass) throws ClassNotFoundException {
		Class<?> clazz = (Class<?>) ((ParameterizedType)Class.forName("br.gov.ms.imasul.siriema.entity."+associationClass)
				.getGenericSuperclass()).getActualTypeArguments()[0];
		return clazz;
	}*/
	
	public String getKeyParam() {
		return keyParam;
	}

	public void setKeyParam(String keyParam) {
		this.keyParam = keyParam;
	}


	public Class<?> getAssociationClass() {
		return associationClass;
	}

	public void setAssociationClass(Class<?> associationClass) {
		this.associationClass = associationClass;
	}




	public String getSearchField() {
		return searchField;
	}

	public void setSearchField(String searchField) {
		this.searchField = searchField;
	}


	public String getSearchFieldParam() {
		return searchFieldParam;
	}

	public void setSearchFieldParam(String searchFieldParam) {
		this.searchFieldParam = searchFieldParam;
	}


	public Class<?> getClassCastValue() {
		return classCastValue;
	}

	public void setClassCastValue(Class<?> classCastValue) {
		this.classCastValue = classCastValue;
	}

	public String getAssociationField1() {
		return associationField1;
	}

	public void setAssociationField1(String associationField1) {
		this.associationField1 = associationField1;
	}


	public String getAssociationField2() {
		return associationField2;
	}

	public void setAssociationField2(String associationField2) {
		this.associationField2 = associationField2;
	}


	public Operator getOperatorAssociation() {
		return operatorAssociation;
	}

	public void setOperatorAssociation(Operator operatorAssociation) {
		this.operatorAssociation = operatorAssociation;
	}


	public enum Operator {
		EQUALS("=", "$"),
		LIKE("Like","%$%"),
		IN("IN", "$"),
		BETWEEN("BETWEEN", "$ AND $");
		
		private String simbol;
		private String wrap;
		
		private Operator(String simbol, String wrap) {
			this.simbol = simbol;
			this.wrap = wrap;
		}

		public String getSimbol() {
			return simbol;
		}

		public void setSimbol(String simbol) {
			this.simbol = simbol;
		}

		public String getWrap() {
			return wrap;
		}

		public void setWrap(String wrap) {
			this.wrap = wrap;
		}		
		
	}
	
	
	
}
