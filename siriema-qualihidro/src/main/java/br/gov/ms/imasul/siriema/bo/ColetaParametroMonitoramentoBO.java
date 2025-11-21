/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.dao.ColetaParametroMonitoramentoDAO;
import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.domain.SituacaoContestacaoColeta;
import br.gov.ms.imasul.siriema.entity.Amostra;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Matriz;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.PlanoMonitoramento;
import br.gov.ms.imasul.siriema.entity.RecipienteAmostra;
import br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

/**
 * @author Helton M. Leite
 * @since 21/12/2012
 *
 */
@Local(IColetaParametroMonitoramentoBO.class)
@Stateless(name = "ColetaParametroMonitoramentoBO")
public class ColetaParametroMonitoramentoBO extends BaseBO<ColetaParametroMonitoramento> implements IColetaParametroMonitoramentoBO {
	
	@EJB ColetaParametroMonitoramentoDAO coletaParametroMonitoramentoDAO;
	@EJB IColetaBO coletaBO;

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IColetaParametroMonitoramentoBO#findAllByColeta(br.gov.ms.imasul.siriema.entity.Coleta)
	 */
	@Override
	public List<ColetaParametroMonitoramento> findAllByColeta(Coleta coleta) throws SGIException, SGIWarnException {
		try {
			if (coleta != null) {
				return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColetaParametroLaboratorio").
						setParam("coleta", coleta).setParam("determinacaoValor", DeterminacaoParametroMonitoramento.LABORATORIO).getResultList();
			} else {
				return dao.findAll(ColetaParametroMonitoramento.class);
			}
		} catch (Exception e) {
			throw new SGIErrorException("Falha na consulta de coleta parâmetro de monitoramento.");
		}
	}
	
	@Override
	public List<ColetaParametroMonitoramento> findAllByColetaEdit(Coleta coleta) throws SGIException, SGIWarnException {
		try {
			return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColetaParametroEdit").
						setParam("coleta", coleta).getResultList();
		} catch (Exception e) {
			throw new SGIErrorException("Falha na consulta de coleta parâmetro de monitoramento.");
		}
	}
	
	@Override
	public List<ColetaParametroMonitoramento> findAllByAmostra(Amostra amostra) throws SGIException {
		try {
			return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByAmostra").
						setParam("amostra", amostra).getResultList();
		} catch (Exception e) {
			throw new SGIErrorException("Falha na consulta de coleta parâmetro de monitoramento.");
		}
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IColetaParametroMonitoramentoBO#findFilteredColetaParametroMonitoramento(br.gov.ms.imasul.siriema.entity.Coleta, br.gov.ms.imasul.siriema.entity.Matriz, br.gov.ms.imasul.siriema.entity.RecipienteAmostra, br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra)
	 */
	@Override
	public List<ColetaParametroMonitoramento> findFilteredColetaParametroMonitoramento(
			Coleta coleta, Matriz matriz, RecipienteAmostra recipienteAmostra, TipoPreservacaoAmostra tipoPreservacaoAmostra)
					throws SGIException {
		if (coleta == null) {
			throw new SGIErrorException("Coleta - Obrigatório.");
		}
		
		try {
			List<ColetaParametroMonitoramento> coletaParametroMonitoramentos = coletaParametroMonitoramentoDAO.findFilteredByColetaAndDeterminacaoLaboratorio(coleta, matriz, recipienteAmostra, tipoPreservacaoAmostra);
			return coletaParametroMonitoramentos;
		} catch (SGIException e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível efetuar a consulta de parâmetros de monitoramento");
		}
	}
	
	/**
	 * 
	 */
	@Override
	public void deleteColetaParametroMonitoramentoByColetaAndTipoParametroMonitoramento(Coleta coleta,
			DeterminacaoParametroMonitoramento determinacaoParametroMonitoramento) throws SGIException {
		try {
			coletaParametroMonitoramentoDAO
				.deleteColetaParametroMonitoramentoByColetaAndTipoParametroMonitoramento(coleta, determinacaoParametroMonitoramento);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		coleta.getColetaParametroMonitoramentos().clear();
	}
	
	@Override
	public ColetaParametroMonitoramento copy (ColetaParametroMonitoramento coletaParametroMonitoramento) throws SGIException{
		ColetaParametroMonitoramento newColetaParametroMonitoramento = new ColetaParametroMonitoramento();
		newColetaParametroMonitoramento.setAmostra(coletaParametroMonitoramento.getAmostra());
		newColetaParametroMonitoramento.setColeta(coletaParametroMonitoramento.getColeta());
		newColetaParametroMonitoramento.setJustificativa(coletaParametroMonitoramento.getJustificativa());
		newColetaParametroMonitoramento.setMatriz(coletaParametroMonitoramento.getMatriz());
		newColetaParametroMonitoramento.setParametroMonitoramento(coletaParametroMonitoramento.getParametroMonitoramento());
		newColetaParametroMonitoramento.setResultado(coletaParametroMonitoramento.getResultado());
		newColetaParametroMonitoramento.setSituacao(coletaParametroMonitoramento.getSituacao());
		newColetaParametroMonitoramento.setValidarResultado(coletaParametroMonitoramento.getValidarResultado());
		newColetaParametroMonitoramento.setValor(coletaParametroMonitoramento.getValor());
		newColetaParametroMonitoramento.setValorReferencia(coletaParametroMonitoramento.getValorReferencia());
		newColetaParametroMonitoramento.setVisibleJustificativa(coletaParametroMonitoramento.getVisibleJustificativa());
		return newColetaParametroMonitoramento;
	}
	
	@Override
	public List<ColetaParametroMonitoramento> findAllByParametroMonitoramentoAndPlanoMonitoramento(
			PlanoMonitoramento planoMonitoramento,ParametroMonitoramento parametroMonitoramento) {
		try {
			return dao
					.<ColetaParametroMonitoramento> runNamedQuery(
							"ColetaParametroMonitoramento.findAllByParametroMonitoramentoAndPlanoMonitoramento")
					.setParam("parametroMonitoramento", parametroMonitoramento)
					.setParam("planoMonitoramento", planoMonitoramento)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public List<ColetaParametroMonitoramento> findAllByColetaComParametroContestadoAndSituacaoContestacao(Coleta coleta, SituacaoContestacaoColeta situacaoContestacaoColeta) {
		try {
			return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColetaComParametroContestadoAndSituacaoContestacao")
					.setParam("coleta", coleta)
					.setParam("situacaoContestacaoColeta", situacaoContestacaoColeta)
					.getResultList();

		} catch (Exception e) {
			throw new SGIErrorException("Não foi possível efetuar a consulta de parâmetros de monitoramento por coleta e situacao da contestação.");
		}
	}

}
