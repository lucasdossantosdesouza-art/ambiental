package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.validation.ConstraintViolationException;

import br.gov.ms.imasul.siriema.entity.CondicionanteEspecificaAnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoCondicionanteEspecifica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface IProcessoOutorgaCondicionanteEspecificaBO extends IBaseBO<ProcessoAdministrativoCondicionanteEspecifica> {

	public List<ProcessoAdministrativoCondicionanteEspecifica> findByProcessoAdministrativo(
																			Outorga outorga, QuerySorting sorting, QueryPaging paging)
																			throws SGIException;

	public Long getRowCountByProcessoAdministrativo(Outorga outorga) throws SGIException;

	public ProcessoAdministrativoCondicionanteEspecifica saveCondicionante(
			Outorga outorga, ProcessoAdministrativoCondicionanteEspecifica model)
			throws SGIException, ConstraintViolationException;

	public CondicionanteEspecificaAnaliseTecnicaOutorga findCondicionanteAnaliseTecnicaByCondicionante(
			ProcessoAdministrativoCondicionanteEspecifica pace)
			throws SGIException;

	public void deleteCondicionante(ProcessoAdministrativoCondicionanteEspecifica model)
			throws SGIException;

}