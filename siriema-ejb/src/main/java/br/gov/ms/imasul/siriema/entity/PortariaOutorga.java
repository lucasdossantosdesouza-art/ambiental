package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.SituacaoPortariaOutorga;
import br.gov.ms.imasul.siriema.domain.TipoPortariaOutorga;
import br.gov.ms.imasul.siriema.domain.TipoRelatorioOutorga;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_PortariaOutorga")
@NamedQueries({
	@NamedQuery(name = "PortariaOutorga.findAllByOutorga", query = "Select a1 From PortariaOutorga a1 Where a1.outorga = :outorga"),
	@NamedQuery(name = "PortariaOutorga.findPortariaHistorico",query= "Select po from PortariaOutorga as po, ProcessoOutorgaDeclaracaoUso as podu, MemoriaCalculoCaptacaoSubterranea mccs"
			+ " where po.outorga = podu.processoOutorga"
			+ " and podu.memoriaCalculoDisponibilidadeHidrica.id = mccs.id"
			+ " and mccs.aquifero = :aquifero"
			+ " and podu.declaracaoUso.tipoPontoInterferencia = :tipoPontoInterferencia"
			+ " and po.situacao = :situacaoPortaria order by po.dataEmissao"),
	@NamedQuery(name = "PortariaOutorga.findLastPortariaByOutorgaAndSituacao",query= "Select po from PortariaOutorga as po"
			+ " Where po.outorga = :outorga and po.situacao = :situacaoPortaria"
			+ " Order by po.id desc")
})
public class PortariaOutorga extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Data de Emissão da Portaria de Outorga.
	 */
	@SQLDate(message = "Data de Emissão - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissao;
		
	/**
	 * Data de Validade da Portaria de Outorga.
	 */
	@SQLDate(message = "Data de Emissão - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataValidade;
	
	/**
	 * Data de Emissão da Portaria de Outorga.
	 */
	@SQLDate(message = "Data de Cancelamento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCancelamento;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRevogacao;

	@Transient
	private boolean temAssinaturaDigital;

	/**
	 * Número da Portaria de Outorga.
	 */
	private String numero;
	
	/**
	 * Prazo de Vigencia.
	 */
	private Integer prazoVigencia;
		
	/**
	 * Portaria de Outorga
	 */
	@JoinColumn(name = "outorga_id")
	@ManyToOne(targetEntity = Outorga.class)
	private Outorga outorga;
				
	/**
	 * Situação da Portaria de Outorga
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoPortariaOutorga situacao;
				
	/**
	 * Tecnico responsável pela impressão da portaria de Outorga.
	 */
	@JoinColumn(name = "tecnico_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa tecnico;
				
	/**
	 * Tipo de Portaria de Outorga
	 */
	@Column(name = "tipo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPortariaOutorga tipo;
	
	@Column(name = "tipoRelatorioOutorga_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoRelatorioOutorga tipoRelatorioOutorga;

	@JoinColumn(name = "referencia_id")
	@ManyToOne(targetEntity = PortariaOutorga.class)
	private PortariaOutorga referencia;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimento;

	private String motivoVencimento;


	@OneToMany(mappedBy = "portariaOutorga", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<AssinaturaDigitalPortariaOutorga> assinaturaDigitalPortariasOutorga = new ArrayList<AssinaturaDigitalPortariaOutorga>();


	/**
	 * Arquivo da Portaria de Outorga Assinada e Digitalizada
	 */
	private String arquivo;
				
	/**
	 *
	 */

	private String codigoSeguranca;
	/**
	 *
	 */


	public Date getDataEmissao() {
		return this.dataEmissao;
	}

	/**
	 * 
	 */
	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}
		
	/**
	 * 
	 */
	public Date getDataValidade() {
		return this.dataValidade;
	}

	/**
	 * 
	 */
	public void setDataValidade(Date dataValidade) {
		this.dataValidade = dataValidade;
	}
		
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
	public Outorga getOutorga() {
		return this.outorga;
	}

	/**
	 * 
	 */
	public void setOutorga(Outorga outorga) {
		this.outorga = outorga;
	}
					
	/**
	 * 
	 */
	public SituacaoPortariaOutorga getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoPortariaOutorga situacao) {
		this.situacao = situacao;
	}
					
	/**
	 * 
	 */
	public Pessoa getTecnico() {
		return this.tecnico;
	}

	/**
	 * 
	 */
	public void setTecnico(Pessoa tecnico) {
		this.tecnico = tecnico;
	}
					
	/**
	 * 
	 */
	public TipoPortariaOutorga getTipo() {
		return this.tipo;
	}

	/**
	 * 
	 */
	public void setTipo(TipoPortariaOutorga tipo) {
		this.tipo = tipo;
	}

	public Integer getPrazoVigencia() {
		return prazoVigencia;
	}

	public void setPrazoVigencia(Integer prazoVigencia) {
		this.prazoVigencia = prazoVigencia;
	}

	public Date getDataCancelamento() {
		return dataCancelamento;
	}

	public void setDataCancelamento(Date dataCancelamento) {
		this.dataCancelamento = dataCancelamento;
	}

	public TipoRelatorioOutorga getTipoRelatorioOutorga() {
		return tipoRelatorioOutorga;
	}

	public void setTipoRelatorioOutorga(TipoRelatorioOutorga tipoRelatorioOutorga) {
		this.tipoRelatorioOutorga = tipoRelatorioOutorga;
	}

	public PortariaOutorga getReferencia() {
		return referencia;
	}

	public void setReferencia(PortariaOutorga referencia) {
		this.referencia = referencia;
	}

	public Date getDataRevogacao() {
		return dataRevogacao;
	}

	public void setDataRevogacao(Date dataRevogacao) {
		this.dataRevogacao = dataRevogacao;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public Date getDataVencimento() {
		return dataVencimento;
	}

	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	public String getMotivoVencimento() {
		return motivoVencimento;
	}

	public void setMotivoVencimento(String motivoVencimento) {
		this.motivoVencimento = motivoVencimento;
	}

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public boolean getTemAssinaturaDigital() {
		return temAssinaturaDigital;
	}

	public void setTemAssinaturaDigital(boolean temAssinaturaDigital) {
		this.temAssinaturaDigital = temAssinaturaDigital;
	}

	public List<AssinaturaDigitalPortariaOutorga> getAssinaturaDigitalPortariasOutorga() {
		return assinaturaDigitalPortariasOutorga;
	}

	public void setAssinaturaDigitalPortariasOutorga(List<AssinaturaDigitalPortariaOutorga> assinaturaDigitalPortariasOutorga) {
		this.assinaturaDigitalPortariasOutorga = assinaturaDigitalPortariasOutorga;
	}
}
