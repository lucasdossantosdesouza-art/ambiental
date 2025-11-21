package br.gov.ms.imasul.siriema.dao;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Alternative;
import javax.persistence.TypedQuery;

import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Matriz;
import br.gov.ms.imasul.siriema.entity.RecipienteAmostra;
import br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra;
import br.gov.ms.sgi.crud.dao.BaseDAO;

/**
 *
 */
@Stateless
@LocalBean
@Alternative
public class ColetaParametroMonitoramentoDAO extends BaseDAO {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 *
	 */
	public ColetaParametroMonitoramentoDAO() {
		super();
	}
	
	@SuppressWarnings("unchecked")
	public List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByParametrosMatriz(Coleta coleta, String parametrosId, Matriz matriz) {
		return em.createQuery("Select cpm from ColetaParametroMonitoramento cpm "
						+ "Where cpm.parametroMonitoramento.id IN ("+ parametrosId +") and cpm.coleta = :coleta and cpm.matriz = :matriz")
			.setParameter("coleta", coleta).setParameter("matriz", matriz).getResultList();
	}
	
	public List<ColetaParametroMonitoramento> findFilteredByColetaAndDeterminacaoLaboratorio(Coleta coleta,
			Matriz matriz, RecipienteAmostra recipienteAmostra, TipoPreservacaoAmostra tipoPreservacaoAmostra) {
		
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT cpm ");
		sql.append("FROM ColetaParametroMonitoramento cpm ");
		sql.append("WHERE ");
		
		List<String> criteria = new ArrayList<String>();
		criteria.add("cpm.coleta = :coleta");
		criteria.add("cpm.parametroMonitoramento.determinacaoValor = :determinacaoValor");
		if (matriz != null) {
			criteria.add("cpm.matriz = :matriz");			
		}
		if (recipienteAmostra != null) {
			criteria.add("EXISTS(SELECT t1.id FROM ParametroMonitoramentoRecipiente t1 WHERE t1.parametroMonitoramento = cpm.parametroMonitoramento "
							+ "AND t1.recipienteAmostra = :recipienteAmostra) ");
		}
		if (tipoPreservacaoAmostra != null) {
			criteria.add("EXISTS(SELECT t2.id FROM ParametroMonitoramentoTipoPreservacao t2 WHERE t2.parametroMonitoramento = cpm.parametroMonitoramento "
							+ "AND t2.tipoPreservacaoAmostra = :tipoPreservacaoAmostra) ");
		}
		
		for (int i = 0; i < criteria.size(); i++) {
			if (i > 0) { sql.append(" AND "); }
			sql.append(criteria.get(i));
		}
		
		sql.append(" ORDER BY cpm.parametroMonitoramento.nome ASC ");
		
		TypedQuery<ColetaParametroMonitoramento> query = em.createQuery(sql.toString(), ColetaParametroMonitoramento.class);
		query.setParameter("coleta", coleta);
		query.setParameter("determinacaoValor", DeterminacaoParametroMonitoramento.LABORATORIO);
		if (matriz != null) {
			query.setParameter("matriz", matriz);			
		}
		if (recipienteAmostra != null) {
			query.setParameter("recipienteAmostra", recipienteAmostra);
		}
		if (tipoPreservacaoAmostra != null) {
			query.setParameter("tipoPreservacaoAmostra", tipoPreservacaoAmostra);
		}
		
		return query.getResultList();
	}
	
	public void deleteColetaParametroMonitoramentoByColetaAndTipoParametroMonitoramento(Coleta coleta,
			DeterminacaoParametroMonitoramento determinacaoParametroMonitoramento) {
		
		@SuppressWarnings("unchecked")
		List<Integer> lista = em.createQuery("Select a1.id From ColetaParametroMonitoramento a1 Where a1.coleta = :coleta " +
			"and a1.parametroMonitoramento.determinacaoValor = :determinacaoValor")
			.setParameter("coleta", coleta)
			.setParameter("determinacaoValor", determinacaoParametroMonitoramento).getResultList();
		
		if(!lista.isEmpty()){
			em.createQuery("Delete from ColetaParametroMonitoramento c "
							+ "Where c.id in :lista")
				.setParameter("lista", lista)
				.executeUpdate();
		}
	}
}