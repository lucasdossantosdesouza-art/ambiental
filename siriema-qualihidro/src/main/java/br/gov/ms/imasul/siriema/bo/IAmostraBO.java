package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Amostra;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Matriz;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.PlanoMonitoramento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAmostraBO extends IBaseBO<Amostra> {

	/**
	 * Método para efetuar os save de amostra associando aos parâmetros de monitoramento.
	 * @param amostra
	 * @param listaColetaParametroMonitoramento
	 * @return Amostra
	 * @throws SGIException
	 */
	public Amostra save(Amostra model) throws SGIException;

	void linkAmostraColetaParametroMonitoramento(Amostra amostra,
			List<ColetaParametroMonitoramento> listaColetaParametroMonitoramento)
			throws SGIException;

	void removeLinkAmostraColetaParametroMonitoramento(
			List<ColetaParametroMonitoramento> coletasParametroMonitoramento)
			throws SGIException;

	void deleteAmostrasByPlano(PlanoMonitoramento planoMonitoramento);

	void deleteAmostrasByColeta(Coleta coleta) throws SGIException;

	List<ColetaParametroMonitoramento> getAllColetasParamentroMonitoramentoByParametrosMatriz(
			Coleta coleta, List<ParametroMonitoramento> parametrosMonitoramento, Matriz matriz)
			throws SGIException;
	
	public List<Amostra> getAllByPlanoMonitoramento(PlanoMonitoramento planoMonitoramento) throws SGIException;

	public void validateListColetaParametroMonitoramentoSelected(
			Amostra model,
			List<ColetaParametroMonitoramento> coletaParametroMonitoramentoTargetList);

	public Amostra copy(Amostra amostra) throws Exception;

	public Amostra saveSemSetarOrdem(Amostra model) throws SGIException;

}
			