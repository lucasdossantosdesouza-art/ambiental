package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;
import javax.persistence.*;
import br.gov.ms.imasul.siriema.domain.SituacaoPessoa;
import br.gov.ms.imasul.siriema.domain.SituacaoRegimeEspecial;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.*;

public class PessoaRequestDTO {

	private UsuarioRequestDTO user;

	@Enumerated(EnumType.ORDINAL)
	private SituacaoPessoa status;

	@Enumerated(EnumType.ORDINAL)
	private TipoPessoa tipo;

	private Date dataCadastro;
	/**
	 * Nacionalidade da pessoa..
	 */
	private String nacionalidade;
	/**
	 * Telefone da pessoa..
	 */
	private String telefone;
	/**
	 * Telefone alternativo da pessoa.
	 */
	private String telefoneAlternativo1;
	/**
	 * Segundo telefone alternativo da pessoa.
	 */
	private String telefoneAlternativo2;
	/**
	 * E-mail da pessoa..
	 */
	private String email;
	/**
	 * E-mail Alternativo da pessoa..
	 */
	private String emailAlternativo;
	/**
	 * Fax da pessoa..
	 */
	private String fax;
	/**
	 * Fax alternativo da pessoa..
	 */
	private String faxAlternativo;
	/**
	 * CEP do endereço..
	 */
	private String cep;
	/**
	 * Endereço da Pessoa.
	 */
	private String endereco;
	/**
	 * Complemento do endereço.
	 */
	private String complemento;
	/**
	 * Cidade do endereço..
	 */
	private String cidade;
	/**
	 * Provincia do endereço..
	 */
	private String provincia;
	/**
	 * Número da Caixa Postal da Pessoa em uma Unidade dos Correios para recebimento de entregas.
	 */
	private String caixaPostal;

	/**
	 * Define o objeto de referencia.
	 */
	private Pais pais;

	/**
	 * Define o objeto de referencia.
	 */
	private Estado estado;

	/**
	 * Define o objeto de referencia.
	 */
	private Municipio municipio;

	/**
	 * Situação da Pessoa em relação ao Regime Especial para pagamento de TMF.
	 */
	@Enumerated(EnumType.ORDINAL)
	private SituacaoRegimeEspecial statusRegimeEspecial = SituacaoRegimeEspecial.PENDENTE;

	/**
	 * Define em dias o periodo para pagamento de TMF em regime especial.
	 */
	private Integer periodoRegimeEspecial;
	/**
	 * Define o período que a pessoa tem, após o periodo de apuração, para pagar
	 * o regime especial
	 */
	private Integer periodoPagamentoRegimeEspecial;
	/**
	 * Data em que a pessoa é habilitada para pagamento de TM em regime especial
	 * sera a partir de esta data que sera contado o periodo.
	 */
	private Date dataRegimeEspecial;

	/**
	 * Define o objeto de referencia.
	 */
	private Porte porte;
	
	/**
	 * Coluna computing para nome ou razão social da pessoa
	 */
	private String nomeRazao;

	private String nomePessoa;
	
	private String numeroIdentificacao;

	//private List<PessoaEnderecoCorrespondencia> pessoaEnderecoCorrespondencias;

	private boolean permitirVerCarRT;


	public UsuarioRequestDTO getUser() {
		return user;
	}

	public void setUser(UsuarioRequestDTO user) {
		this.user = user;
	}

	public SituacaoPessoa getStatus() {
		return status;
	}

	public void setStatus(SituacaoPessoa status) {
		this.status = status;
	}

	public TipoPessoa getTipo() {
		return tipo;
	}

	public void setTipo(TipoPessoa tipo) {
		this.tipo = tipo;
	}

	public Date getDataCadastro() {
		return dataCadastro;
	}

	public void setDataCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getTelefoneAlternativo1() {
		return telefoneAlternativo1;
	}

	public void setTelefoneAlternativo1(String telefoneAlternativo1) {
		this.telefoneAlternativo1 = telefoneAlternativo1;
	}

	public String getTelefoneAlternativo2() {
		return telefoneAlternativo2;
	}

	public void setTelefoneAlternativo2(String telefoneAlternativo2) {
		this.telefoneAlternativo2 = telefoneAlternativo2;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getEmailAlternativo() {
		return emailAlternativo;
	}

	public void setEmailAlternativo(String emailAlternativo) {
		this.emailAlternativo = emailAlternativo;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getFaxAlternativo() {
		return faxAlternativo;
	}

	public void setFaxAlternativo(String faxAlternativo) {
		this.faxAlternativo = faxAlternativo;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getCaixaPostal() {
		return caixaPostal;
	}

	public void setCaixaPostal(String caixaPostal) {
		this.caixaPostal = caixaPostal;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	public Municipio getMunicipio() {
		return municipio;
	}

	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}

	public SituacaoRegimeEspecial getStatusRegimeEspecial() {
		return statusRegimeEspecial;
	}

	public void setStatusRegimeEspecial(SituacaoRegimeEspecial statusRegimeEspecial) {
		this.statusRegimeEspecial = statusRegimeEspecial;
	}

	public Integer getPeriodoRegimeEspecial() {
		return periodoRegimeEspecial;
	}

	public void setPeriodoRegimeEspecial(Integer periodoRegimeEspecial) {
		this.periodoRegimeEspecial = periodoRegimeEspecial;
	}

	public Integer getPeriodoPagamentoRegimeEspecial() {
		return periodoPagamentoRegimeEspecial;
	}

	public void setPeriodoPagamentoRegimeEspecial(Integer periodoPagamentoRegimeEspecial) {
		this.periodoPagamentoRegimeEspecial = periodoPagamentoRegimeEspecial;
	}

	public Date getDataRegimeEspecial() {
		return dataRegimeEspecial;
	}

	public void setDataRegimeEspecial(Date dataRegimeEspecial) {
		this.dataRegimeEspecial = dataRegimeEspecial;
	}

	public Porte getPorte() {
		return porte;
	}

	public void setPorte(Porte porte) {
		this.porte = porte;
	}

	public String getNomeRazao() {
		return nomeRazao;
	}

	public void setNomeRazao(String nomeRazao) {
		this.nomeRazao = nomeRazao;
	}

	public String getNomePessoa() {
		return nomePessoa;
	}

	public void setNomePessoa(String nomePessoa) {
		this.nomePessoa = nomePessoa;
	}

	public String getNumeroIdentificacao() {
		return numeroIdentificacao;
	}

	public void setNumeroIdentificacao(String numeroIdentificacao) {
		this.numeroIdentificacao = numeroIdentificacao;
	}

	public boolean isPermitirVerCarRT() {
		return permitirVerCarRT;
	}

	public void setPermitirVerCarRT(boolean permitirVerCarRT) {
		this.permitirVerCarRT = permitirVerCarRT;
	}
}
