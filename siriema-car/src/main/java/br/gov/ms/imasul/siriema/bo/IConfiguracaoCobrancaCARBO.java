
package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoCobrancaCAR;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IConfiguracaoCobrancaCARBO extends IBaseBO<ConfiguracaoCobrancaCAR> {

	public ConfiguracaoCobrancaCAR save(ConfiguracaoCobrancaCAR model) throws SGIException;

	public ConfiguracaoCobrancaCAR findByModulosFiscaisCAR(Double modulosFiscais) throws SGIException;

}
			