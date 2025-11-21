
package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.PadraoQualidade;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ValorReferenciaParametroMonitoramento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IValorReferenciaParametroMonitoramentoBO extends IBaseBO<ValorReferenciaParametroMonitoramento> {

	/**
	 * Método para recueprar o objeto ValorReferenciaParametroMonitoramento por parametro de monitoramento e matriz
	 * @param parametroMonitoramento
	 * @param matriz
	 * @return ValorReferenciaParametroMonitoramento
	 * @throws SGIException
	 */
	public ValorReferenciaParametroMonitoramento findByParametroMonitoramentoMatriz(ParametroMonitoramento parametroMonitoramento, PadraoQualidade padraoQualidade) throws SGIException;
}
			