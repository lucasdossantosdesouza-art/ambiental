
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.OficioPendencia;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 */
@Default
@Stateless(name = "ProcessoAdministrativoPendenciaBO")
@Local(IProcessoAdministrativoPendenciaBO.class)
public class ProcessoAdministrativoPendenciaBO extends BaseBO<ProcessoAdministrativoPendencia> implements IProcessoAdministrativoPendenciaBO {
	
	@EJB IOficioPendenciaBO oficioPendenciaBO;
	@EJB IProcessoAdministrativoBO processoAdministrativoBO;

	@Override
	public List<ProcessoAdministrativoPendencia> findProcessoAdministrativoPendenciaByOficioPendencia(OficioPendencia oficioPendencia){
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("oficio", oficioPendencia);
		
		return dao.findAllByFilter(ProcessoAdministrativoPendencia.class, filters, new DefaultSorting(), new DefaultPaging());
	}
	
	@Override
	public List<ProcessoAdministrativoPendencia> findProcessoAdministrativoPendenciaByTecnico(PessoaFisica tecnico, 
			SituacaoPendencia situacaoPendencia){
		return dao.<ProcessoAdministrativoPendencia> runNamedQuery("ProcessoAdministrativoPendencia.findAllByTecnico")
				.setParam("tecnico", tecnico)
				.setParam("situacao", situacaoPendencia).getResultList();
	}
	
	@Override
	public ProcessoAdministrativoPendencia registrarPendenciaAnaliseTecnica(ProcessoAdministrativoPendencia pendencia, ProcessoAdministrativo processoAdministrativo, PessoaFisica responsavelCriacao) throws SGIException {
		
		try {
			
			if (processoAdministrativo == null || pendencia == null) {
				throw new SGIErrorException("Pelo menos um dos parâmetros passados é vazio.");
			}
			
			processoAdministrativoBO.verificaSePodeCriarPendenciasSegundoLimiteDeOficio(processoAdministrativo);
			
			if(pendencia.getOficio() == null){
				OficioPendencia oficioPendencia = processoAdministrativoBO.findOficioPendenciaAberto(processoAdministrativo);
				if (oficioPendencia == null) {
					oficioPendencia = oficioPendenciaBO.novoOficioPendenciaAnaliseSegundoLimiteOficio(processoAdministrativo, responsavelCriacao);
				}
				pendencia.setOficio(oficioPendencia);
			}
			
			if(pendencia.getTitulo() == null){
				pendencia.setTitulo("Pendência Analise Tecnica");
			}
			
			pendencia.setTipo(TipoPendenciaProcessoAdministrativo.ANALISE_TECNICA);
			pendencia.setProcessoAdministrativo(processoAdministrativo);
			pendencia.setResponsavelCriacao(responsavelCriacao);
			
			if(pendencia.getOrdem() == null){
				pendencia.setOrdem(oficioPendenciaBO.getOrdem(pendencia.getOficio()));
			}
		} catch (Exception e) {
			throw new SGIException(e.getCause().getCause().getMessage(), SGIException.Level.WARNING);
		}
		return super.saveWithoutFlush(pendencia);
	}
	
	@Override
	public List<ProcessoAdministrativoPendencia> findAllByProcessoAdministrativoAndSituacao(ProcessoAdministrativo processoAdministrativo, 
			SituacaoPendencia situacaoPendencia){
		return dao.<ProcessoAdministrativoPendencia> runNamedQuery("ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndSituacao")
				.setParam("processoAdministrativo", processoAdministrativo)
				.setParam("situacao", situacaoPendencia).getResultList();
	}

	@Override
	public List<ProcessoAdministrativoPendencia> findAllByProcessoAndSituacaoAndTipo(ProcessoAdministrativo processoAdministrativo,
																					 SituacaoPendencia situacaoPendencia,
																					 TipoPendenciaProcessoAdministrativo tipoPendencia){
		return dao.<ProcessoAdministrativoPendencia> runNamedQuery("ProcessoAdministrativoPendencia.findAllByProcessoAndSituacaoAndTipo")
				.setParam("processoAdministrativo", processoAdministrativo)
				.setParam("situacao", situacaoPendencia)
				.setParam("tipo",tipoPendencia).getResultList();
	}

	@Override
	public ProcessoAdministrativoPendencia findPendenciaDocumentalTCRAEByProcessoAdministrativo
			(ProcessoAdministrativo processoAdministrativo, TipoPendenciaProcessoAdministrativo tipoPendencia){
		return dao.<ProcessoAdministrativoPendencia> runNamedQuery("ProcessoAdministrativoPendencia." +
				"findPendenciaDocumentalTCRAEByProcessoAdministrativo")
				.setParam("processoAdministrativo", processoAdministrativo)
				.setParam("tipo", tipoPendencia)
				.setParam("situacao", SituacaoPendencia.ABERTA)
				.setFirstResult(0)
				.setMaxResults(1)
				.getSingleResult();
	}

	@Override
	public List<ProcessoAdministrativoPendencia> findPendenciaDocumentalTCRAEByProcessoAdministrativoList
			(ProcessoAdministrativo processoAdministrativo, TipoPendenciaProcessoAdministrativo tipoPendencia){
		return dao.<ProcessoAdministrativoPendencia> runNamedQuery("ProcessoAdministrativoPendencia." +
				"findPendenciaDocumentalTCRAEByProcessoAdministrativo")
				.setParam("processoAdministrativo", processoAdministrativo)
				.setParam("tipo", tipoPendencia)
				.setParam("situacao", SituacaoPendencia.ABERTA)
				.getResultList();
	}



	@Override
	public List<ProcessoAdministrativoPendencia> findAllByProcessoAdministrativoAndSituacaoAndIsNotDocumentalTcrae(ProcessoAdministrativo processoAdministrativo,
																							SituacaoPendencia situacaoPendencia,
																							TipoPendenciaProcessoAdministrativo tipo){
		return dao.<ProcessoAdministrativoPendencia> runNamedQuery("ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndSituacaoAndIsNotDocumentalTcrae")
				.setParam("processoAdministrativo", processoAdministrativo)
				.setParam("situacao", situacaoPendencia)
				.setParam("tipo", tipo).getResultList();
	}
}	