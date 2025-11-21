package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.Demanda;
import br.gov.ms.imasul.siriema.entity.DemandaCliente;
import br.gov.ms.imasul.siriema.entity.DemandaGrupoParametro;
import br.gov.ms.imasul.siriema.entity.GrupoParametro;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDemandaBO extends IBaseBO<Demanda> {

	List<DemandaGrupoParametro> getDemandaGrupoParametros(Demanda model) throws SGIException;

	List<DemandaCliente> getDemandaClientes(Demanda model) throws SGIException;
	
	Demanda save(Demanda model,
		List<GrupoParametro> list,
		List<DemandaCliente> demandaClientes,
		Coleta coletaPlanoMonitoramento) throws SGIException;

	List<Demanda> autoCompleteDemanda(String nome) throws SGIException,	Exception;

	List<Demanda> findFiltered(Class<Demanda> clazz, Map<String, Object> filters) throws SGIException;

	void validateAddCliente(DemandaCliente obj, List<DemandaCliente> clientes);

}