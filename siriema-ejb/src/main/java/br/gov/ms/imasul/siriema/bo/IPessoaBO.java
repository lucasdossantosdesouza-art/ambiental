/**
 *
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.EnumSet;
import java.util.List;

import br.gov.ms.imasul.siriema.domain.TipoRelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaAlteracaoCadastral;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.imasul.siriema.entity.PessoaEmpreendimento;
import br.gov.ms.imasul.siriema.entity.PessoaImovel;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.PessoaRamoAtividade;
import br.gov.ms.imasul.siriema.entity.RelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

/**
 * @author Helton M. Leite
 * @since 09/05/2012
 * @version 1.0
 */
public interface IPessoaBO extends IBaseBO<Pessoa> {

	public List<Pessoa> autoComplete(String numeroIdentificacao) throws Exception;

	List<PessoaImovel> getPessoaImoveis(Pessoa model) throws SGIException;

	void insertPessoaImoveis(Pessoa model, List<PessoaImovel> list) throws SGIException;

	void deletePessoaImoveis(Pessoa model) throws SGIException;

	List<PessoaEmpreendimento> getPessoaEmpreendimentos(Pessoa model) throws SGIException;

	void insertPessoaEmpreendimentos(Pessoa model, List<PessoaEmpreendimento> list) throws SGIException;

	void deletePessoaEmpreendimentos(Pessoa model) throws SGIException;

	List<PessoaRamoAtividade> getPessoaRamoAtividades(Pessoa model) throws SGIException;

	void insertPessoaRamoAtividades(Pessoa model, List<PessoaRamoAtividade> list) throws SGIException;

	void deletePessoaRamoAtividades(Pessoa model) throws SGIException;

	void sendMailGrf(String nome, String pessoaId) throws SGIInfoException;

	Pessoa save(Pessoa model,
		List<PessoaImovel> pessoaImoveis,
		List<PessoaEmpreendimento> pessoaEmpreendimentos,
		List<PessoaRamoAtividade> pessoaRamoAtividades) throws SGIException;
	
	/**
	 * Método para recuperar Pessoa por id do usuario
	 * @param usuario
	 * @return Pessoa
	 * @throws SGIException
	 */
	public Pessoa getPessoaByUsuarioID(Usuario usuario) throws SGIException;

	public Pessoa getPessoaByUsuario(Usuario usuario) throws SGIException;

	public List<PessoaAlteracaoCadastral> getPessoaAlteracaoCadastrais(Pessoa model)
			throws SGIException;

	public List<PessoaDocumento> getPessoaDocumentos(Pessoa model) throws SGIException;

	public List<Documento> getDocumentos(Pessoa model) throws SGIException;

	public List<RelacaoPessoa> getRelacaoPessoaByPessoaAndTipoProcurador(Pessoa model) throws SGIException;

	public List<RelacaoPessoa> getRelacaoPessoas(Pessoa model) throws SGIException;

	public void deleteParticipes(Pessoa procurador, Pessoa Requerente)
			throws SGIException;

	public Pessoa findByDocumento(String documento) throws SGIException;

	public List<Pessoa> getRepresentantes(Pessoa pessoa) throws SGIException;
	
	public List<Pessoa> getRepresentantesByTipoRelacao(Pessoa pessoa, TipoRelacaoPessoa tipoRelacaoPessoa) throws SGIException;

	public List<Pessoa> getRepresentantesByTiposRelacao(Pessoa pessoa, EnumSet<TipoRelacaoPessoa> tipoRelacaoPessoa) throws SGIException;

	public List<RelacaoPessoa> getRelacaoPessoaByPessoaAndTipoRelacao(Pessoa model, TipoRelacaoPessoa tipoRelacaoPessoa) throws SGIException;

	public List<RelacaoPessoa> getRelacaoPessoaByPessoaAndTiposRelacao(Pessoa model, EnumSet<TipoRelacaoPessoa> tipoRelacaoPessoa) throws SGIException;

	public List<Pessoa> getProcuradores(Pessoa model) throws SGIException;

	public List<PessoaDocumento> getDocumentosAtuais(Pessoa pessoa);

	public List<Imovel> getImoveis(Pessoa model) throws SGIException;

	public List<Pessoa> findAllPessoaByProcurador(Pessoa pessoa) throws SGIException;

	public List<RelacaoPessoa> getRelacaoPessoaByRepresentanteAndRepresentados(Pessoa pessoa,
			List<PessoaJuridica> pessoasJuridica) throws SGIException;

}
