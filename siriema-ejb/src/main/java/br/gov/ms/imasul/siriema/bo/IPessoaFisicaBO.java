package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.Grupo;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

/**
 * @author helton
 *
 */
public interface IPessoaFisicaBO extends IBaseBO<PessoaFisica> {

	public List<PessoaFisica> autoComplete(String numeroIdentificacao) throws SGIException, Exception;

	public PessoaFisica findByPassaporte(String passaporte) throws SGIException, Exception;
	
	public PessoaFisica save(PessoaFisica pessoaFisica) throws SGIException;
	public PessoaFisica findByIdFetchContatos(Integer id) throws SGIException ;
	public java.util.List<PessoaFisica> findByPassaporteLike(String partial) ;

		java.util.List<PessoaFisica> findByPassaporteAndData(String numero, java.util.Date data) ;
	
	public void sendMail(PessoaFisica pessoaFisica) throws SGIInfoException;
	
	public void reenviaSenha(PessoaFisica pessoaFisica) throws SGIInfoException;
	
	public PessoaFisica criarTecnico(PessoaFisica pessoaFisica, CentroInformacao centroInformacao, Grupo grupo, String matricula) 
			throws SGIErrorException, SGIInfoException, SGIWarnException;

	public PessoaFisica findByDocumento(String documento) throws SGIException, Exception;
	
	public PessoaFisica findByCPF(String cpf) throws SGIException;
	
	public List<PessoaFisica> findAllByTipo(TipoPessoa tipoPessoa, Integer startingAt,
			Integer maxPerPage) throws SGIException;

	public List<PessoaFisica> findAllByTipo(TipoPessoa tipoPessoa) throws SGIException;

	public Long countAllByTipo(TipoPessoa tipoPessoa) throws SGIException;

	public boolean validarCPF(PessoaFisica pessoa) throws SGIException;

	public PessoaFisica saveSemUsuario(PessoaFisica model) throws SGIException;
}
