package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(ITipoPreservacaoAmostraBO.class)
@Stateless(name = "TipoPreservacaoAmostraBO")
public class TipoPreservacaoAmostraBO extends BaseBO<TipoPreservacaoAmostra> implements ITipoPreservacaoAmostraBO {
	
	@Override
	public List<TipoPreservacaoAmostra> findAllByParametroMonitoramento(ParametroMonitoramento model) throws SGIException {
		try {
			return dao.<TipoPreservacaoAmostra> runNamedQuery("TipoPreservacaoAmostra.findAllByParametroMonitoramento")
						.setParam("parametroMonitoramento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}	
}