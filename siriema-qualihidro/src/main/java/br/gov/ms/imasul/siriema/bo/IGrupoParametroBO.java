package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.GrupoParametro;
import br.gov.ms.imasul.siriema.entity.GrupoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IGrupoParametroBO extends IBaseBO<GrupoParametro> {

	public List<ParametroMonitoramento> getParametroMonitoramentos(
			GrupoParametro model) throws SGIException;

	GrupoParametro save(GrupoParametro model, List<ParametroMonitoramento> list)
			throws SGIException;

	List<GrupoParametro> findFiltered(Class<GrupoParametro> clazz,
			Map<String, Object> filters);

	public List<GrupoParametroMonitoramento> getGrupoParametroMonitoramentos(
			GrupoParametro model) throws SGIException;

}
