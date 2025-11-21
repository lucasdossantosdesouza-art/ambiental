package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Irrigacao;
import br.gov.ms.imasul.siriema.entity.IrrigacaoCultura;
import br.gov.ms.imasul.siriema.entity.IrrigacaoSistemasIrrigacao;
import br.gov.ms.imasul.siriema.entity.SistemaIrrigacao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IIrrigacaoBO extends IBaseBO<Irrigacao> {

	public List<IrrigacaoSistemasIrrigacao> getIrrigacaoSistemasIrrigacoes(
			Irrigacao model) throws SGIException;

	public List<SistemaIrrigacao> getSistemaIrrigacoes(Irrigacao model)
			throws SGIException;

	public Irrigacao save(Irrigacao model,
			List<IrrigacaoSistemasIrrigacao> irrigacaoSistemasIrrigacoes)
			throws SGIException;

	public List<IrrigacaoSistemasIrrigacao> setupSave(Irrigacao model,
			Map<SistemaIrrigacao, List<IrrigacaoCultura>> map)
			throws SGIException;

	public Irrigacao deleteIrrigacaoSistemasIrrigacoes(Irrigacao model)
			throws SGIException;
	
}