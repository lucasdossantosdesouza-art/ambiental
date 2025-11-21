/**
 *
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

/**
 * @author Helton M. Leite
 * @since 09/05/2012
 * @version 1.0
 */
public interface ITecnicoBO extends IBaseBO<PessoaFisica> {

	public PessoaFisica save(PessoaFisica pessoaFisica, List<PessoaRamoAtividade> pessoaRamoAtividades, TipoIdentificacaoPessoa tipoIdentificacaoPessoa) throws SGIException;

	public List<PessoaFisica> autoCompleteByNome(String nome) throws SGIException, Exception;
	
	public void sendMail(PessoaFisica pessoaFisica) throws SGIInfoException;

	public void reenviaSenha(PessoaFisica model) throws SGIInfoException;

	public void destituirTecnico(PessoaFisica model) throws SGIInfoException;

	public List<PessoaFisica> getAllByCentroInformacao(CentroInformacao ci);

	List<PessoaFisica> findAllTecnicosAtivos();
}
