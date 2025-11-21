package br.gov.ms.imasul.siriema.dao;

import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Alternative;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.PlanoMonitoramento;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.sgi.crud.dao.BaseDAO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Stateless
@LocalBean
@Alternative
public class PlanoMonitoramentoDAO extends BaseDAO {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 *
	 */
	public PlanoMonitoramentoDAO() {
		super();
	}
	
	/**
	 *
	 */
	public void deleteColetas(PlanoMonitoramento model) {
		em.createQuery("Delete from Coleta a "
						+ "Where a.planoMonitoramento = :planoMonitoramento")
			.setParameter("planoMonitoramento", model)
			.executeUpdate();
	}
	
	public void deleteColeta(PlanoMonitoramento model, Coleta coleta) {
		em.createQuery("Delete from Coleta a "
						+ "Where a = :coleta and a.planoMonitoramento = :planoMonitoramento")
			.setParameter("planoMonitoramento", model).setParameter("coleta", coleta)
			.executeUpdate();
	}
	
	public void deleteColetaByPonto(PlanoMonitoramento model, PontoMonitoramento pontoMonitoramento) {
		em.createQuery("Delete from Coleta a "
						+ "Where a.planoMonitoramento = :planoMonitoramento and a.pontoMonitoramento = :pontoMonitoramento")
			.setParameter("planoMonitoramento", model).setParameter("pontoMonitoramento", pontoMonitoramento)
			.executeUpdate();
	}
	
	public void saveDuplicate(PlanoMonitoramento planoMonitoramento) {
		if (em.contains(planoMonitoramento)) {
			em.detach(planoMonitoramento);
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<PlanoMonitoramento> findAll(Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException {
		try {
			
			String sql = "SELECT a1 FROM PlanoMonitoramento a1 ORDER BY ";
			
			/*
			 * ORDENANDO
			 */
			sort = filterArray(sort);
			if(sort != null && sort.length > 0){
				if(order != null){
					if(order.equals("DESCENDING")){
						sql += "a1." + sort[0] + " DESC";
					}else{
						sql += "a1." + sort[0] + " ASC";
					}
				}else{
					sql += "a1.nome ASC, a1.dataInicio DESC, a1.dataTermino DESC";
				}
			}else{
				sql += "a1.nome ASC, a1.dataInicio DESC, a1.dataTermino DESC";
			}
			
			Query query = em.createQuery(sql)
					.setMaxResults(maxPerPage)
					.setFirstResult(startingAt);

			return query.getResultList();
		} catch (PersistenceException e) {
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}
}
			