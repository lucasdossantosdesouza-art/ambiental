
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IGrupoPontoOutorgaBO extends IBaseBO<GrupoPontoOutorga> {
	
	public List<ItemPontoOutorga> getItemPontoOutorgas(GrupoPontoOutorga model) throws SGIException;

	public List<TipoPontoInterferencia> getTipoPontoInterferencias(GrupoPontoOutorga model) throws SGIException;
	
	public GrupoPontoOutorga save(GrupoPontoOutorga model,
		List<ItemPontoOutorga> itemPontoOutorgas) throws SGIException;
	
}
			