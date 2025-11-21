package br.gov.ms.imasul.siriema.dao;

import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Alternative;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.domain.SituacaoPlanoMonitoramento;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.ColetaImagem;
import br.gov.ms.sgi.crud.dao.BaseDAO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Stateless
@LocalBean
@Alternative
public class ColetaDAO extends BaseDAO {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getRootLogger();
	
	/**
	 *
	 */
	public ColetaDAO() {
		super();
	}
	
	/**
	 *
	 */
	public void deleteAmostras(Coleta model) {
		em.createQuery("Delete from Amostra a "
						+ "Where a.coleta = :coleta")
			.setParameter("coleta", model)
			.executeUpdate();
		
		flush();
	}
	
	/**
	 *
	 */
	public void deleteColetaParametroMonitoramentos(Coleta model) {
		em.createQuery("Delete from ColetaParametroMonitoramento a "
						+ "Where a.coleta = :coleta")
			.setParameter("coleta", model)
			.executeUpdate();
	}
	
	/**
	 *
	 */
	public void deleteColetaDemandas(Coleta model) {
		em.createQuery("Delete from ColetaDemanda a "
						+ "Where a.coleta = :coleta")
			.setParameter("coleta", model)
			.executeUpdate();
	}
	
	public void deleteColetaTecnicos(Coleta model) {
		em.createQuery("Delete from ColetaTecnico a "
						+ "Where a.coleta = :coleta")
			.setParameter("coleta", model)
			.executeUpdate();
	}
	
	/**
	 *
	 */
	public void deleteColetaImagem(ColetaImagem coletaImagem) {
		em.createQuery("DELETE FROM ColetaImagem a "
						+ "WHERE a = :coletaImagem")
			.setParameter("coletaImagem", coletaImagem)
			.executeUpdate();
	}
	
	/**
	 *
	 */
	public void deleteColetaImagems(Coleta model) {
		em.createQuery("DELETE FROM ColetaImagem a WHERE a.coleta = :coleta")
			.setParameter("coleta", model)
			.executeUpdate();
	}
	
	public Long getRowCountFindAllBySituacao(SituacaoPlanoMonitoramento situacao) throws SGIException{
		try {
			Query query = em.createQuery("SELECT count(a1) FROM Coleta a1 WHERE a1.planoMonitoramento.situacao = :situacaoAutorizado")
					.setParameter("situacaoAutorizado", situacao);
			return (Long) query.getSingleResult();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistencia.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<Coleta> findAllBySituacao(SituacaoPlanoMonitoramento situacao, Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException {
		try {
			
			String sql = "SELECT a1 FROM Coleta a1 WHERE a1.planoMonitoramento.situacao = :situacaoAutorizado ORDER BY ";
			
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
					sql += "a1.numero DESC";
				}
			}else{
				sql += "a1.numero DESC";
			}
			
			Query query = em.createQuery(sql)
					.setMaxResults(maxPerPage)
					.setFirstResult(startingAt)
					.setParameter("situacaoAutorizado", situacao);

			return query.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistencia.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}
}