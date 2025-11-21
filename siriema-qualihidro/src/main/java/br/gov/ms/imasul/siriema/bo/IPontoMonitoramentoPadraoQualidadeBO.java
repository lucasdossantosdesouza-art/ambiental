
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Matriz;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramentoPadraoQualidade;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IPontoMonitoramentoPadraoQualidadeBO extends IBaseBO<PontoMonitoramentoPadraoQualidade> {

	/**
	 * Método para recuperar a lista de ponto de monitoramento e padrao de qualidade por ponto de monitoramento
	 * @param pontoMonitoramento
	 * @return List<PontoMonitoramentoPadraoQualidade>
	 * @throws SGIException
	 */
	public List<PontoMonitoramentoPadraoQualidade> findAllByPontoMonitoramento(PontoMonitoramento pontoMonitoramento) throws SGIException;

	/**
	 * Método para recueprar o objeto PontoMonitoramentoPadraoQualidade por ponto de monitoramento e matriz 
	 * @param pontoMonitoramento
	 * @param matriz
	 * @return PontoMonitoramentoPadraoQualidade
	 * @throws SGIException
	 */
	public PontoMonitoramentoPadraoQualidade findByPontoMonitoramentoMatriz(PontoMonitoramento pontoMonitoramento, Matriz matriz) throws SGIException;
}
			