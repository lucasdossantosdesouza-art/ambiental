
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.validation.ConstraintViolationException;

import br.gov.ms.imasul.siriema.entity.PessoaAlteracaoCadastral;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;


/**
 *
 */
@Local
public interface IPessoaAlteracaoCadastralBO extends IBaseBO<PessoaAlteracaoCadastral> {
	
	public List<PessoaDocumento> getPessoaDocumentos(PessoaAlteracaoCadastral model) throws SGIException;

	public PessoaAlteracaoCadastral save(PessoaAlteracaoCadastral model,
		List<PessoaDocumento> pessoaDocumentos) throws SGIException;

	public PessoaAlteracaoCadastral save(PessoaAlteracaoCadastral model, List<PessoaDocumento> pessoaDocumentos,
			String nomeAtual) throws SGIException,
			ConstraintViolationException;

	public void alteraObservacaoLicenca(
			PessoaAlteracaoCadastral pessoaAlteracaoCadastral);

	public void darCienciaAosProcessos(PessoaAlteracaoCadastral model);

	public Integer findLastId(PessoaAlteracaoCadastral model);
	
}
			