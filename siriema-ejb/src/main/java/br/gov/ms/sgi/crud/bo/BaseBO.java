package br.gov.ms.sgi.crud.bo;

import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.FilterOperator.Operator;
import br.gov.ms.sgi.crud.dao.BaseDAO;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.dao.query.*;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.log4j.Logger;
import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.validation.*;
import java.lang.reflect.InvocationTargetException;
import java.util.*;

/**
 * @author lcmaia
 *
 * @param <E>
 */
@Default
@Stateless(name="BaseBO")
@Local(IBaseBO.class)
public class BaseBO<E extends IBaseEntity> implements IBaseBO<E> {

	protected static Logger logger = Logger.getRootLogger();
	
	@EJB protected IBaseDAO dao;
	
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.IBaseBO#findById(java.lang.Class, java.lang.Integer)
	 */
	@Override
	public E findById(Class<E> clazz, Integer id) throws SGIException {
		return dao.findById(clazz, id);

	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.IBaseBO#findAll(java.lang.Class)
	 */
	@Override
	public List<E> findAll(Class<E> clazz) throws SGIException {
		return dao.findAll(clazz);

	}


	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.IBaseBO#findAll(java.lang.Class, java.lang.String[])
	 */
	@Override
	public List<E> findAll(Class<E> clazz, String... order) throws SGIException {
		return dao.findAll(clazz, order);
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.IBaseBO#findAll(java.lang.Class, java.lang.Integer, java.lang.Integer, java.lang.String[])
	 */
	@Override
	public List<E> findAll(Class<E> clazz, Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException {
		return dao.findAll(clazz, startingAt, maxPerPage, order, sort);
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.IBaseBO#getRowCount(java.lang.Class)
	 */
	@Override
	public Long getRowCount(Class<E> clazz) throws SGIException {
		return dao.getRowCount(clazz);
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.IBaseBO#save(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Audited
	@Override
	public E save(E model) throws SGIException, ConstraintViolationException {
		// Processa a validação de constraints JSR303
		validateConstraints(model);

		E newModel = null;

		if (model.getId() == null) {
			newModel = dao.insert(model);
		} else {
			newModel = dao.update(model);
		}

		return newModel;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.IBaseBO#save(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Audited
	@Override
	public E saveWithoutFlush(E model) throws SGIException, ConstraintViolationException {
		// Processa a validação de constraints JSR303
		validateConstraints(model);

		E newModel = null;

		if (model.getId() == null) {
			newModel = dao.insertWithoutFlush(model);
		} else {
			newModel = dao.update(model);
		}

		return newModel;
	}

	@Override
	public <E extends IBaseEntity> List<E> saveAll(List<E> models) throws SGIException {
		for (E e : models) {
			if (e.getId() == null) {
				dao.insert(e);
			} else {
				dao.update(e);
			}
		}
		return models;
	}

	@Override
	public List<E> saveAllWithoutFlush(List<E> models) {
		List<E> newList = new ArrayList<>();

		for (E model : models) {
			// Processa a validação de constraints JSR303
			validateConstraints(model);

			E newModel = null;

			if (model.getId() == null) {
				newModel = dao.insertWithoutFlush(model);
			} else {
				newModel = dao.update(model);
			}
			newList.add(newModel);
		}

		return newList;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.IBaseBO#delete(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Audited
	@Override
	public void delete(E model) throws SGIException {
		dao.delete(model);
	}

	@Override
	public List<E> findFiltered(Class<E> clazz, Map<String, Object> filters) throws ClassNotFoundException {
		return findFiltered(clazz, filters, new DefaultSorting(), new DefaultPaging());
	}
	
	@Override
	public List<E> findFiltered(Class<E> clazz, Map<String, Object> filters, String... orderBy) throws ClassNotFoundException {
		return findFiltered(clazz, filters, new DefaultSorting(orderBy, SortingType.UNSORTED), new DefaultPaging());
	}

	@Deprecated
	@Override
	public List<E> findFiltered(Class<E> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
		return findFiltered(clazz, filters, new DefaultSorting(orderBy, SortingType.convert(order)), new DefaultPaging(startingAt, maxPerPage));
	}
	
	@Override
	public List<E> findFiltered(Class<E> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException {
		List<FilterOperator> filterOperators = FilterOperator.serialize(filters);

		String sql = "Select obj from " + clazz.getSimpleName() + " obj Where 1=1 ";
		try {
			sql += getSqlFiltered(filterOperators);

			if (!sorting.isEmpty()) {
				sql += " Order By ";
				sql += sorting.orderBy("obj");
			}

			TypedQuery<E> query = dao.createQuery(sql, clazz, paging);

			setParameterFiltered(query, filterOperators);

			return query.getResultList();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters, Class<E> clazz) throws ClassNotFoundException {
		try {
			List<FilterOperator> filterOperators = FilterOperator.serialize(filters);

			String sql = "Select count(obj) from " + clazz.getSimpleName() + " obj Where 1=1 ";
			sql += getSqlFiltered(filterOperators);
			
			Query query = dao.createQuery(sql);
			
			setParameterFiltered(query, filterOperators);
			
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}
	
	private String getSqlFiltered(List<FilterOperator> filterOperators) {
		int index = 0;
		String sql = "";
		for (FilterOperator obj : filterOperators) {
			if (obj.getValue() != null && obj.getValue() != "" ) {
				if (obj.getOperator().equals(Operator.IN)) {
					if (obj.getValue() instanceof ArrayList) {
						for(int i = 0; i < ((ArrayList<?>)obj.getValue()).size(); i++){
							sql += " And EXISTS (SELECT t" + i + "."+obj.getAssociationField1() +".id FROM "+ obj.getAssociationClass().toString() +" t" + i + " WHERE t" + i + "."+obj.getAssociationField1() +".id = obj.id AND t" + i + "."+obj.getSearchField()+" = :"+obj.getSearchFieldParam()+"" + i + ")";
						}
					} else {
						/* casos em que há herança */
						if (obj.getClassCastValue() != null) {
							sql += " And EXISTS (SELECT t"+index+"."+obj.getAssociationField1() +".id FROM "+ obj.getAssociationClass().getSimpleName() +" t"+index+", " + obj.getClassCastValue().getSimpleName() + " cc WHERE t"+index+"."+obj.getAssociationField1() +".id = obj.id AND cc.id = t"+index+"."+obj.getAssociationField2() +".id AND cc."+obj.getSearchField()+" " + obj.getOperatorAssociation().getSimbol() + " :"+obj.getSearchFieldParam()+")";
						}
						/* casos normais sem herança */
						else {
							sql += " And EXISTS (SELECT t"+index+"."+obj.getAssociationField1() +".id FROM "+ obj.getAssociationClass().getSimpleName() +" t"+index+" WHERE t"+index+"."+obj.getAssociationField1() +".id = obj.id AND t"+index+"."+obj.getSearchField()+" " + obj.getOperatorAssociation().getSimbol() + " :"+obj.getSearchFieldParam()+")";
						}

					}
				}
				else {
					sql += " And obj." + obj.getKey() + " " + obj.getOperator().getSimbol() + " :" + obj.getKeyParam();
				}
			}
			index++;
		}
		return sql;
	}

	private void setParameterFiltered(Query query, List<FilterOperator> filterOperators) {
		for (FilterOperator obj : filterOperators) {
			if (obj.getValue() != null && obj.getValue() != "" ) {
				query.setParameter(obj.getKeyParam(), obj.getValue());
			}
		}
	}

	/*
	 * (non-Javadoc)
	 *  Não suporta atributos do tipo java.util.Date
	 */
	@Override
	public void  resetAttrBean(Object bean, String... attr){
		for (int i = 0; i < attr.length; i++) {
			try {
				PropertyUtils.setProperty(bean, attr[i], null);
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				e.printStackTrace();
			} catch (NoSuchMethodException e) {
				e.printStackTrace();
			}	
		}
	}
	
	/**
	 * Processa a validação de constraints JSR303
	 */
	public boolean validateConstraints(E object) {
		ValidatorFactory vf = Validation.buildDefaultValidatorFactory();
		Validator validator = vf.getValidator();
		Set<ConstraintViolation<E>> constraintViolations = validator.validate(object);
		if (constraintViolations.size() > 0) {
			throw new ConstraintViolationException(new HashSet<ConstraintViolation<?>>(constraintViolations));
		}

		return true;
	}
	
	/**
	 * @param paramName	Nome do parâmetro utilizado na named query "Entidade.autocomplete"
	 * @param value	Valor do parâmetro utilizado na named query "Entidade.autocomplete"
	 * @return Lista de objetos resultantes da named query "Entidade.autocomplete"
	 */
	@Override
	public List<E> autocomplete(Class<E> clazz, String paramName, String value) {
		String namedQuery = clazz.getSimpleName()+".autocomplete";
		return dao.<E> runNamedQuery(namedQuery)
				.setParam(paramName, "%" + value + "%")
					.getResultList();
	}

	@Override
	public List<E> runNamedQuery(String namedQuery) throws SGIException {
			return dao.<E>runNamedQuery(namedQuery).getResultList();
	}
	
	   /**Esse metodo formata um numero para convenção informada nos parametros 
	    * Ex: Entrada numerica: 45
	    *     Saida  : AI000045/2016
	    * @author Udinei Silva
	    * @throws IllegalArgumentException Se sequencia é null.
	    * @param - sequencia - numero retornado pela sequece do BD a ser formatado
	    * @param - prefixo - prefixo a ser adicionado no inicio do numero
	    * @param - separador - caracter ou simbolo separador do Numero e do Ano ex: / , - , etc..
	    * @param - format - mascara especificadora do formato do numero  (parametros do metodo String.format( , ) da classe String())
	    * @param - str1 - caracter a ser substituido na string de sequencia
	    * @param - str2 - caracter substituto na string de sequencia 
	    * @return String - prefixo + numero (sequence) + separador + ano corrente
	    */
	   @Override
	   public  String formataSequence(Integer sequencia, String prefixo,String separador, String formato, String str1, String str2) throws SGIException {
		   String numFormatado = "";
		   String numero = "";
				
		   int anoCorrente = Calendar.getInstance().get(Calendar.YEAR);
		   numero = String.format(formato, sequencia).replace(str1, str2);
		   numFormatado = prefixo + numero + separador + anoCorrente;
									   
		   return numFormatado;
		}
	   
	   public void setDAO(BaseDAO dao){
		   this.dao = dao;
	   }
}