package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import br.gov.ms.imasul.siriema.domain.SituacaoPessoa;
import br.gov.ms.imasul.siriema.domain.SituacaoRegimeEspecial;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.sgi.crud.annotation.Email;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Essa entidade representa uma pessoa, com os dados básicos.
 */

@Entity
@Table(name = "f_pessoa")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.INTEGER)
@AttributeOverride(name = "id", column = @Column(name = "pkPessoa"))
@NamedQueries({
	@NamedQuery(name = "Pessoa.findPessaoByUsuarioID", query = "Select a1 From Pessoa a1 Where a1.user.id = :usuarioId"),
	@NamedQuery(name = "Pessoa.findPessaoByUsuario", query = "Select a1 From Pessoa a1 Where a1.user = :usuario"),
	@NamedQuery(name = "Pessoa.findByDocumento",
				query = "SELECT p FROM Pessoa p WHERE " +
						" EXISTS(SELECT pf.id FROM PessoaFisica pf WHERE pf = p AND COALESCE(pf.cpf, pf.passaporte) = :documento) " +
						" OR EXISTS(SELECT pj.id FROM PessoaJuridica pj WHERE pj = p AND COALESCE(pj.cnpj, pj.identificacaoEstrangeira) = :documento)"),
	@NamedQuery(name = "RelacaoPessoa.findAllPessoaByProcurador",
	query = "Select p From RelacaoPessoa rp, Pessoa p Where rp.representado = p And rp.representante = :procurador")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonTypeInfo(use=JsonTypeInfo.Id.NAME,
		include=JsonTypeInfo.As.PROPERTY,
		property="name")
@JsonSubTypes({
		@JsonSubTypes.Type(value=PessoaFisica.class, name="fisica"),
		@JsonSubTypes.Type(value=PessoaJuridica.class, name="juridica"),
})
public abstract class Pessoa extends BaseEntity implements IPessoa {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Usuario.class, cascade = { CascadeType.PERSIST, CascadeType.MERGE,CascadeType.REMOVE })
	@JoinColumn(name = "fkUser")
	private Usuario user;

	/**
	 * Situação da Pessoa no AMBIENTAL.
	 */
	@Column(name = "status")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoPessoa status;
	/**
	 * Identifica o tipo da Pessoa: Física, Jurídica ou Técnico.
	 */
	@Column(name = "tipo")
	@Enumerated(EnumType.ORDINAL)
	private TipoPessoa tipo;
	/**
	 * Data em que a pessoa efetuou cadastro pela internet. Campo preenchido
	 * automaticamente pelo sistema.
	 */
	@Temporal(TemporalType.TIMESTAMP)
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
	@Email(message="E-mail - Este não é um e-mail válido.")
	private String email;
	/**
	 * E-mail Alternativo da pessoa..
	 */
	@Email(message="E-mail Alternativo - Este não é um e-mail válido.")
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
	@ManyToOne(targetEntity = Pais.class)
	@JoinColumn(name = "fkPais")
	private Pais pais;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Estado.class)
	@JoinColumn(name = "fkEstado")
	private Estado estado;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Municipio.class)
	@JoinColumn(name = "fkMunicipio")
	private Municipio municipio;

	/**
	 * Situação da Pessoa em relação ao Regime Especial para pagamento de TMF.
	 */
	@Column(name = "statusRegimeEspecial")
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
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRegimeEspecial;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Porte.class)
	@JoinColumn(name = "fkPorte")
	private Porte porte;
	
	/**
	 * Coluna computing para nome ou razão social da pessoa
	 */
	@Column(name = "nomeRazao", insertable = false, updatable = false)
	private String nomeRazao;
	
	@Column(insertable = false, updatable = false)
	private String nomePessoa;
	
	@Column(insertable = false, updatable = false)
	private String numeroIdentificacao;

	@OneToMany(mappedBy = "pessoa")
	private List<PessoaEnderecoCorrespondencia> pessoaEnderecoCorrespondencias;

	private boolean permitirVerCarRT;

	@Transient
	private boolean checkAllCarPautaFiscalizacao;
	@Transient
	private boolean checkAllCURHPautaFiscalizacao;
	@Transient
	private boolean checkAllLicencaPautaFiscalizacao;
	@Transient
	private boolean checkAllLaudoPautaFiscalizacao;
    @Transient
	private String observacaoItemPauta;

	/**
	 * @return the pkPessoa
	 */
	@Override
	public Integer getPkPessoa() {
		return this.id;
	}

	/**
	 * @param pkPessoa
	 *            the pkPessoa to set
	 */
	@Override
	public void setPkPessoa(Integer pkPessoa) {
		this.id = pkPessoa;
	}

	/**
	 * @return the user
	 */
	@Override
	public Usuario getUser() {
		return user;
	}

	/**
	 * @param user the user to set
	 */
	@Override
	public void setUser(Usuario user) {
		this.user = user;
	}

	/**
	 * @return the status
	 */
	@Override
	public SituacaoPessoa getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	@Override
	public void setStatus(SituacaoPessoa status) {
		this.status = status;
	}

	/**
	 * @return the tipo
	 */
	@Override
	public TipoPessoa getTipo() {
		return tipo;
	}

	/**
	 * @param tipo the tipo to set
	 */
	@Override
	public void setTipo(TipoPessoa tipo) {
		this.tipo = tipo;
	}
	
	/**
	 * @return the tipo
	 */
	@Override
	public TipoPessoa getTipoPessoa() {
		return tipo;
	}

	/**
	 * @param tipo the tipo to set
	 */
	@Override
	public void setTipoPessoa(TipoPessoa tipoPessoa) {
		this.tipo = tipoPessoa;
	}

	/**
	 * @return the dataCadastro
	 */
	@Override
	public Date getDataCadastro() {
		return dataCadastro;
	}

	/**
	 * @param dataCadastro
	 *            the dataCadastro to set
	 */
	@Override
	public void setDataCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	/**
	 * @return the nacionalidade
	 */
	@Override
	public String getNacionalidade() {
		return nacionalidade;
	}

	/**
	 * @param nacionalidade
	 *            the nacionalidade to set
	 */
	@Override
	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}

	/**
	 * @return the telefone
	 */
	@Override
	public String getTelefone() {
		return telefone;
	}

	/**
	 * @param telefone
	 *            the telefone to set
	 */
	@Override
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	/**
	 * @return the telefoneAlternativo1
	 */
	@Override
	public String getTelefoneAlternativo1() {
		return telefoneAlternativo1;
	}

	/**
	 * @param telefoneAlternativo1
	 *            the telefoneAlternativo1 to set
	 */
	@Override
	public void setTelefoneAlternativo1(String telefoneAlternativo1) {
		this.telefoneAlternativo1 = telefoneAlternativo1;
	}

	/**
	 * @return the telefoneAlternativo2
	 */
	@Override
	public String getTelefoneAlternativo2() {
		return telefoneAlternativo2;
	}

	/**
	 * @param telefoneAlternativo2
	 *            the telefoneAlternativo2 to set
	 */
	@Override
	public void setTelefoneAlternativo2(String telefoneAlternativo2) {
		this.telefoneAlternativo2 = telefoneAlternativo2;
	}

	/**
	 * @return the email
	 */
	@Override
	public String getEmail() {
		return email;
	}

	/**
	 * @param email
	 *            the email to set
	 */
	@Override
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return the emailAlternativo
	 */
	@Override
	public String getEmailAlternativo() {
		return emailAlternativo;
	}

	/**
	 * @param emailAlternativo
	 *            the emailAlternativo to set
	 */
	@Override
	public void setEmailAlternativo(String emailAlternativo) {
		this.emailAlternativo = emailAlternativo;
	}

	/**
	 * @return the fax
	 */
	@Override
	public String getFax() {
		return fax;
	}

	/**
	 * @param fax
	 *            the fax to set
	 */
	@Override
	public void setFax(String fax) {
		this.fax = fax;
	}

	/**
	 * @return the faxAlternativo
	 */
	@Override
	public String getFaxAlternativo() {
		return faxAlternativo;
	}

	/**
	 * @param faxAlternativo
	 *            the faxAlternativo to set
	 */
	@Override
	public void setFaxAlternativo(String faxAlternativo) {
		this.faxAlternativo = faxAlternativo;
	}

	/**
	 * @return the cep
	 */
	@Override
	public String getCep() {
		return cep;
	}

	/**
	 * @param cep
	 *            the cep to set
	 */
	@Override
	public void setCep(String cep) {
		this.cep = cep;
	}

	/**
	 * @return the complemento
	 */
	@Override
	public String getComplemento() {
		return complemento;
	}

	/**
	 * @param complemento
	 *            the complemento to set
	 */
	@Override
	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	/**
	 * @return the endereco
	 */
	@Override
	public String getEndereco() {
		return endereco;
	}

	/**
	 * @param endereco the endereco to set
	 */
	@Override
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	/**
	 * @return the cidade
	 */
	@Override
	public String getCidade() {
		return cidade;
	}

	/**
	 * @param cidade
	 *            the cidade to set
	 */
	@Override
	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	/**
	 * @return the provincia
	 */
	@Override
	public String getProvincia() {
		return provincia;
	}

	/**
	 * @param provincia
	 *            the provincia to set
	 */
	@Override
	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	/**
	 * @return the pais
	 */
	@Override
	public Pais getPais() {
		return pais;
	}

	/**
	 * @param pais
	 *            the pais to set
	 */
	@Override
	public void setPais(Pais pais) {
		this.pais = pais;
	}

	/**
	 * @return the estado
	 */
	@Override
	public Estado getEstado() {
		return estado;
	}

	/**
	 * @param estado
	 *            the estado to set
	 */
	@Override
	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	/**
	 * @return the municipio
	 */
	@Override
	public Municipio getMunicipio() {
		return municipio;
	}

	/**
	 * @param municipio
	 *            the municipio to set
	 */
	@Override
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}

	/**
	 * @return the statusRegimeEspecial
	 */
	@Override
	public SituacaoRegimeEspecial getStatusRegimeEspecial() {
		return statusRegimeEspecial;
	}

	/**
	 * @param statusRegimeEspecial the statusRegimeEspecial to set
	 */
	@Override
	public void setStatusRegimeEspecial(SituacaoRegimeEspecial statusRegimeEspecial) {
		this.statusRegimeEspecial = statusRegimeEspecial;
	}

	/**
	 * @return the periodoRegimeEspecial
	 */
	@Override
	public Integer getPeriodoRegimeEspecial() {
		return periodoRegimeEspecial;
	}

	/**
	 * @param periodoRegimeEspecial
	 *            the periodoRegimeEspecial to set
	 */
	@Override
	public void setPeriodoRegimeEspecial(Integer periodoRegimeEspecial) {
		this.periodoRegimeEspecial = periodoRegimeEspecial;
	}

	/**
	 * @return the periodoPagamentoRegimeEspecial
	 */
	@Override
	public Integer getPeriodoPagamentoRegimeEspecial() {
		return periodoPagamentoRegimeEspecial;
	}

	/**
	 * @param periodoPagamentoRegimeEspecial
	 *            the periodoPagamentoRegimeEspecial to set
	 */
	@Override
	public void setPeriodoPagamentoRegimeEspecial(
			Integer periodoPagamentoRegimeEspecial) {
		this.periodoPagamentoRegimeEspecial = periodoPagamentoRegimeEspecial;
	}

	/**
	 * @return the dataRegimeEspecial
	 */
	@Override
	public Date getDataRegimeEspecial() {
		return dataRegimeEspecial;
	}

	/**
	 * @param dataRegimeEspecial
	 *            the dataRegimeEspecial to set
	 */
	@Override
	public void setDataRegimeEspecial(Date dataRegimeEspecial) {
		this.dataRegimeEspecial = dataRegimeEspecial;
	}

	/**
	 * @return the porte
	 */
	@Override
	public Porte getPorte() {
		return porte;
	}

	/**
	 * @param porte
	 *            the porte to set
	 */
	@Override
	public void setPorte(Porte porte) {
		this.porte = porte;
	}

	@Override
	public Caf getCaf() {
		return null;
	}

	/**
	 * getNomePessoa Retorna o nome da pessoa fisica ou juridica
	 *
	 * @return String
	 */
	@Override
	public abstract String getNomePessoa();
	
	@Override
	public abstract void setNomePessoa(String nome);	
	/**
	 * getNumeroIdentificacao Retorna o numero de identificação da pessoa fisica(CPF ou
	 * Passaporte) ou juridica(CNPJ ou Identificação Estrangeira)
	 *
	 * @return String
	 */
	@Override
	public abstract String getNumeroIdentificacao();

	@Override
	public String getNomeTipo() {
		if ( this.tipo == TipoPessoa.FISICA) {
			return "PESSOA FÍSICA";
		} else if ( this.tipo == TipoPessoa.JURIDICA) {
			return "PESSOA JURÍDICA";
		} else {
			return "TÉCNICO";
		}
	}

	/**
	 * Retorna o nome da pessoa concatenado com o numero de identificacao.
	 *
	 * @return String
	 */
	@Override
	public String getNomeCompleto() {
		return this.getNumeroIdentificacao() + " - " + this.getNomePessoa();
	}

	/**
	 * @return the caixaPostal
	 */
	@Override
	public String getCaixaPostal() {
		return caixaPostal;
	}

	/**
	 * @param caixaPostal the caixaPostal to set
	 */
	@Override
	public void setCaixaPostal(String caixaPostal) {
		this.caixaPostal = caixaPostal;
	}

	/**
	 * Entidade que representa a relação entre duas Pessoas.
	 */
	@OneToMany(mappedBy = "representante", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	@JsonManagedReference(value = "Pessoa.relacaoPessoas")
	private List<RelacaoPessoa> relacaoPessoas = new ArrayList<RelacaoPessoa>();

	/**
	 *
	 */
	@Override
	public List<RelacaoPessoa> getRelacaoPessoas() {
		return relacaoPessoas;
	}

	/**
	 * Entidade que representa os Imóveis de uma Pessoa.
	 */
	@OneToMany(mappedBy = "pessoa", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	@JsonManagedReference(value = "Pessoa.pessoaImoveis")
	private List<PessoaImovel> pessoaImoveis = new ArrayList<PessoaImovel>();

	/**
	 *
	 */
	@Override
	public List<PessoaImovel> getPessoaImoveis() {
		return pessoaImoveis;
	}

	/**
	 * Entidade que representa as Pessoas responsáveis pelo Empreendimento.
	 */
	@OneToMany(mappedBy = "pessoa", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	@JsonManagedReference(value = "Pessoa.pessoaEmpreendimentos")
	private List<PessoaEmpreendimento> pessoaEmpreendimentos = new ArrayList<PessoaEmpreendimento>();

	/**
	 *
	 */
	@Override
	public List<PessoaEmpreendimento> getPessoaEmpreendimentos() {
		return pessoaEmpreendimentos;
	}

	/**
	 * Entidade que representa os Ramos de Atividade que uma Pessoa realiza.
	 */
	@OneToMany(mappedBy = "pessoa", cascade = { CascadeType.PERSIST, CascadeType.REMOVE }, orphanRemoval = true)
	@JsonManagedReference(value = "Pessoa.pessoaRamoAtividade")
	private List<PessoaRamoAtividade> pessoaRamoAtividades = new ArrayList<PessoaRamoAtividade>();

	/**
	 *
	 */
	@Override
	public List<PessoaRamoAtividade> getPessoaRamoAtividades() {
		return pessoaRamoAtividades;
	}

	public void setPessoaRamoAtividades(List<PessoaRamoAtividade> pessoaRamoAtividades) {
		this.pessoaRamoAtividades = pessoaRamoAtividades;
	}

	public String getNomeRazao() {
		return nomeRazao;
	}
	
	public boolean isTecnico(){
		if(this.tipo != null && this.tipo.equals(TipoPessoa.TECNICO))
			return true;
		else
			return false;
	}
	
	public boolean isJuridica(){
		if(this.tipo != null && this.tipo.equals(TipoPessoa.JURIDICA))
			return true;
		else
			return false;
	}
	
	public boolean isFisica(){
		if(this.tipo != null && this.tipo.equals(TipoPessoa.FISICA))
			return true;
		else
			return false;
	}
	
	/**
	 * Entidade que representa a associação de pessoa com documentos(tipos de documentos) 
	 */
	@OneToMany(mappedBy = "pessoa", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PessoaDocumento> pessoaDocumentos = new ArrayList<PessoaDocumento>();
	
	/**
	 * 
	 */
	public List<PessoaDocumento> getPessoaDocumentos() {
		return pessoaDocumentos;
	}

	public Pessoa(){}

	public boolean isPermitirVerCarRT() {
		return permitirVerCarRT;
	}

	public void setPermitirVerCarRT(boolean permitirVerCarRT) {
		this.permitirVerCarRT = permitirVerCarRT;
	}


	public List<PessoaEnderecoCorrespondencia> getPessoaEnderecoCorrespondencias() {
		return pessoaEnderecoCorrespondencias;
	}

	public void setPessoaEnderecoCorrespondencias(List<PessoaEnderecoCorrespondencia> pessoaEnderecoCorrespondencias) {
		this.pessoaEnderecoCorrespondencias = pessoaEnderecoCorrespondencias;
	}

	public PessoaEnderecoCorrespondencia getPessoaEnderecoCorrespondenciaAtivo(){
		if(this.pessoaEnderecoCorrespondencias != null){
			for(PessoaEnderecoCorrespondencia correspondencia : this.pessoaEnderecoCorrespondencias){
				if (correspondencia.getAtivo()){
					return correspondencia;
				}
			}
		}
		return null;
	}

	public boolean isCheckAllCarPautaFiscalizacao() {
		return checkAllCarPautaFiscalizacao;
	}

	public void setCheckAllCarPautaFiscalizacao(boolean checkAllCarPautaFiscalizacao) {
		this.checkAllCarPautaFiscalizacao = checkAllCarPautaFiscalizacao;
	}

	public boolean isCheckAllCURHPautaFiscalizacao() {
		return checkAllCURHPautaFiscalizacao;
	}

	public void setCheckAllCURHPautaFiscalizacao(boolean checkAllCURHPautaFiscalizacao) {
		this.checkAllCURHPautaFiscalizacao = checkAllCURHPautaFiscalizacao;
	}

	public boolean isCheckAllLicencaPautaFiscalizacao() {
		return checkAllLicencaPautaFiscalizacao;
	}

	public void setCheckAllLicencaPautaFiscalizacao(boolean checkAllLicencaPautaFiscalizacao) {
		this.checkAllLicencaPautaFiscalizacao = checkAllLicencaPautaFiscalizacao;
	}

	public boolean isCheckAllLaudoPautaFiscalizacao() {
		return checkAllLaudoPautaFiscalizacao;
	}

	public void setCheckAllLaudoPautaFiscalizacao(boolean checkAllLaudoPautaFiscalizacao) {
		this.checkAllLaudoPautaFiscalizacao = checkAllLaudoPautaFiscalizacao;
	}

	public String getObservacaoItemPauta() {
		return  observacaoItemPauta == null ? "" : observacaoItemPauta;
	}

	public void setObservacaoItemPauta(String observacaoItemPauta) {
		this.observacaoItemPauta = observacaoItemPauta;
	}
}
