/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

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
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author Helton M. Leite
 * @since 21/12/2012
 *
 */
public interface IColetaParametroMonitoramentoBO extends IBaseBO<ColetaParametroMonitoramento> {
	
	public List<ColetaParametroMonitoramento> findAllByColeta(Coleta coleta) throws SGIException;
	
	/**
	 * Método para recuperar as coletas parametros de monitoramento por coleta ou matriz ou recipienteAmostra ou tipoPreservacaoAmostra
	 * @param coleta
	 * @param matriz
	 * @param recipienteAmostra
	 * @param tipoPreservacaoAmostra
	 * @return List<ColetaParametroMonitoramento>
	 * @throws SGIException
	 */
	public List<ColetaParametroMonitoramento> findFilteredColetaParametroMonitoramento
		(Coleta coleta, Matriz matriz, RecipienteAmostra recipienteAmostra, TipoPreservacaoAmostra tipoPreservacaoAmostra) 
				throws SGIException;

	public List<ColetaParametroMonitoramento> findAllByColetaEdit(Coleta coleta);

	public List<ColetaParametroMonitoramento> findAllByAmostra(Amostra amostra) throws SGIException;
	
	public void deleteColetaParametroMonitoramentoByColetaAndTipoParametroMonitoramento(Coleta coleta,
			DeterminacaoParametroMonitoramento determinacaoParametroMonitoramento) throws SGIException;

	public ColetaParametroMonitoramento copy( ColetaParametroMonitoramento coletaParametroMonitoramento)
			throws SGIException;

	public List<ColetaParametroMonitoramento> findAllByParametroMonitoramentoAndPlanoMonitoramento(
			PlanoMonitoramento planoMonitoramento,
			ParametroMonitoramento parametroMonitoramento);

	public List<ColetaParametroMonitoramento> findAllByColetaComParametroContestadoAndSituacaoContestacao(Coleta coleta, SituacaoContestacaoColeta situacaoContestacaoColeta);

}
