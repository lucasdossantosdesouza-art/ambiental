package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.TipoCondicionante;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

import javax.persistence.Query;
import java.util.EnumSet;
import java.util.List;

public class CondicionanteOutorgaPortariaRepository extends BaseNonEjbBO<CondicionantePortariaOutorga>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public List<CondicionantePortariaOutorga> getCondicionantesPortaria(
			PortariaOutorga portariaOutorga, EnumSet<TipoCondicionante> tipos) {
		Query query = dao.createQuery(
				"select cpo from CondicionantePortariaOutorga cpo where cpo.portariaOutorga =:portariaOutorga and cpo.tipoCondicionante IN :tipos order by cpo.ordem")
				.setParameter("portariaOutorga",portariaOutorga)
				.setParameter("tipos", tipos);
		List<CondicionantePortariaOutorga> listCondicionantePortariaOutorgas =  query.getResultList();
		
	
		return listCondicionantePortariaOutorgas;
	}

	@SuppressWarnings("unchecked")
	public List<TipoProcessoCondicionanteGeralOutorga> listaComTodasCondicionantesGerais(
			Outorga outorga) {
		Query query = dao.createQuery(
				"select tpcg from TipoProcessoCondicionanteGeralOutorga tpcg where tpcg.tipoProcessoOutorga=:tipoProcessoOutorga")
				.setParameter("tipoProcessoOutorga",
					outorga.getTipoProcesso());
		return query.getResultList();
	}

	@SuppressWarnings("unchecked")
	public List<ProcessoAdministrativoCondicionanteEspecifica> getCondicionantesEspecificas(
			Outorga outorga) {
		return dao.<ProcessoAdministrativoCondicionanteEspecifica> runNamedQuery("ProcessoAdministrativoCondicionanteEspecifica.findAllByProcesso")
				.setParam("processo",outorga)
				.getResultList();
	}
}
