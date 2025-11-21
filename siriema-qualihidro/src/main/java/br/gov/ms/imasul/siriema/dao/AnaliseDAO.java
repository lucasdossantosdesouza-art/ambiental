
package br.gov.ms.imasul.siriema.dao;

import java.util.EnumSet;
import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Alternative;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.domain.SituacaoAnalise;
import br.gov.ms.imasul.siriema.entity.Analise;
import br.gov.ms.sgi.crud.dao.BaseDAO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Stateless
@LocalBean
@Alternative
public class AnaliseDAO extends BaseDAO {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getRootLogger();
	
	/**
	 *
	 */
	public AnaliseDAO() {
		super();
	}
	
	/**
	 *
	 */
	public void deleteVariavelAnalises(Analise model) {
		em.createQuery("Delete from VariavelAnalise a "
						+ "Where a.analise = :analise")
			.setParameter("analise", model)
			.executeUpdate();
	}
	
	@SuppressWarnings("unchecked")
	public List<Analise> findAll(Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException {
		try {
			
			String sql = "SELECT a1 FROM Analise a1 ORDER BY ";
			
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
					sql += "a1.coletaParametroMonitoramento.amostra.numero DESC, a1.coletaParametroMonitoramento.parametroMonitoramento.nome ASC";
				}
			}else{
				sql += "a1.coletaParametroMonitoramento.amostra.numero DESC, a1.coletaParametroMonitoramento.parametroMonitoramento.nome ASC";
			}
			
			Query query = em.createQuery(sql)
					.setMaxResults(maxPerPage)
					.setFirstResult(startingAt);

			return query.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistencia.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}
	
	public List<Analise> findAllBySituacao(EnumSet<SituacaoAnalise> situacoes, int startingAt, int maxPerPage, String sortField, String sortOrder) {
		StringBuffer sql = new StringBuffer();
		sql.append("Select a From Analise a Where a.situacao IN :situacoes ");
		if(sortField != null && sortOrder != null){
			sql.append("Order By a."+sortField+" "+sortOrder);
		}else{
			sql.append("Order By a.coletaParametroMonitoramento.amostra.numero DESC, a.coletaParametroMonitoramento.parametroMonitoramento.nome ASC");
		}
		
		
		TypedQuery<Analise> query = em.createQuery(sql.toString(), Analise.class)
											.setFirstResult(startingAt)
											.setMaxResults(maxPerPage);
		
		query.setParameter("situacoes", situacoes);
		
		return query.getResultList();
	}
	
	public Long findAllBySituacaoCount(EnumSet<SituacaoAnalise> situacoes) {
		String sql = "Select count(a.id) From Analise a Where a.situacao IN :situacoes ";
		
		Query query = em.createQuery(sql);
		
		query.setParameter("situacoes", situacoes);
		
		return  (Long) query.getSingleResult();
	}
	
	
}