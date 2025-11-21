/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.validation.ConstraintViolationException;

import br.gov.ms.imasul.siriema.entity.CondicionanteEspecificaAnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoCondicionanteEspecifica;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIException;


/**
 * @author fcorrea
 *
 */
@Default
@Local(IProcessoOutorgaCondicionanteEspecificaBO.class)
@Stateless(name="ProcessoAdministrativoCondicionanteEspecificaBO")
public class ProcessoOutorgaCondicionanteEspecificaBO extends BaseBO<ProcessoAdministrativoCondicionanteEspecifica> implements IProcessoOutorgaCondicionanteEspecificaBO {
	
	@EJB IProcessoAdministrativoBO processoAdministrativoBO;
	
	@Override
	public List<ProcessoAdministrativoCondicionanteEspecifica> 
		findByProcessoAdministrativo(Outorga outorga, QuerySorting sorting, QueryPaging paging) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoAdministrativo", outorga);
				
		return dao.findAllByFilter(ProcessoAdministrativoCondicionanteEspecifica.class, filters, sorting, paging);
	}
	
	@Override
	public Long getRowCountByProcessoAdministrativo(Outorga outorga) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoAdministrativo", outorga);
		
		return dao.countAllByFilter(ProcessoAdministrativoCondicionanteEspecifica.class, filters);
	}
	
	@Override
	public ProcessoAdministrativoCondicionanteEspecifica saveCondicionante(Outorga outorga, ProcessoAdministrativoCondicionanteEspecifica model) throws SGIException, ConstraintViolationException {
		ProcessoAdministrativoCondicionanteEspecifica pace = processoAdministrativoBO.saveCondicionanteEspecifica(outorga, model);
		dao.flush();
		processoAdministrativoBO.getNumeroCondicionanteEspecifica(outorga);
		
		return pace;
	}
	
	

	@Override
	public void deleteCondicionante(ProcessoAdministrativoCondicionanteEspecifica model) throws SGIException {
		Outorga outorga = (Outorga) model.getProcessoAdministrativo();
		CondicionanteEspecificaAnaliseTecnicaOutorga especificaAnaliseTecnicaOutorga = findCondicionanteAnaliseTecnicaByCondicionante(model);
		if(especificaAnaliseTecnicaOutorga != null) {
			dao.delete(especificaAnaliseTecnicaOutorga);
		}
		dao.delete(model);
		dao.flush();
		processoAdministrativoBO.getNumeroCondicionanteEspecifica(outorga);
	}
	
	@Override
	public CondicionanteEspecificaAnaliseTecnicaOutorga findCondicionanteAnaliseTecnicaByCondicionante(ProcessoAdministrativoCondicionanteEspecifica pace) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoAdministrativoCondicionanteEspecifica", pace);
				
		return dao.findOneByFilter(CondicionanteEspecificaAnaliseTecnicaOutorga.class, filters);
	}

	@Override
	public List<ProcessoAdministrativoCondicionanteEspecifica> findFiltered(Class<ProcessoAdministrativoCondicionanteEspecifica> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {	
		try {
			String sql = "SELECT obj FROM ProcessoAdministrativoCondicionanteEspecifica obj WHERE 1=1";
			
			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			
			sql += getSqlFiltered(filters);

			sql += " ORDER BY obj.descricao ASC";
			
			TypedQuery<ProcessoAdministrativoCondicionanteEspecifica> query = dao.createQuery(sql, ProcessoAdministrativoCondicionanteEspecifica.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filters, query);

			return query.getResultList();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters, Class<ProcessoAdministrativoCondicionanteEspecifica> clazz) throws ClassNotFoundException {
		try {
			String sql = "SELECT count(obj) FROM ProcessoAdministrativoCondicionanteEspecifica obj WHERE 1=1";
			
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
				String paramName = ":"+attName.replace(".", "");
				
				if (attName.equals("descricao")) {
					sql += " AND obj."+attName+" like "+paramName;
				} else {
					sql += " AND obj."+attName+" = "+paramName;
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
}