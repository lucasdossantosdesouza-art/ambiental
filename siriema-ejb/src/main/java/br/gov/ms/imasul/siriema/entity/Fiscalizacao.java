package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.SituacaoFiscalizacao;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Fiscalizações ambientais realizadas no estado.
 */
@Entity
@Table(name = "f_Fiscalizacao")
public class Fiscalizacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Transient
	private Integer latGrau;
	@Transient
	private Integer latMin;
	@Transient
	private Double latSeg;
	@Transient
	private Integer longGrau;
	@Transient
	private Integer longMin;
	@Transient
	private Double longSeg;
	
	
	/**
	 * Número de identificação da Fiscalização.Esse número é gerado e atribuído automaticamente pelo sistema no momento da criação da Fiscalização seguindo formatação FC20XX/00000X.
	 */
	private String numero;
	
	/**
	 * Número da Licença Ambiental fiscalizada, quando ela não foi emitida pelo SIRIEMA.
	 */
	private String numeroLicenca;
	
		
	/**
	 * Data e hora de realização da Fiscalizacao.
	 */
	@SQLDate(message = "Data/Hora da Fiscalização - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraRealizacao;
		
	/**
	 * Contato na ocasião da Vistoria.
	 */
	private String contatoOcasiao;
		
	/**
	 * Cargo da Pessoa de contato na ocasião da vistoria.
	 */
	private String cargoOcasiao;
		
	/**
	 * Telefone da Pessoa de contato na ocasião da vistoria.
	 */
	private String telefoneOcasiao;
	
	/**
	 * Descrito do local onde foi realizada a Fiscalização.
	 */
	private String descritivoLocal;
		
	/**
	 * Latitude do Local da Fiscalização.
	 */
	private String latitude;
		
	/**
	 * Longitude do Local da Fiscalização.
	 */
	private String longitude;

	private String empreendimentoNome;

	private String imovelNome;

	/**
	 * Empreendimento alvo da Fiscalização.
	 */
	@JoinColumn(name = "empreendimentoFiscalizado_id")
	@ManyToOne(targetEntity = Empreendimento.class)
	private Empreendimento empreendimentoFiscalizado;
				
	/**
	 * Imóvel alvo da Fiscalização.
	 */
	@JoinColumn(name = "imovelFiscalizado_id")
	@ManyToOne(targetEntity = Imovel.class)
	private Imovel imovelFiscalizado;
				
	/**
	 * Licença Ambiental alvo da Fiscalização.
	 */
	@JoinColumn(name = "licencaFiscalizada_id")
	@ManyToOne(targetEntity = Licenca.class)
	private Licenca licencaFiscalizada;
				
	/**
	 * Município em que foi realizada a Fiscalização.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
				
	/**
	 * Órgão Responsável pela Fiscalização.
	 */
	@JoinColumn(name = "orgaoFiscalizador_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgaoFiscalizador;
				
	/**
	 * Pessoa, Fisíca ou Jurídica, alvo da Fiscalização.
	 */
	@JoinColumn(name = "pessoaFiscalizada_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoaFiscalizada;
				
	/**
	 * Projeção utilizada juntamente com a Latitude e Longitude do local da Fiscalização.
	 */
	@JoinColumn(name = "projecao_id")
	@ManyToOne(targetEntity = Projecao.class)
	private Projecao projecao;
				
	/**
	 * Situação da Fiscalização.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoFiscalizacao situacao;
				
	/**
	 * Centro de Informação do ÓRGÃO AMBIENTAL que realizou a Fiscalização.
	 */
	@JoinColumn(name = "centroInformacao_id")
	@ManyToOne(targetEntity = CentroInformacao.class)
	private CentroInformacao centroInformacao;
	
	/**
	 * 
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 * 
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}
		
	/**
	 * 
	 */
	public String getNumeroLicenca() {
		return this.numeroLicenca;
	}

	/**
	 * 
	 */
	public void setNumeroLicenca(String numeroLicenca) {
		this.numeroLicenca = numeroLicenca;
	}
	
	/**
	 * 
	 */
	public Date getDataHoraRealizacao() {
		return this.dataHoraRealizacao;
	}

	/**
	 * 
	 */
	public void setDataHoraRealizacao(Date dataHoraRealizacao) {
		this.dataHoraRealizacao = dataHoraRealizacao;
	}
		
	/**
	 * 
	 */
	public String getContatoOcasiao() {
		return this.contatoOcasiao;
	}

	/**
	 * 
	 */
	public void setContatoOcasiao(String contatoOcasiao) {
		this.contatoOcasiao = contatoOcasiao;
	}
	
	/**
	 * 
	 */
	public String getCargoOcasiao() {
		return this.cargoOcasiao;
	}

	/**
	 * 
	 */
	public void setCargoOcasiao(String cargoOcasiao) {
		this.cargoOcasiao = cargoOcasiao;
	}
		
	/**
	 * 
	 */
	public String getTelefoneOcasiao() {
		return this.telefoneOcasiao;
	}

	/**
	 * 
	 */
	public void setTelefoneOcasiao(String telefoneOcasiao) {
		this.telefoneOcasiao = telefoneOcasiao;
	}
		
	/**
	 * 
	 */
	public String getDescritivoLocal() {
		return this.descritivoLocal;
	}

	/**
	 * 
	 */
	public void setDescritivoLocal(String descritivoLocal) {
		this.descritivoLocal = descritivoLocal;
	}
		
	/**
	 * 
	 */
	public String getLatitude() {
		return this.latitude;
	}

	/**
	 * 
	 */
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}
		
	/**
	 * 
	 */
	public String getLongitude() {
		return this.longitude;
	}

	/**
	 * 
	 */
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}
		
	/**
	 * 
	 */
	public Empreendimento getEmpreendimentoFiscalizado() {
		return this.empreendimentoFiscalizado;
	}

	/**
	 * 
	 */
	public void setEmpreendimentoFiscalizado(Empreendimento empreendimentoFiscalizado) {
		this.empreendimentoFiscalizado = empreendimentoFiscalizado;
	}
					
	/**
	 * 
	 */
	public Imovel getImovelFiscalizado() {
		return this.imovelFiscalizado;
	}

	/**
	 * 
	 */
	public void setImovelFiscalizado(Imovel imovelFiscalizado) {
		this.imovelFiscalizado = imovelFiscalizado;
	}
					
	/**
	 * 
	 */
	public Licenca getLicencaFiscalizada() {
		return this.licencaFiscalizada;
	}

	/**
	 * 
	 */

	public void setLicencaFiscalizada(Licenca licencaFiscalizada) {
		this.licencaFiscalizada = licencaFiscalizada;
	}
					
	/**
	 * 
	 */
	public Municipio getMunicipio() {
		return this.municipio;
	}

	/**
	 * 
	 */
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}
					
	/**
	 * 
	 */
	public Orgao getOrgaoFiscalizador() {
		return this.orgaoFiscalizador;
	}

	/**
	 * 
	 */
	public void setOrgaoFiscalizador(Orgao orgaoFiscalizador) {
		this.orgaoFiscalizador = orgaoFiscalizador;
	}
					
	/**
	 * 
	 */
	public Pessoa getPessoaFiscalizada() {
		return this.pessoaFiscalizada;
	}

	/**
	 * 
	 */
	public void setPessoaFiscalizada(Pessoa pessoaFiscalizada) {
		this.pessoaFiscalizada = pessoaFiscalizada;
	}
					
	/**
	 * 
	 */
	public Projecao getProjecao() {
		return this.projecao;
	}

	/**
	 * 
	 */
	public void setProjecao(Projecao projecao) {
		this.projecao = projecao;
	}
					
	/**
	 * 
	 */
	public SituacaoFiscalizacao getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoFiscalizacao situacao) {
		this.situacao = situacao;
	}
					
	/**
	 * Entidade que representa os Laudos de Constatação emitidos.
	 */
	@OneToMany(mappedBy = "fiscalizacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<LaudoConstatacao> laudoConstatacoes = new ArrayList<LaudoConstatacao>();
	
	/**
	 * 
	 */
	public List<LaudoConstatacao> getLaudoConstatacoes() {
		return laudoConstatacoes;
	}

	/**
	 * @return the latGrau
	 */
	public Integer getLatGrau() {
		return latGrau;
	}

	/**
	 * @param latGrau the latGrau to set
	 */
	public void setLatGrau(Integer latGrau) {
		this.latGrau = latGrau;
	}

	/**
	 * @return the latMin
	 */
	public Integer getLatMin() {
		return latMin;
	}

	/**
	 * @param latMin the latMin to set
	 */
	public void setLatMin(Integer latMin) {
		this.latMin = latMin;
	}

	/**
	 * @return the latSeg
	 */
	public Double getLatSeg() {
		return latSeg;
	}

	/**
	 * @param latSeg the latSeg to set
	 */
	public void setLatSeg(Double latSeg) {
		this.latSeg = latSeg;
	}

	/**
	 * @return the longGrau
	 */
	public Integer getLongGrau() {
		return longGrau;
	}

	/**
	 * @param longGrau the longGrau to set
	 */
	public void setLongGrau(Integer longGrau) {
		this.longGrau = longGrau;
	}

	/**
	 * @return the longMin
	 */
	public Integer getLongMin() {
		return longMin;
	}

	/**
	 * @param longMin the longMin to set
	 */
	public void setLongMin(Integer longMin) {
		this.longMin = longMin;
	}

	/**
	 * @return the longSeg
	 */
	public Double getLongSeg() {
		return longSeg;
	}

	/**
	 * @param longSeg the longSeg to set
	 */
	public void setLongSeg(Double longSeg) {
		this.longSeg = longSeg;
	}

	public String getEmpreendimentoNome() {
		return empreendimentoNome;
	}

	public void setEmpreendimentoNome(String empreendimentoNome) {
		this.empreendimentoNome = empreendimentoNome;
	}

	public String getImovelNome() {
		return imovelNome;
	}

	public void setImovelNome(String imovelNome) {
		this.imovelNome = imovelNome;
	}

	/**
	 * 
	 */
	public CentroInformacao getCentroInformacao() {
		return this.centroInformacao;
	}

	/**
	 * 
	 */
	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}
	
	/**
	 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL que realizaram a Fiscalização.
	 */
	@OneToMany(mappedBy = "fiscalizacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<FiscalizacaoTecnico> fiscalizacaoTecnicos = new ArrayList<FiscalizacaoTecnico>();
	
	/**
	 * 
	 */
	public List<FiscalizacaoTecnico> getFiscalizacaoTecnicos() {
		return fiscalizacaoTecnicos;
	}

	/**
	 * @param fiscalizacaoTecnicos the fiscalizacaoTecnicos to set
	 */
	public void setFiscalizacaoTecnicos(
			List<FiscalizacaoTecnico> fiscalizacaoTecnicos) {
		this.fiscalizacaoTecnicos = fiscalizacaoTecnicos;
	}
}
