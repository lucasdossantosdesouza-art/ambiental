package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.PadraoQualidade;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ValorReferenciaParametroMonitoramento;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IValorReferenciaParametroMonitoramentoBO.class)
@Stateless(name = "ValorReferenciaParametroMonitoramentoBO")
public class ValorReferenciaParametroMonitoramentoBO extends BaseBO<ValorReferenciaParametroMonitoramento> implements IValorReferenciaParametroMonitoramentoBO {

	@Override
	public ValorReferenciaParametroMonitoramento findByParametroMonitoramentoMatriz(
			ParametroMonitoramento parametroMonitoramento, PadraoQualidade padraoQualidade)
			throws SGIException {
		try {
			return dao.<ValorReferenciaParametroMonitoramento> runNamedQuery("ValorReferenciaParametroMonitoramento.findByParametroMonitoramentoMatriz")
						.setParam("parametroMonitoramento", parametroMonitoramento).setParam("padraoQualidade", padraoQualidade).getSingleResult();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
}