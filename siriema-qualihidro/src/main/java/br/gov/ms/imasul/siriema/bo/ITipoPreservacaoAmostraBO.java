package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ITipoPreservacaoAmostraBO extends IBaseBO<TipoPreservacaoAmostra> {
	public List<TipoPreservacaoAmostra> findAllByParametroMonitoramento(ParametroMonitoramento model) throws SGIException;
}