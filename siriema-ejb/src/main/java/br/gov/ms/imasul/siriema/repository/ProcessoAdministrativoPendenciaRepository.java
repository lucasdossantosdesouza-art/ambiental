package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

import javax.persistence.Query;
import java.util.List;

public class ProcessoAdministrativoPendenciaRepository extends BaseNonEjbBO<ProcessoAdministrativoPendencia> {


	@SuppressWarnings("unchecked")
	public List<ProcessoAdministrativoPendencia> getPendenciaByProcessoAdministrativoAndTipo(
			ProcessoAdministrativo processo,
			TipoPendenciaProcessoAdministrativo tipo) {

		Query query = dao
				.createNamedQuery("ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndTipoAndSituacao")
				.setParameter("processoAdministrativo", processo)
				.setParameter("tipo", tipo)
				.setParameter("situacao", SituacaoPendencia.ABERTA);

		try {
			return (List<ProcessoAdministrativoPendencia>) query.getResultList();
		} catch (Exception e) {
			throw e;
		}
	}
}
