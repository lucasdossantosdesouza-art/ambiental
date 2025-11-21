/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.domain.FormaCaptacao;
import br.gov.ms.imasul.siriema.entity.LimiteVazaoAcumulacao;
import br.gov.ms.imasul.siriema.entity.LimiteVazaoAcumulacaoFormaCaptacao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author helton
 *
 */
public interface ILimiteVazaoAcumulacaoBO extends IBaseBO<LimiteVazaoAcumulacao> {

	public void validacaoTipoCaptacaoSubterranea(LimiteVazaoAcumulacao model) throws SGIException;
	public void validacaoTipoCaptacaoSuperficial(LimiteVazaoAcumulacao model) throws SGIException;
	
	public void validacaoTipoLancamento(LimiteVazaoAcumulacao model) throws SGIException;
	
	public void validacaoTipoBarramento(LimiteVazaoAcumulacao model) throws SGIException;
	
	public List<LimiteVazaoAcumulacaoFormaCaptacao> getLimiteVazaoAcumulacaoFormaCaptacoes(LimiteVazaoAcumulacao model) throws SGIException;

	public List<FormaCaptacao> getFormaCaptacoes(LimiteVazaoAcumulacao model) throws SGIException;
	
	public LimiteVazaoAcumulacao save(LimiteVazaoAcumulacao model, List<LimiteVazaoAcumulacaoFormaCaptacao> formasCaptacao) throws SGIException;
}