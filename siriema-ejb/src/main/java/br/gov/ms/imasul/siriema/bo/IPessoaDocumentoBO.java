
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IPessoaDocumentoBO extends IBaseBO<PessoaDocumento> {
	
	public List<PessoaDocumento> findDocumentosPendentes(Pessoa pessoa);

	public List<Documento> findDocumentosAtuaisPreenchidosByPessoa(Pessoa pessoa)
			throws SGIException;

	public List<PessoaDocumento> findDocumentosPendentesByPessoa(Pessoa participe)
			throws SGIException;

	public List<PessoaDocumento> findAtuaisByPessoa(Pessoa pessoa) throws SGIException;

	public List<PessoaDocumento> getDocumentos(Pessoa pessoa);

	public Pessoa save(Pessoa model, List<PessoaDocumento> pessoaDocumentos)
			throws SGIException;

	public void deletePessoaDocumentos(Pessoa pessoa) throws SGIException;

	public List<PessoaDocumento> getDocumentosAtuais(Pessoa pessoa);

}
			