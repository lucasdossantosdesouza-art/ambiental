package br.gov.ms.imasul.siriema.entity;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.util.DateUtil;
import com.fasterxml.jackson.annotation.*;
import org.eclipse.persistence.annotations.Customizer;

import br.gov.ms.imasul.siriema.domain.EstadoCivil;
import br.gov.ms.imasul.siriema.domain.Sexo;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.sgi.crud.annotation.CPF;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.annotation.Uniques;
import br.gov.ms.sgi.crud.customizer.JPAInheritanceCustomizer;

/**
 * Essa entidade representa a especialização de pessoa para pessoa física. .
 */

@Entity
@NamedQueries({
	@NamedQuery(name = "PessoaFisica.findAllByCPF", query = "Select p From PessoaFisica p Where p.cpf = :cpf"),
	@NamedQuery(name = "PessoaFisica.findByUsuario", query = "Select p From PessoaFisica p Where p.user = :usuario"),
	@NamedQuery(name = "PessoaFisica.findByCPF", query = "Select p From PessoaFisica p Where p.cpf = :cpf"),
	@NamedQuery(name = "PessoaFisica.findAllByPassaporte", query = "Select p From PessoaFisica p Where p.passaporte = :passaporte"),
	@NamedQuery(name = "PessoaFisica.findByDocumento", query = "Select p From PessoaFisica p Where (p.cpf = :documento Or p.passaporte = :documento)"),
	@NamedQuery(name = "PessoaFisica.findByPassaporte", query = "Select p From PessoaFisica p Where p.passaporte = :passaporte"),
	@NamedQuery(name = "PessoaFisica.findAllByTipo", query = "Select p From PessoaFisica p Where p.tipo = :tipo Order By p.nome"),
	@NamedQuery(name = "PessoaFisica.findAllByTipoAndStatus", query = "Select p From PessoaFisica p Where p.tipo = :tipo and p.status = :status Order By p.nome"),
	@NamedQuery(name = "PessoaFisica.countAllByTipo", query = "Select COUNT(p.id) From PessoaFisica p Where p.tipo = :tipo"),
	@NamedQuery(name = "PessoaFisica.findAllByNomeAndTipo", query = "SELECT p FROM PessoaFisica p WHERE p.nome LIKE :nome And p.tipo = :tipo"),
	@NamedQuery(name = "PessoaFisica.findAllTecnicosByCentroInformacao", query = "Select p From PessoaFisica p Where p.propriedadesTecnico.centroInformacao = :centroInformacao"
																			   + " And p.tipo = br.gov.ms.imasul.siriema.domain.TipoPessoa.TECNICO Order By p.nome"),
	@NamedQuery(name = "PessoaFisica.findAllTecnicosByNomeAndCentroInformacao", query = "SELECT p FROM PessoaFisica p WHERE p.nome LIKE :nome "
																					  + " AND p.propriedadesTecnico.centroInformacao.sigla = :sigla"
																					  + " And p.tipo = br.gov.ms.imasul.siriema.domain.TipoPessoa.TECNICO Order By p.nome")
})
@DiscriminatorValue("0")
@Customizer(JPAInheritanceCustomizer.class)
@Uniques({
	@Unique(attributes = "cpf", message = "O CPF informado já está cadastrado."),
	@Unique(attributes = "passaporte", message = "O Número do passaporte informado já está cadastrado.")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
@JsonTypeName("fisica")
public class PessoaFisica extends Pessoa {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome da pessoa..
	 */
	private String nome;

	/**
	 * CPF da pessoa.
	 */
	@CPF
	private String cpf;

	/**
	 * Número do passaporte da pessoa.
	 */
	private String passaporte;

	/**
	 * Data de Emissão do passaporte da pessoa.
	 */
	@SQLDate(message = "Data de Expedição do Passaporte - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPassaporte;

	/**
	 * Objeto de referencia..
	 */
	private String profissao;

	/**
	 * Orgao de emissao do RG da pessoa..
	 */
	private String orgaoEmissor;

	@ManyToOne(targetEntity = Estado.class)
	@JoinColumn(name = "fkEstadoEmissor")
	private Estado estadoEmissor;

	/**
	 * RG da pessoa..
	 */
	private String rg;

	/**
	 * Sexo da Pessoa Física.
	 */
	@Column(name = "sexo")
	@Enumerated(EnumType.ORDINAL)
	private Sexo sexo;

	/**
	 * Estado civil da Pessoa Física.
	 */
	@Column(name = "estadoCivil")
	@Enumerated(EnumType.ORDINAL)
	private EstadoCivil estadoCivil;

	/**
	 * Data de nascimento da pessoa..
	 */
	@SQLDate(message = "Data de Nascimento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataNascimento;

	private String naturalidade;

	/**
	 * Numero do Conselho Profissional da pessoa..
	 */
	private String numeroConselhoProfissional;

	/**
	 * Objeto de referencia..
	 */
	@ManyToOne(targetEntity = ConselhoProfissional.class)
	@JoinColumn(name = "fkconselhoprofissional")
	private ConselhoProfissional conselhoProfissional;

	/**
	 * Objeto de referencia..
	 */
	@ManyToOne(targetEntity = Estado.class)
	@JoinColumn(name = "fkEstadoEmissorConselhoProfissional")
	private Estado estadoEmissorConselhoProfissional;
	
	private String filiacaoPai;
	
	private String filiacaoMae;

	private String cargo;
	
	/**
	 * Cônjuge da Pessoa Física
	 */
	@JoinColumn(name = "conjuge_id")
	@OneToOne(targetEntity = PessoaFisica.class)
	@JsonBackReference
	private PessoaFisica conjuge;
	
	@Embedded
	private PropriedadesTecnico propriedadesTecnico;
	
	@Transient
	private String lote;

	public PessoaFisica() {
		this.setTipoPessoa(TipoPessoa.FISICA);

	}
	
	public PessoaFisica(Integer id) {
		this.setTipoPessoa(TipoPessoa.FISICA);
		this.id = id;
	}


	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * @param nome
	 *            the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * @return the cpf
	 */
	public String getCpf() {
		return cpf;
	}

	/**
	 * @param cpf
	 *            the cpf to set
	 */
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	/**
	 * @return the passaporte
	 */
	public String getPassaporte() {
		return passaporte;
	}

	/**
	 * @param passaporte
	 *            the passaporte to set
	 */
	public void setPassaporte(String passaporte) {
		this.passaporte = passaporte;
	}

	/**
	 * @return the dataPassaporte
	 */
	public Date getDataPassaporte() {
		return dataPassaporte;
	}

	/**
	 * @param dataPassaporte
	 *            the dataPassaporte to set
	 */
	public void setDataPassaporte(Date dataPassaporte) {
		this.dataPassaporte = dataPassaporte;
	}

	/**
	 * @return the profissao
	 */
	public String getProfissao() {
		return profissao;
	}

	/**
	 * @param profissao
	 *            the profissao to set
	 */
	public void setProfissao(String profissao) {
		this.profissao = profissao;
	}

	/**
	 * @return the orgaoEmissor
	 */
	public String getOrgaoEmissor() {
		return orgaoEmissor;
	}

	/**
	 * @param orgaoEmissor
	 *            the orgaoEmissor to set
	 */
	public void setOrgaoEmissor(String orgaoEmissor) {
		this.orgaoEmissor = orgaoEmissor;
	}

	/**
	 * @return the estadoEmissor
	 */
	public Estado getEstadoEmissor() {
		return estadoEmissor;
	}

	/**
	 * @param estadoEmissor
	 *            the estadoEmissor to set
	 */
	public void setEstadoEmissor(Estado estadoEmissor) {
		this.estadoEmissor = estadoEmissor;
	}

	/**
	 * @return the rg
	 */
	public String getRg() {
		return rg;
	}

	/**
	 * @param rg
	 *            the rg to set
	 */
	public void setRg(String rg) {
		this.rg = rg;
	}

	/**
	 * @return the sexo
	 */
	public Sexo getSexo() {
		return sexo;
	}

	/**
	 * @param sexo the sexo to set
	 */
	public void setSexo(Sexo sexo) {
		this.sexo = sexo;
	}

	/**
	 * @return the estadoCivil
	 */
	public EstadoCivil getEstadoCivil() {
		return estadoCivil;
	}

	/**
	 * @param estadoCivil the estadoCivil to set
	 */
	public void setEstadoCivil(EstadoCivil estadoCivil) {
		this.estadoCivil = estadoCivil;
	}

	/**
	 * @return the dataNascimento
	 */
	public Date getDataNascimento() {
		return DateUtil.formatDateTimeStamp(dataNascimento);
	}

	/**
	 * @param dataNascimento
	 *            the dataNascimento to set
	 */
	public void setDataNascimento(Date dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	/**
	 * @return the naturalidade
	 */
	public String getNaturalidade() {
		return naturalidade;
	}

	/**
	 * @param naturalidade
	 *            the naturalidade to set
	 */
	public void setNaturalidade(String naturalidade) {
		this.naturalidade = naturalidade;
	}

	/**
	 * @return the numeroConselhoProfissional
	 */
	public String getNumeroConselhoProfissional() {
		return numeroConselhoProfissional;
	}

	/**
	 * @param numeroConselhoProfissional
	 *            the numeroConselhoProfissional to set
	 */
	public void setNumeroConselhoProfissional(String numeroConselhoProfissional) {
		this.numeroConselhoProfissional = numeroConselhoProfissional;
	}

	/**
	 * @return the conselhoProfissional
	 */
	public ConselhoProfissional getConselhoProfissional() {
		return conselhoProfissional;
	}

	/**
	 * @param conselhoProfissional
	 *            the conselhoProfissional to set
	 */
	public void setConselhoProfissional(
			ConselhoProfissional conselhoProfissional) {
		this.conselhoProfissional = conselhoProfissional;
	}

	/**
	 * @return the estadoEmissorConselhoProfissional
	 */
	public Estado getEstadoEmissorConselhoProfissional() {
		return estadoEmissorConselhoProfissional;
	}

	/**
	 * @param estadoEmissorConselhoProfissional
	 *            the estadoEmissorConselhoProfissional to set
	 */
	public void setEstadoEmissorConselhoProfissional(
			Estado estadoEmissorConselhoProfissional) {
		this.estadoEmissorConselhoProfissional = estadoEmissorConselhoProfissional;
	}

	@Override
	public String getNomePessoa() {
		return this.getNome();
	}

	@Override
	public String getNumeroIdentificacao() {
		return this.getNumCpfPassaporte();
	}

	public String getNumCpfPassaporte() {
		if ( this.cpf != null )
			return this.cpf;
		else
			return this.passaporte;
	}

	/**
	 * @return the filiacaoPai
	 */
	public String getFiliacaoPai() {
		return filiacaoPai;
	}

	/**
	 * @param filiacaoPai the filiacaoPai to set
	 */
	public void setFiliacaoPai(String filiacaoPai) {
		this.filiacaoPai = filiacaoPai;
	}

	/**
	 * @return the filiacaoMae
	 */
	public String getFiliacaoMae() {
		return filiacaoMae;
	}

	/**
	 * @param filiacaoMae the filiacaoMae to set
	 */
	public void setFiliacaoMae(String filiacaoMae) {
		this.filiacaoMae = filiacaoMae;
	}

	@Override
	public void setNomePessoa(String nome) {
		this.nome = nome;
		
	}

	public PessoaFisica getConjuge() {
		return conjuge;
	}

	public void setConjuge(PessoaFisica conjuge) {
		this.conjuge = conjuge;
	}
	
	/**
	 * @return the propriedadesTecnico
	 */
	public PropriedadesTecnico getPropriedadesTecnico() {
		return propriedadesTecnico;
	}

	/**
	 * @param propriedadesTecnico the propriedadesTecnico to set
	 */
	public void setPropriedadesTecnico(PropriedadesTecnico propriedadesTecnico) {
		this.propriedadesTecnico = propriedadesTecnico;
	}

	public String getLote() {
		return lote;
	}

	public void setLote(String lote) {
		this.lote = lote;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	@JsonIgnore
	public Integer getIdade() {
		Calendar dataNascimento = new GregorianCalendar();
		dataNascimento.setTime(this.getDataNascimento());

		Calendar hoje = Calendar.getInstance();
		int idade = hoje.get(Calendar.YEAR) - dataNascimento.get(Calendar.YEAR);

		dataNascimento.add(Calendar.YEAR, idade);

		if (hoje.before(dataNascimento)) {
			idade--;
		}

		return idade;
	}

	public PessoaFisica(String nome, String cpf, String passaporte, Date dataPassaporte, String profissao, String orgaoEmissor, Estado estadoEmissor, String rg, Sexo sexo, EstadoCivil estadoCivil, Date dataNascimento, String naturalidade, String numeroConselhoProfissional, ConselhoProfissional conselhoProfissional, Estado estadoEmissorConselhoProfissional,
						String filiacaoPai, String filiacaoMae, PessoaFisica conjuge, PropriedadesTecnico propriedadesTecnico, String lote, String cargo) {
		this.nome = nome;
		this.cpf = cpf;
		this.passaporte = passaporte;
		this.dataPassaporte = dataPassaporte;
		this.profissao = profissao;
		this.orgaoEmissor = orgaoEmissor;
		this.estadoEmissor = estadoEmissor;
		this.rg = rg;
		this.sexo = sexo;
		this.estadoCivil = estadoCivil;
		this.dataNascimento = dataNascimento;
		this.naturalidade = naturalidade;
		this.numeroConselhoProfissional = numeroConselhoProfissional;
		this.conselhoProfissional = conselhoProfissional;
		this.estadoEmissorConselhoProfissional = estadoEmissorConselhoProfissional;
		this.filiacaoPai = filiacaoPai;
		this.filiacaoMae = filiacaoMae;
		this.conjuge = conjuge;
		this.propriedadesTecnico = propriedadesTecnico;
		this.lote = lote;
		this.cargo = cargo;
	}

}
