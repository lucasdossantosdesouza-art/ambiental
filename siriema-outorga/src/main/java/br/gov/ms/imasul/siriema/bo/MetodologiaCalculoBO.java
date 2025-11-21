package br.gov.ms.imasul.siriema.bo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import br.gov.ms.imasul.siriema.domain.SituacaoMetodologiaCalculo;
import br.gov.ms.imasul.siriema.entity.MetodologiaCalculo;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "MetodologiaCalculoBO")
@Local(IMetodologiaCalculoBO.class)
public class MetodologiaCalculoBO extends BaseBO<MetodologiaCalculo> implements
		IMetodologiaCalculoBO {

	@Override
	public List<MetodologiaCalculo> findAllBySituacaoAtiva(
			QuerySorting sorting, QueryPaging paging) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("situacao", SituacaoMetodologiaCalculo.ATIVA);

		return dao.findAllByFilter(MetodologiaCalculo.class, filters,
				new DefaultSorting(), paging);
	}

	@Override
	public List<MetodologiaCalculo> findFiltered(
			Class<MetodologiaCalculo> clazz, Integer startingAt,
			Integer maxPerPage, Map<String, Object> filters, String order,
			String... orderBy) throws ClassNotFoundException {
		try {
			String sql = "SELECT obj FROM MetodologiaCalculo obj WHERE 1=1";

			/**
			 * Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */

			sql += getSqlFiltered(filters);

			sql += " ORDER BY obj.descricao DESC";

			TypedQuery<MetodologiaCalculo> query = dao.createQuery(sql,
					MetodologiaCalculo.class, new DefaultPaging(startingAt,
							maxPerPage));

			setParameterFiltered(filters, query);

			return query.getResultList();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}

	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<MetodologiaCalculo> clazz) throws ClassNotFoundException {

		try {
			String sql = "SELECT count(obj) FROM MetodologiaCalculo obj WHERE 1=1";

			sql += getSqlFiltered(filters);

			Query query = dao.createQuery(sql);

			setParameterFiltered(filters, query);

			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}

	private String getSqlFiltered(Map<String, Object> filters) {
		String sql = "";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {

				String attName = filter.getKey();
				String paramName = ":" + attName.replace(".", "");

				if (attName.equals("descricao")) {
					sql += " AND obj." + attName + " like " + paramName;
				} else if (attName.equals("situacao")) {
					sql += " AND obj." + attName + " IN " + paramName;
				} else {
					sql += " AND obj." + attName + " = " + paramName;
				}
			}
		}
		return sql;
	}

	private void setParameterFiltered(Map<String, Object> filters, Query query) {
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {

				String attName = filter.getKey();
				String paramName = attName.replace(".", "");
				Object value = filter.getValue();

				if (attName.equals("descricao")) {
					query.setParameter(paramName, "%" + value + "%");
				} else {
					query.setParameter(paramName, value);
				}
			}
		}
	}

	@Override
	public List<MetodologiaCalculo> findAllBySituacao(SituacaoMetodologiaCalculo situacao) {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("situacao", situacao);
		
		return dao.findAllByFilter(MetodologiaCalculo.class, filters, new DefaultSorting(), new DefaultPaging());
	}
}
