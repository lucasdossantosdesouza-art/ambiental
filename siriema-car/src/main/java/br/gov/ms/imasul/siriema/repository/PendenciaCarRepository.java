package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.persistence.Query;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PendenciaCarRepository extends BaseNonEjbBO<ProcessoAdministrativoPendencia> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public List<ProcessoAdministrativoPendencia> buscaPendenciaMovimentacao(MovimentacaoCompensacao movimentacaoCompensacao, CAR carPendente){

		Query query = dao.createNamedQuery("ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndTipoAndSituacao")
				.setParameter("processoAdministrativo",	carPendente)
				.setParameter("tipo", movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getTipoPendencia())
				.setParameter("situacao", SituacaoPendencia.ABERTA);
		try {
			return query.getResultList();
		}catch (Exception e){
			throw e;
		}
	}
	
	public List<ProcessoAdministrativoPendencia> getPendenciasAbertasByTipo(CAR model,
			EnumSet<TipoPendenciaProcessoAdministrativo> tipos) {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("situacao", SituacaoPendencia.ABERTA);
			filters.put("processoAdministrativo", model);
			filters.put("tipo", tipos);
			return dao.findAllByFilter(ProcessoAdministrativoPendencia.class, filters, new DefaultSorting(), new DefaultPaging());
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCar(CAR model) throws SGIException {
		try {
			return dao.createNamedQuery("AlternativaCompensacaoCar.findAllByCAR")
					.setParameter("cAR", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<ProcessoAdministrativoPendencia> findAllByProcessoAndSituacaoAndTipo(ProcessoAdministrativo processoAdministrativo,
																					 SituacaoPendencia situacaoPendencia,
																					 TipoPendenciaProcessoAdministrativo tipoPendencia) throws SGIException{
		try {
			return dao.<ProcessoAdministrativoPendencia> runNamedQuery("ProcessoAdministrativoPendencia.findAllByProcessoAndSituacaoAndTipo")
					.setParam("processoAdministrativo", processoAdministrativo)
					.setParam("situacao", situacaoPendencia)
					.setParam("tipo",tipoPendencia).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
