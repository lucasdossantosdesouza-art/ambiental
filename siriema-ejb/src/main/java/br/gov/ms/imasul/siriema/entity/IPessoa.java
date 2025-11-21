package br.gov.ms.imasul.siriema.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import br.gov.ms.imasul.siriema.domain.SituacaoPessoa;
import br.gov.ms.imasul.siriema.domain.SituacaoRegimeEspecial;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;

public interface IPessoa extends Serializable{

	/**
	 * @return the pkPessoa
	 */
	public abstract Integer getPkPessoa();

	/**
	 * @param pkPessoa
	 *            the pkPessoa to set
	 */
	public abstract void setPkPessoa(Integer pkPessoa);

	/**
	 * @return the user
	 */
	public abstract Usuario getUser();

	/**
	 * @param user the user to set
	 */
	public abstract void setUser(Usuario user);

	/**
	 * @return the status
	 */
	public abstract SituacaoPessoa getStatus();

	/**
	 * @param status the status to set
	 */
	public abstract void setStatus(SituacaoPessoa status);

	/**
	 * @return the tipo
	 */
	public abstract TipoPessoa getTipo();

	/**
	 * @param tipo the tipo to set
	 */
	public abstract void setTipo(TipoPessoa tipo);

	/**
	 * @return the tipo
	 */
	public abstract TipoPessoa getTipoPessoa();

	/**
	 * @param tipo the tipo to set
	 */
	public abstract void setTipoPessoa(TipoPessoa tipoPessoa);

	/**
	 * @return the dataCadastro
	 */
	public abstract Date getDataCadastro();

	/**
	 * @param dataCadastro
	 *            the dataCadastro to set
	 */
	public abstract void setDataCadastro(Date dataCadastro);

	/**
	 * @return the nacionalidade
	 */
	public abstract String getNacionalidade();

	/**
	 * @param nacionalidade
	 *            the nacionalidade to set
	 */
	public abstract void setNacionalidade(String nacionalidade);

	/**
	 * @return the telefone
	 */
	public abstract String getTelefone();

	/**
	 * @param telefone
	 *            the telefone to set
	 */
	public abstract void setTelefone(String telefone);

	/**
	 * @return the telefoneAlternativo1
	 */
	public abstract String getTelefoneAlternativo1();

	/**
	 * @param telefoneAlternativo1
	 *            the telefoneAlternativo1 to set
	 */
	public abstract void setTelefoneAlternativo1(String telefoneAlternativo1);

	/**
	 * @return the telefoneAlternativo2
	 */
	public abstract String getTelefoneAlternativo2();

	/**
	 * @param telefoneAlternativo2
	 *            the telefoneAlternativo2 to set
	 */
	public abstract void setTelefoneAlternativo2(String telefoneAlternativo2);

	/**
	 * @return the email
	 */
	public abstract String getEmail();

	/**
	 * @param email
	 *            the email to set
	 */
	public abstract void setEmail(String email);

	/**
	 * @return the emailAlternativo
	 */
	public abstract String getEmailAlternativo();

	/**
	 * @param emailAlternativo
	 *            the emailAlternativo to set
	 */
	public abstract void setEmailAlternativo(String emailAlternativo);

	/**
	 * @return the fax
	 */
	public abstract String getFax();

	/**
	 * @param fax
	 *            the fax to set
	 */
	public abstract void setFax(String fax);

	/**
	 * @return the faxAlternativo
	 */
	public abstract String getFaxAlternativo();

	/**
	 * @param faxAlternativo
	 *            the faxAlternativo to set
	 */
	public abstract void setFaxAlternativo(String faxAlternativo);

	/**
	 * @return the cep
	 */
	public abstract String getCep();

	/**
	 * @param cep
	 *            the cep to set
	 */
	public abstract void setCep(String cep);

	/**
	 * @return the complemento
	 */
	public abstract String getComplemento();

	/**
	 * @param complemento
	 *            the complemento to set
	 */
	public abstract void setComplemento(String complemento);

	/**
	 * @return the endereco
	 */
	public abstract String getEndereco();

	/**
	 * @param endereco the endereco to set
	 */
	public abstract void setEndereco(String endereco);

	/**
	 * @return the cidade
	 */
	public abstract String getCidade();

	/**
	 * @param cidade
	 *            the cidade to set
	 */
	public abstract void setCidade(String cidade);

	/**
	 * @return the provincia
	 */
	public abstract String getProvincia();

	/**
	 * @param provincia
	 *            the provincia to set
	 */
	public abstract void setProvincia(String provincia);

	/**
	 * @return the pais
	 */
	public abstract Pais getPais();

	/**
	 * @param pais
	 *            the pais to set
	 */
	public abstract void setPais(Pais pais);

	/**
	 * @return the estado
	 */
	public abstract Estado getEstado();

	/**
	 * @param estado
	 *            the estado to set
	 */
	public abstract void setEstado(Estado estado);

	/**
	 * @return the municipio
	 */
	public abstract Municipio getMunicipio();

	/**
	 * @param municipio
	 *            the municipio to set
	 */
	public abstract void setMunicipio(Municipio municipio);

	/**
	 * @return the statusRegimeEspecial
	 */
	public abstract SituacaoRegimeEspecial getStatusRegimeEspecial();

	/**
	 * @param statusRegimeEspecial the statusRegimeEspecial to set
	 */
	public abstract void setStatusRegimeEspecial(
			SituacaoRegimeEspecial statusRegimeEspecial);

	/**
	 * @return the periodoRegimeEspecial
	 */
	public abstract Integer getPeriodoRegimeEspecial();

	/**
	 * @param periodoRegimeEspecial
	 *            the periodoRegimeEspecial to set
	 */
	public abstract void setPeriodoRegimeEspecial(Integer periodoRegimeEspecial);

	/**
	 * @return the periodoPagamentoRegimeEspecial
	 */
	public abstract Integer getPeriodoPagamentoRegimeEspecial();

	/**
	 * @param periodoPagamentoRegimeEspecial
	 *            the periodoPagamentoRegimeEspecial to set
	 */
	public abstract void setPeriodoPagamentoRegimeEspecial(
			Integer periodoPagamentoRegimeEspecial);

	/**
	 * @return the dataRegimeEspecial
	 */
	public abstract Date getDataRegimeEspecial();

	/**
	 * @param dataRegimeEspecial
	 *            the dataRegimeEspecial to set
	 */
	public abstract void setDataRegimeEspecial(Date dataRegimeEspecial);

	/**
	 * @return the porte
	 */
	public abstract Porte getPorte();

	/**
	 * @param porte
	 *            the porte to set
	 */
	public abstract void setPorte(Porte porte);

	public abstract Caf getCaf();

	/**
	 * getNomePessoa Retorna o nome da pessoa fisica ou juridica
	 *
	 * @return String
	 */
	public abstract String getNomePessoa();

	/**
	 * getNumeroIdentificacao Retorna o numero de identificação da pessoa fisica(CPF ou
	 * Passaporte) ou juridica(CNPJ ou Identificação Estrangeira)
	 *
	 * @return String
	 */
	public abstract String getNumeroIdentificacao();

	public abstract String getNomeTipo();

	/**
	 * Retorna o nome da pessoa concatenado com o numero de identificacao.
	 *
	 * @return String
	 */
	public abstract String getNomeCompleto();

	/**
	 * @return the caixaPostal
	 */
	public abstract String getCaixaPostal();

	/**
	 * @param caixaPostal the caixaPostal to set
	 */
	public abstract void setCaixaPostal(String caixaPostal);

	/**
	 *
	 */
	public abstract List<RelacaoPessoa> getRelacaoPessoas();

	/**
	 *
	 */
	public abstract List<PessoaImovel> getPessoaImoveis();

	/**
	 *
	 */
	public abstract List<PessoaEmpreendimento> getPessoaEmpreendimentos();

	/**
	 *
	 */
	public abstract List<PessoaRamoAtividade> getPessoaRamoAtividades();

	/**
	 *
	 */
	public abstract void setNomePessoa(String nome);

}