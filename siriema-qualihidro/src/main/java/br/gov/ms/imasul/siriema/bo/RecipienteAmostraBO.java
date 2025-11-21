package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.RecipienteAmostra;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IRecipienteAmostraBO.class)
@Stateless(name = "RecipienteAmostraBO")
public class RecipienteAmostraBO extends BaseBO<RecipienteAmostra> implements IRecipienteAmostraBO {

	@Override
	public List<RecipienteAmostra> findAllByParametroMonitoramento(ParametroMonitoramento model) throws SGIException {
		try {
			return dao.<RecipienteAmostra> runNamedQuery("RecipienteAmostra.findAllByParametroMonitoramento")
						.setParam("parametroMonitoramento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
}