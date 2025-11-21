package br.gov.ms.imasul.siriema.bo;

import java.util.EnumSet;
import java.util.List;

import br.gov.ms.imasul.siriema.domain.TipoRelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.NaturezaJuridica;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.PessoaRamoAtividade;
import br.gov.ms.imasul.siriema.entity.RelacaoPessoa;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

/**
 * @author lcmaia
 */
public interface IPessoaJuridicaBO extends IBaseBO<PessoaJuridica> {

	public List<PessoaJuridica> autoComplete(String numeroIdentificacao) throws SGIException, Exception;

	public void validateAddRelacaoPessoa(RelacaoPessoa variavel, List<RelacaoPessoa> list) throws SGIException;

	public List<RelacaoPessoa> getRelacaoPessoas(Pessoa model) throws SGIException;

	public void sendMail(PessoaJuridica model) throws SGIInfoException;

	public void reenviaSenha(PessoaJuridica model) throws SGIInfoException;

	public PessoaJuridica findByDocumento(String documento) throws SGIException, Exception;

	public List<Pessoa> getRepresentantesLegais(Pessoa pessoa) throws SGIException;

	public PessoaJuridica save(PessoaJuridica model,
			List<PessoaRamoAtividade> pessoaRamoAtividades,
			List<RelacaoPessoa> relacaoPessoas, List<Pessoa> antigosRepresentantes) throws SGIException;

	public List<RelacaoPessoa> getRelacaoPessoasByTipo(Pessoa model,
			EnumSet<TipoRelacaoPessoa> tipoRelacaoPessoaSet)
			throws SGIException;

	public NaturezaJuridica findNaturezaJuridicaBySigla(String sigla);

	public List<PessoaJuridica> findByRepresentanteAndNaturezaJuridica(Pessoa pessoa);

	PessoaJuridica save(PessoaJuridica model, List<RelacaoPessoa> relacaoPessoas, List<Pessoa> antigosRepresentantes) throws SGIException;

}
