package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.BemApreendido;
import br.gov.ms.imasul.siriema.entity.DestinacaoBemApreendido;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IBemApreendidoBO extends IBaseBO<BemApreendido> {
	
	public List<DestinacaoBemApreendido> getDestinacaoBemApreendidos(BemApreendido model) throws SGIException;
		
	public BemApreendido save(BemApreendido model,
		List<DestinacaoBemApreendido> destinacaoBemApreendidos) throws SGIException;

	List<BemApreendido> findAll() throws SGIException;

	List<BemApreendido> validateDelete(BemApreendido model, List<BemApreendido> bensApreendidos) throws SGIErrorException;

	boolean validateSave(BemApreendido model, Double quantidade);
	
}
			