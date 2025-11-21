package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.SituacaoLicenca;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table( name = "f_licenca" )
@AttributeOverride(name = "id", column = @Column(name = "pkLicenca"))
@NamedQueries({
	@NamedQuery(name = "Licenca.findAllByProcesso", query = "Select licenca From Licenca licenca where licenca.processo = :processo and licenca.situacao = :situacao"),
	@NamedQuery(name = "Licenca.findAllByProcessoAndSituacao", query = "Select licenca From Licenca licenca where licenca.processo = :processo and licenca.situacao IN :situacoes"),
	@NamedQuery(name = "Licenca.findUltimaLicencaByProcesso", query = "Select licenca From Licenca licenca where licenca.processo = :processo "
			+ "and licenca.situacao IN :situacoes and licenca.id = (Select MAX(licenca2.id) From Licenca licenca2 where licenca2.processo = :processo and licenca2.situacao IN :situacoes)"),
	@NamedQuery(name = "Licenca.findAllByRequerente", query = "SELECT licenca FROM Licenca licenca WHERE EXISTS" +
			"(SELECT pp FROM PessoaProcesso pp WHERE pp.processo = licenca.processo AND pp.pessoa = :pessoa AND pp.papel.nome = 'REQUERENTE') " +
			"ORDER BY licenca.numero, licenca.dataExpedicao"),
	@NamedQuery(name = "Licenca.findAllByProcessos", query = "SELECT licenca FROM Licenca licenca WHERE licenca.processo.id IN :processos ORDER BY licenca.numero, licenca.dataExpedicao "),
	@NamedQuery(name = "Licenca.findAll", query = "SELECT licenca FROM Licenca licenca "),
	@NamedQuery(name = "Licenca.findLicencaByCodigoSeguranca", query = "Select licenca From Licenca licenca where licenca.codigoSeguranca = :codigoSeguranca"),
	@NamedQuery(name = "Licenca.findAllByPkProcesso", query = "Select licenca From Licenca licenca where licenca.processo.id =:pkprocesso ORDER BY licenca.numero")
})
public class Licenca extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Número da licença.
	 */
	private Integer numero;

	/**
	 * Data de expedição da licença.
	 */
	@SQLDate(message = "Data de Expedição - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataExpedicao;

	@Transient
	private String identificador;

	/**
	 * Data de registro da licença.
	 */
	@SQLDate(message = "Data de Registro - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRegistro;

	/**
	 * Relatório modelo da liceça
	 */
	@ManyToOne(targetEntity = Relatorio.class)
	@JoinColumn(name = "fkrelatorio")
	private Relatorio relatorio;

	/**
	 * Situação da licença.
	 */
	@Column(name = "situacao")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoLicenca situacao;

	/**
	 * Data de validade da licença.
	 */
	@SQLDate(message = "Data de Validade - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataValidade;

	/**
	 * Quantidade de anos válidos da licença.
	 */
	private Integer anoValidade;

	/**
	 * Se o processo possui Unidade de Conservação Estadual.
	 */
	private Integer unidadeEstadual;

	/**
	 * Número do processo no SPI.
	 */
	@Column(length = 80)
	private String spi;

	/**
	 * 
	 */
	@Lob
	private String observacoes;

	/**
	 * 
	 */
	@Lob
	private String motivoCancelamento;

	@Lob
	private String motivoSuspensao;

	/**
	 * Número do processo.
	 */
	@Column(length = 80)
	private String numeroProcesso;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkprocesso")
	private Processo processo;

	@Column(insertable = false, updatable = false)
	private String numeracaoAnual;

	/**
	 * Código de Segurança de Impressão da Licença.
	 */
	private String codigoSeguranca;

	@Transient
	private boolean adicionadoAPauta;



	public Licenca() {
		this.situacao = SituacaoLicenca.RASCUNHO;
		this.dataRegistro = new Date();
	}
	
	public Licenca(Processo processo) {
		this();
		this.processo = processo;
		this.numeroProcesso = processo.getNumero();
	}

	/**
	 * @return the pkLicenca
	 */
	public Integer getPkLicenca() {
		return id;
	}

	/**
	 * @param pkLicenca the pkLicenca to set
	 */
	public void setPkLicenca(Integer pkLicenca) {
		this.id = pkLicenca;
	}

	/**
	 * @return the numero
	 */
	public Integer getNumero() {
		return numero;
	}

	/**
	 * @param numero the numero to set
	 */
	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	/**
	 * @return the dataExpedicao
	 */
	public Date getDataExpedicao() {
		return dataExpedicao;
	}

	/**
	 * @param dataExpedicao the dataExpedicao to set
	 */
	public void setDataExpedicao(Date dataExpedicao) {
		this.dataExpedicao = dataExpedicao;
	}

	/**
	 * @return the dataRegistro
	 */
	public Date getDataRegistro() {
		return dataRegistro;
	}

	/**
	 * @param dataRegistro the dataRegistro to set
	 */
	public void setDataRegistro(Date dataRegistro) {
		this.dataRegistro = dataRegistro;
	}

	/**
	 * @return the relatorio
	 */
	public Relatorio getRelatorio() {
		return relatorio;
	}

	/**
	 * @param relatorio the relatorio to set
	 */
	public void setRelatorio(Relatorio relatorio) {
		this.relatorio = relatorio;
	}

	/**
	 * @return the situacao
	 */
	public SituacaoLicenca getSituacao() {
		return situacao;
	}

	/**
	 * @param situacao the situacao to set
	 */
	public void setSituacao(SituacaoLicenca situacao) {
		this.situacao = situacao;
	}

	/**
	 * @return the dataValidade
	 */
	public Date getDataValidade() {
		return dataValidade;
	}

	/**
	 * @param dataValidade the dataValidade to set
	 */
	public void setDataValidade(Date dataValidade) {
		this.dataValidade = dataValidade;
	}

	/**
	 * @return the anoValidade
	 */
	public Integer getAnoValidade() {
		return anoValidade;
	}

	/**
	 * @param anoValidade the anoValidade to set
	 */
	public void setAnoValidade(Integer anoValidade) {
		this.anoValidade = anoValidade;
	}

	/**
	 * @return the unidadeEstadual
	 */
	public Integer getUnidadeEstadual() {
		return unidadeEstadual;
	}

	/**
	 * @param unidadeEstadual the unidadeEstadual to set
	 */
	public void setUnidadeEstadual(Integer unidadeEstadual) {
		this.unidadeEstadual = unidadeEstadual;
	}

	/**
	 * @return the spi
	 */
	public String getSpi() {
		return spi;
	}

	/**
	 * @param spi the spi to set
	 */
	public void setSpi(String spi) {
		this.spi = spi;
	}

	/**
	 * @return the observacoes
	 */
	public String getObservacoes() {
		return observacoes;
	}

	/**
	 * @param observacoes the observacoes to set
	 */
	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}

	/**
	 * @return the numeroProcesso
	 */
	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	/**
	 * @param numeroProcesso the numeroProcesso to set
	 */
	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

	/**
	 * @return the processo
	 */
	public Processo getProcesso() {
		return processo;
	}

	/**
	 * @param processo the processo to set
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}
	

	public String getNumeracaoAnual() {
		return numeracaoAnual;
	}

	/**
	 * @return the codigoSeguranca
	 */
	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	/**
	 * @param codigoSeguranca the codigoSeguranca to set
	 */
	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public String getMotivoCancelamento() {
		return motivoCancelamento;
	}

	public void setMotivoCancelamento(String motivoCancelamento) {
		this.motivoCancelamento = motivoCancelamento;
	}

	/**
	 * @return the identificador
	 */
	public String getIdentificador() {
		String sigla = "";
		if(getProcesso() != null && getProcesso().getTipoProcesso() != null && getProcesso().getTipoProcesso().getSigla() != null){
			sigla = getProcesso().getTipoProcesso().getSigla();
		}
		String num = "";
		if(getNumero() != null){
			num = String.valueOf(getNumero());
		}
		String ano = "";
		if(getDataExpedicao() != null){
			Calendar calDataExpedicao = Calendar.getInstance();
			calDataExpedicao.setTime(getDataExpedicao());
			ano = String.valueOf(calDataExpedicao.get(Calendar.YEAR));
		}
		return sigla + " " + num + "/" +ano;
	}

	/**
	 * @param identificador the identificador to set
	 */
	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}
	
	/**
	 * 
	 */
	@OneToMany(mappedBy = "licenca", cascade = { CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE, CascadeType.REMOVE })
	private List<CondicionanteEspecifica> condicionanteEspecificas = new ArrayList<CondicionanteEspecifica>();
	
	/**
	 * 
	 */
	public List<CondicionanteEspecifica> getCondicionanteEspecificas() {
		return condicionanteEspecificas;
	}
		
	/**
	 * 
	 */
	@OneToMany(mappedBy = "licenca", cascade = { CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE, CascadeType.REMOVE })
	private List<LicencaCondicionanteGeral> licencaCondicionanteGerais = new ArrayList<LicencaCondicionanteGeral>();
	
	/**
	 * 
	 */
	public List<LicencaCondicionanteGeral> getLicencaCondicionanteGerais() {
		return licencaCondicionanteGerais;
	}

	public String getMotivoSuspensao() {
		return motivoSuspensao;
	}

	public void setMotivoSuspensao(String motivoSuspensao) {
		this.motivoSuspensao = motivoSuspensao;
	}


	public boolean isAdicionadoAPauta() {
		return adicionadoAPauta;
	}

	public void setAdicionadoAPauta(boolean adicionadoAPauta) {
		this.adicionadoAPauta = adicionadoAPauta;
	}
}