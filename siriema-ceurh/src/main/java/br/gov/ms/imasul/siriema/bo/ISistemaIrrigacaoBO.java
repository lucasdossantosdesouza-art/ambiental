
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Cultura;
import br.gov.ms.imasul.siriema.entity.Irrigacao;
import br.gov.ms.imasul.siriema.entity.IrrigacaoCultura;
import br.gov.ms.imasul.siriema.entity.SistemaIrrigacao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ISistemaIrrigacaoBO extends IBaseBO<SistemaIrrigacao> {
	
	public List<IrrigacaoCultura> getIrrigacaoCulturas(SistemaIrrigacao model) throws SGIException;

	public List<Cultura> getCulturas(SistemaIrrigacao model) throws SGIException;
	
	public SistemaIrrigacao save(SistemaIrrigacao model,
		List<IrrigacaoCultura> irrigacaoCulturas) throws SGIException;

	public void delete(SistemaIrrigacao model, Irrigacao irrigacao)
			throws SGIException;

	public void deleteIrrigacaoSistemasIrrigacoes(SistemaIrrigacao model)
			throws SGIException;
	
}
			