
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacao;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacaoMesesAno;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IConfiguracaoVazaoCaptacaoBO extends IBaseBO<ConfiguracaoVazaoCaptacao> {
	
	public List<ConfiguracaoVazaoCaptacaoMesesAno> getConfiguracaoVazaoCaptacaoMesesAnos(ConfiguracaoVazaoCaptacao model) throws SGIException;

	public void deleteConfiguracaoVazaoCaptacaoMesesAnos(
			ConfiguracaoVazaoCaptacao model) throws SGIException;

	public List<ConfiguracaoVazaoCaptacao> save(List<ConfiguracaoVazaoCaptacao> list);

	public List<ConfiguracaoVazaoCaptacao> deleteConfiguracaoVazaoCaptacaoMesesAnos(
			List<ConfiguracaoVazaoCaptacao> list) throws SGIException;
	
	public List<MesesAno> getMesesAno(ConfiguracaoVazaoCaptacao model) throws SGIException;
	
}
			