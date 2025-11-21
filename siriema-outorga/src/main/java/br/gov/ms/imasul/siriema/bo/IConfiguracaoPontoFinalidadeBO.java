
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IConfiguracaoPontoFinalidadeBO extends IBaseBO<ConfiguracaoPontoFinalidade> {
	
	public List<PontoFinalidadeDocumento> getPontoFinalidadeDocumentos(ConfiguracaoPontoFinalidade model) throws SGIException;

	public List<Documento> getDocumentos(ConfiguracaoPontoFinalidade model) throws SGIException;
	
	public ConfiguracaoPontoFinalidade save(ConfiguracaoPontoFinalidade model,
		List<PontoFinalidadeDocumento> pontoFinalidadeDocumentos) throws SGIException;
	
}
			