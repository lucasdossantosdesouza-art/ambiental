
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
public interface IConfiguracaoOutorgaPontoBO extends IBaseBO<ConfiguracaoOutorgaPonto> {
	
	public List<OutorgaPontoDocumento> getOutorgaPontoDocumentos(ConfiguracaoOutorgaPonto model) throws SGIException;

	public List<Documento> getDocumentos(ConfiguracaoOutorgaPonto model) throws SGIException;
	
	public List<ConfiguracaoPontoFinalidade> getConfiguracaoPontoFinalidades(ConfiguracaoOutorgaPonto model) throws SGIException;

	public List<TipoFinalidadeUso> getTipoFinalidadeUsos(ConfiguracaoOutorgaPonto model) throws SGIException;
	
	public ConfiguracaoOutorgaPonto save(ConfiguracaoOutorgaPonto model,
		List<OutorgaPontoDocumento> outorgaPontoDocumentos,
		List<ConfiguracaoPontoFinalidade> configuracaoPontoFinalidades) throws SGIException;

	public void addTipoFinalidadeUsoInListConfiguracaoPontoFinalidade(
			ConfiguracaoOutorgaPonto model,
			List<TipoFinalidadeUso> tipoFinalidadeUsoDualList,
			List<ConfiguracaoPontoFinalidade> listConfiguracaoPontoFinalidade);

	public List<TipoFinalidadeUso> copyListTipoFinalidadeUsoFromConfiguracaoOutorgaPonto(
			ConfiguracaoOutorgaPonto configuracaoOutorgaPonto,
			List<ConfiguracaoPontoFinalidade> listConfiguracaoPontoFinalidade);

	public ConfiguracaoOutorgaPonto save(ConfiguracaoOutorgaPonto model,
			List<ConfiguracaoPontoFinalidade> configuracaoPontoFinalidades)
			throws SGIException;
	
}
			