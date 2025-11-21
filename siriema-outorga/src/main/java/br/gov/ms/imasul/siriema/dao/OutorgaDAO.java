package br.gov.ms.imasul.siriema.dao;

import java.util.Date;
import java.util.EnumSet;
import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Alternative;
import javax.persistence.PersistenceException;
import javax.persistence.TypedQuery;

import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.entity.OficioPendencia;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.sgi.crud.dao.BaseDAO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author Fcorrea
 * @since 29/04/2014
 * @version 1.0
 */

@Stateless
@LocalBean
@Alternative
public class OutorgaDAO extends BaseDAO {

	private static final long serialVersionUID = 1L;
	
	public OutorgaDAO() {
		super();
	}
	
	@SuppressWarnings("unchecked")
	public List<OficioPendencia> findOficiosOutorgaRecebidos(SituacaoOficioPendencia situacaoOficioPendencia){


		return em.createQuery("Select op From OficioPendencia op, Outorga o Where op.processoAdministrativo.id = o.id"
						+ " AND o.situacaoOutorga Not In :situacaoOutorga "
						+ " AND op.situacao = :situacao ")

				.setParameter("situacaoOutorga", EnumSet.of(SituacaoOutorga.CANCELADO, SituacaoOutorga.RETIFICADO, SituacaoOutorga.EXCLUIDO))
				.setParameter("situacao", situacaoOficioPendencia).getResultList();

	}
	
	public <E extends Object> TypedQuery<E> createObjectQuery(String sqlQuery, Class<E> clazz, QueryPaging paging) throws SGIException {
		try {
			return em.createQuery(sqlQuery, clazz)
						.setFirstResult(paging.getFirstResult())
						.setMaxResults(paging.getMaxResults());
		} catch (PersistenceException e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	public Outorga findByIdOutorga(Integer id){
		em.getEntityManagerFactory().getCache().evict(Outorga.class);
		return findById(Outorga.class, id);
	}
	
}
			