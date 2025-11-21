package br.gov.ms.imasul.siriema.gis.rio.repository;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoDisponibilidadeHidrica;
import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.repository.BaseRepository;

public class CalculoDispHidricaRepository extends BaseRepository {

	private static final long serialVersionUID = 1L;
	
	public MemoriaCalculoDisponibilidadeHidrica findMemoriaCalculoByDeclaracaoUsoToCalculoAjusante(CalculoDisHidricaDTO disHidricaDTO) {
		ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso = null;
		MemoriaCalculoDisponibilidadeHidrica memoriaCalculoDisponibilidadeHidrica = null;
	
		try {
			processoOutorgaDeclaracaoUso = findProcessoOutorgaDeclaracaoUsoByDeclaracao(
					disHidricaDTO.getEmSiriema(),
					disHidricaDTO.getDeclaracaoAnalisada(),
					disHidricaDTO.getNumerosDeclaracaoesDoProcesso());
			
			if(processoOutorgaDeclaracaoUso != null){
				memoriaCalculoDisponibilidadeHidrica = processoOutorgaDeclaracaoUso.getMemoriaCalculoDisponibilidadeHidrica();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro ao tentar buscar a Memoria de "
					+ "Calculo da Disponibilidade Hidrica. Entre em contato com o nosso suporte.");
		}
		
		return memoriaCalculoDisponibilidadeHidrica;
	}

	public ProcessoOutorgaDeclaracaoUso findProcessoOutorgaDeclaracaoUsoByDeclaracao(EntityManager em, DeclaracaoUso declaracaoUso, List<String> declaracoesDoProcesso	) {
		ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso;
		String sql = "Select a1 From ProcessoOutorgaDeclaracaoUso a1 "
				+ " Where a1.processoOutorga.referencia Is NULL "
				+ " And a1.declaracaoUso = :declaracaoUso And (a1.processoOutorga.situacaoOutorga in :situacoes ";
		
		if(declaracoesDoProcesso.isEmpty()) {
			sql += "And a1.memoriaCalculoDisponibilidadeHidrica Is Not NULL)";
		} else {
			sql += "Or (a1.declaracaoUso.numero in :numeros And a1.memoriaCalculoDisponibilidadeHidrica Is Not NULL))";
		}
		
		Query query =  em.createQuery(sql)
			.setParameter("declaracaoUso", declaracaoUso)
			.setParameter("situacoes", EnumSet.of(SituacaoOutorga.DEFERIDO));
		
		if(!declaracoesDoProcesso.isEmpty()) {
			query.setParameter("numeros", declaracoesDoProcesso);
		}

		try {
			processoOutorgaDeclaracaoUso = (ProcessoOutorgaDeclaracaoUso) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}catch (NonUniqueResultException e) {
			processoOutorgaDeclaracaoUso = (ProcessoOutorgaDeclaracaoUso) query.getResultList().get(0);
		}
		return processoOutorgaDeclaracaoUso;
	}
	
	public ProcessoOutorgaDeclaracaoUso findProcessoOutorgaDeclaracaoUsoByDeclaracaoAndSituacaoProcesso(EntityManager em, SituacaoOutorga situacao, DeclaracaoUso declaracaoUso) {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("processoOutorga.situacaoOutorga", situacao);
			filters.put("declaracaoUso", declaracaoUso);
			return findOneByFilter(em,ProcessoOutorgaDeclaracaoUso.class, filters);
		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao tentar buscar o "
					+ "Processo de Outorga. Entre em contato com o nosso suporte.");
		}
	}
	
	public MemoriaCalculoDisponibilidadeHidrica findMemoriaCalculoByDeclaracaoUso(EntityManager em, DeclaracaoUso durh) throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("declaracaoUso", durh);
			filters.put("processoOutorga.situacaoOutorga", EnumSet.of(SituacaoOutorga.DEFERIDO, SituacaoOutorga.CRIADO));
			return findOneByFilter(em, ProcessoOutorgaDeclaracaoUso.class, filters).getMemoriaCalculoDisponibilidadeHidrica();
		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao tentar buscar a Memoria de "
					+ "Calculo da Disponibilidade Hidrica. Entre em contato com o nosso suporte.");
		}
	}

	public ProcessoOutorgaDeclaracaoUso findMemoriaProcessoOutorgaDeclaracaoUsoByCalculoAndDeclaracaoUso(EntityManager em, DeclaracaoUso durh) throws SGIException {
		ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso;
		String sql = "SELECT po from DeclaracaoUso du " +
				"inner join ProcessoOutorgaDeclaracaoUso po on du = po.declaracaoUso " +
				"inner join MemoriaCalculoDisponibilidadeHidrica mc " +
				"on po.memoriaCalculoDisponibilidadeHidrica = mc where du = :declaracaouso";

		Query query =  em.createQuery(sql)
				.setParameter("declaracaouso", durh);

		try {
			processoOutorgaDeclaracaoUso = (ProcessoOutorgaDeclaracaoUso) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}catch (NonUniqueResultException e) {
			processoOutorgaDeclaracaoUso = (ProcessoOutorgaDeclaracaoUso) query.getResultList().get(0);
		}
		return processoOutorgaDeclaracaoUso;
	}
}
