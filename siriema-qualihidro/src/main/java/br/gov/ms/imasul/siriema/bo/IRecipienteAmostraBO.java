package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.RecipienteAmostra;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IRecipienteAmostraBO extends IBaseBO<RecipienteAmostra> {
	public List<RecipienteAmostra> findAllByParametroMonitoramento(ParametroMonitoramento model) throws SGIException;
}