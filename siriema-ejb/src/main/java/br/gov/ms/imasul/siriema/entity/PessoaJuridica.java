package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import br.gov.ms.imasul.siriema.domain.PorteEmpresa;
import br.gov.ms.imasul.siriema.domain.SituacaoPessoaJuridica;
import br.gov.ms.sgi.crud.annotation.CNPJ;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.annotation.Uniques;

/**
 * Essa entidade representa a especialização de pessoa para pessoa jurídica.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "PessoaJuridica.findAllByCNPJ", query = "Select p From PessoaJuridica p Where p.cnpj = :cnpj"),
	@NamedQuery(name = "PessoaJuridica.findByCNPJ", query = "Select p From PessoaJuridica p Where p.cnpj = :cnpj"),
	@NamedQuery(name = "PessoaJuridica.findByIdentificacaoEstrangeira", query = "Select p From PessoaJuridica p Where p.identificacaoEstrangeira = :identificacaoEstrangeira"),
	@NamedQuery(name = "PessoaJuridica.findByDocumento", query = "Select p From PessoaJuridica p Where (p.cnpj = :documento Or p.identificacaoEstrangeira = :documento)"),
	@NamedQuery(name = "PessoaJuridica.findByRepresentanteAndNaturezaJuridica",
	query = "Select p From PessoaJuridica p, RelacaoPessoa rp "
			+ "Where p = rp.representado AND rp.representante = :representante AND p.naturezaJuridica.sigla = 'DIPU'")
})
@DiscriminatorValue("1")
@Uniques({
	@Unique(attributes = "cnpj", message = "O CNPJ informado já está cadastrado."),
	@Unique(attributes = "identificacaoEstrangeira", message = "A Identificação Estrangeira informada já está cadastrada.")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
@JsonTypeName("juridica")
public class PessoaJuridica extends Pessoa {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Razão social da empresa.
	 */
	private String razaoSocial;

	/**
	 * Nome fantasia da empresa.
	 */
	private String nomeFantasia;

	/**
	 * CNPJ da empresa..
	 */
	@CNPJ
	private String cnpj;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Estado.class)
	@JoinColumn(name = "fkUfInscricaoEstadual")
	private Estado ufInscricaoEstadual;

	/**
	 * Inscrição Estadual da empresa..
	 */
	private String inscricaoEstadual;

	/**
	 * Inscrição Estadual da empresa..
	 */
	private String inscricaoMunicipal;
	
	/**
	 * Permitir que meus representantes legais/procuradores visualizem as inscrições de CAR em que eles são os cadastrantes.
	 */
	private Boolean permitirVerCarsCadastrante;

	/**
	 * Data de início das atividades da empresa..
	 */
	@SQLDate(message = "Data de Início das Atividades - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicioAtividade;

	/**
	 * Natureza Juridica
	 */
	@ManyToOne(targetEntity = NaturezaJuridica.class)
	@JoinColumn(name = "fkNaturezaJuridica", nullable = true)
	private NaturezaJuridica naturezaJuridica;

	/**
	 * Número do CNAE (Classificação Nacional de Atividades Econômicas) em que a
	 * empresa se enquadra. Ver:
	 * http://www.ibge.gov.br/concla/revisao2007.php?l=6.
	 */
	private String cnaeFiscal;

	/**
	 * identificação estrangeira da empresa associada ao imóvel..
	 */
	private String identificacaoEstrangeira;

	/**
	 * Tipo da identificação estrangeira da empresa associada ao imóvel.
	 */
	private String tipoIdentificacaoEstrangeira;

	/**
	 * Informa se a empresa é ou não optante do programa Simples Nacional.
	 */
	private Integer simplesNacional;

	public static final int NAO = 0;

	public static final int SIM = 1;

	private SituacaoPessoaJuridica situacaoPessoaJuridica;
	
	private PorteEmpresa porteEmpresa;
	
	/**
	 * @return the razaoSocial
	 */
	public String getRazaoSocial() {
		return razaoSocial;
	}

	/**
	 * @param razaoSocial
	 *            the razaoSocial to set
	 */
	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	/**
	 * @return the nomeFantasia
	 */
	public String getNomeFantasia() {
		return nomeFantasia;
	}

	/**
	 * @param nomeFantasia
	 *            the nomeFantasia to set
	 */
	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	/**
	 * @return the cnpj
	 */
	public String getCnpj() {
		return cnpj;
	}

	/**
	 * @param cnpj
	 *            the cnpj to set
	 */
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	/**
	 * @return the ufInscricaoEstadual
	 */
	public Estado getUfInscricaoEstadual() {
		return ufInscricaoEstadual;
	}

	/**
	 * @param ufInscricaoEstadual
	 *            the ufInscricaoEstadual to set
	 */
	public void setUfInscricaoEstadual(Estado ufInscricaoEstadual) {
		this.ufInscricaoEstadual = ufInscricaoEstadual;
	}

	/**
	 * @return the inscricaoEstadual
	 */
	public String getInscricaoEstadual() {
		return inscricaoEstadual;
	}

	/**
	 * @param inscricaoEstadual
	 *            the inscricaoEstadual to set
	 */
	public void setInscricaoEstadual(String inscricaoEstadual) {
		this.inscricaoEstadual = inscricaoEstadual;
	}

	/**
	 * @return the inscricaoMunicipal
	 */
	public String getInscricaoMunicipal() {
		return inscricaoMunicipal;
	}

	/**
	 * @param inscricaoMunicipal
	 *            the inscricaoMunicipal to set
	 */
	public void setInscricaoMunicipal(String inscricaoMunicipal) {
		this.inscricaoMunicipal = inscricaoMunicipal;
	}

	/**
	 * @return the dataInicioAtividade
	 */
	public Date getDataInicioAtividade() {
		return dataInicioAtividade;
	}

	/**
	 * @param dataInicioAtividade
	 *            the dataInicioAtividade to set
	 */
	public void setDataInicioAtividade(Date dataInicioAtividade) {
		this.dataInicioAtividade = dataInicioAtividade;
	}

	/**
	 * @return the naturezaJuridica
	 */
	public NaturezaJuridica getNaturezaJuridica() {
		return naturezaJuridica;
	}

	/**
	 * @param naturezaJuridica
	 *            the naturezaJuridica to set
	 */
	public void setNaturezaJuridica(NaturezaJuridica naturezaJuridica) {
		this.naturezaJuridica = naturezaJuridica;
	}

	/**
	 * @return the cnaeFiscal
	 */
	public String getCnaeFiscal() {
		return cnaeFiscal;
	}

	/**
	 * @param cnaeFiscal
	 *            the cnaeFiscal to set
	 */
	public void setCnaeFiscal(String cnaeFiscal) {
		this.cnaeFiscal = cnaeFiscal;
	}

	/**
	 * @return the identificacaoEstrangeira
	 */
	public String getIdentificacaoEstrangeira() {
		return identificacaoEstrangeira;
	}

	/**
	 * @param identificacaoEstrangeira
	 *            the identificacaoEstrangeira to set
	 */
	public void setIdentificacaoEstrangeira(String identificacaoEstrangeira) {
		this.identificacaoEstrangeira = identificacaoEstrangeira;
	}

	/**
	 * @return the tipoIdentificacaoEstrangeira
	 */
	public String getTipoIdentificacaoEstrangeira() {
		return tipoIdentificacaoEstrangeira;
	}

	/**
	 * @param tipoIdentificacaoEstrangeira
	 *            the tipoIdentificacaoEstrangeira to set
	 */
	public void setTipoIdentificacaoEstrangeira(
			String tipoIdentificacaoEstrangeira) {
		this.tipoIdentificacaoEstrangeira = tipoIdentificacaoEstrangeira;
	}

	/**
	 * @return the simplesNacional
	 */
	public Integer getSimplesNacional() {
		return simplesNacional;
	}

	/**
	 * @param simplesNacional
	 *            the simplesNacional to set
	 */
	public void setSimplesNacional(Integer simplesNacional) {
		this.simplesNacional = simplesNacional;
	}

	public String getNomePessoa() {
		return this.getRazaoSocial();
	}

	public String getNumeroIdentificacao() {
		return this.getNumCnpjIdentificacao();
	}

	public String getNumCnpjIdentificacao() {
		if (this.cnpj != null) {
			return this.cnpj;
		} else {
			return this.identificacaoEstrangeira;
		}
	}

	public SituacaoPessoaJuridica getSituacaoPessoaJuridica() {
		return situacaoPessoaJuridica;
	}

	public void setSituacaoPessoaJuridica(SituacaoPessoaJuridica situacaoPessoaJuridica) {
		this.situacaoPessoaJuridica = situacaoPessoaJuridica;
	}

	public PorteEmpresa getPorteEmpresa() {
		return porteEmpresa;
	}

	public void setPorteEmpresa(PorteEmpresa porteEmpresa) {
		this.porteEmpresa = porteEmpresa;
	}

	@Override
	public void setNomePessoa(String nome) {
		this.razaoSocial = nome;
		
	}
	
	public boolean isDeDireitoPublico(){
		if (naturezaJuridica != null && naturezaJuridica.getSigla() != null
				&& naturezaJuridica.getSigla().equalsIgnoreCase("DIPU")) {
			return true;
		}
		return false;
	}

	public Boolean getPermitirVerCarsCadastrante() {
		return permitirVerCarsCadastrante;
	}

	public void setPermitirVerCarsCadastrante(Boolean permitirVerCarsCadastrante) {
		this.permitirVerCarsCadastrante = permitirVerCarsCadastrante;
	}
}
