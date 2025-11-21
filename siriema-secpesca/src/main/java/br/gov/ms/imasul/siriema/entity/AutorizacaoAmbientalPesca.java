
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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.SituacaoAutorizacaoPesca;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "AutorizacaoAmbientalPesca.findAllByRequerente", query = "Select a From AutorizacaoAmbientalPesca a Where a.requerente = :requerente Order by a.id desc"),
	@NamedQuery(name = "AutorizacaoAmbientalPesca.findAllBySituacaoPendente", query = "Select a From AutorizacaoAmbientalPesca a Where a.situacao = :situacao or a.situacao = :situacaoAtiva"),
	@NamedQuery(name = "AutorizacaoAmbientalPesca.findAllByModalidadePeriodo", query = "Select a From AutorizacaoAmbientalPesca a Where a.modalidadePeriodo = :modalidadePeriodo"),
	@NamedQuery(name = "AutorizacaoAmbientalPesca.findByCodigoSegurancaSituacao", query = "Select a From AutorizacaoAmbientalPesca a Where a.codigoSeguranca = :codigoSeguranca and a.situacao = :situacaoAtiva"),
	@NamedQuery(name = "AutorizacaoAmbientalPesca.findAllBySituacaoVencida", query = "Select a From AutorizacaoAmbientalPesca a Where a.situacao = :situacao and a.dataExpedicao between :dataInicio and :dataFim"),
	@NamedQuery(name = "AutorizacaoAmbientalPesca.findAllBySituacaoAndBoletoPago", query ="Select a From AutorizacaoAmbientalPesca a Where a.situacao in :situacaoAutorizacao and a.boleto.situacaoBoleto in :situacaoBoleto And a.dataExpedicao > :dataLimiteVerificacao"),
	@NamedQuery(name = "AutorizacaoAmbientalPesca.findAllBySituacaoAndDataVencimento", query ="Select a From AutorizacaoAmbientalPesca a Where a.situacao in :situacao and a.dataVencimento < :dataVencimento"),
})
@Table(name = "f_AutorizacaoAmbientalPesca")
public class AutorizacaoAmbientalPesca extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 *  Valor da autorização ambiental de pesca para a impressão na guia de recolhimento.
	 */
	private Double valorAutorizacao;
		
	/**
	 *  Data de autorização ambiental de pesca amadora/desportiva. Atualizada automaticamente no momento da criação da autorização.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAutorizacao;
		
	/**
	 *  Data da expedição da autorização ambiental de pesca amadora/desportiva. Atualizada automaticamente pelo sistema a cada nova autorização solicitada pelo requerente.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataExpedicao;
		
	/**
	 *  Data de vencimento da autorização ambiental de pesca amadora/desportiva. Atualizada automaticamente com base no período e na data de autorização de pesca, data utilizada para o controle da situação da autorização ambiental de pesca ativar, Pendente, Venciada ou Cancelada.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimento;
		
	/**
	 * Código de Segurança gerado automaticamente pelo sistema para representação única da Autorização de Pesca Amadora.
	 */
	private String codigoSeguranca;
	
	/**
	 * Sinalizador que indica se a pessoa é aposentada ou idosa.
	 */
	private Boolean aposentadoIdoso = false;
	
	/**
	 * Referência da Autorização Ambiental de Pesca com a entidade Boleto.
	 */
	@JoinColumn(name = "boleto_id")
	@OneToOne(targetEntity = Boleto.class, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	public Boleto boleto;
				
	/**
	 * Autorização Ambiental de Pesca com referência a Modalidade por Período de Pesca.
	 */
	@JoinColumn(name = "modalidadePeriodo_id")
	@ManyToOne(targetEntity = ModalidadePeriodo.class)
	public ModalidadePeriodo modalidadePeriodo;
				
	/**
	 * Referência da Autorização Ambiental de Pesca com a entidade Pessoa.
	 */
	@JoinColumn(name = "requerente_id")
	@ManyToOne(targetEntity = Pessoa.class)
	public Pessoa requerente;
				
	/**
	 * Situação da Autorização Ambiental de Pesca dependente da Autorização de Pesca.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	public SituacaoAutorizacaoPesca situacao;
				
	/**
	 * 
	 */
	public Double getValorAutorizacao() {
		return this.valorAutorizacao;
	}

	/**
	 * 
	 */
	public void setValorAutorizacao(Double valorAutorizacao) {
		this.valorAutorizacao = valorAutorizacao;
	}
		
	/**
	 * 
	 */
	public Date getDataAutorizacao() {
		return this.dataAutorizacao;
	}

	/**
	 * 
	 */
	public void setDataAutorizacao(Date dataAutorizacao) {
		this.dataAutorizacao = dataAutorizacao;
	}
		
	/**
	 * 
	 */
	public Date getDataExpedicao() {
		return this.dataExpedicao;
	}

	/**
	 * 
	 */
	public void setDataExpedicao(Date dataExpedicao) {
		this.dataExpedicao = dataExpedicao;
	}
		
	/**
	 * 
	 */
	public Date getDataVencimento() {
		return this.dataVencimento;
	}

	/**
	 * 
	 */
	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}
		
	/**
	 * 
	 */
	public Boleto getBoleto() {
		return this.boleto;
	}

	/**
	 * 
	 */
	public void setBoleto(Boleto boleto) {
		this.boleto = boleto;
	}
					
	/**
	 * 
	 */
	public ModalidadePeriodo getModalidadePeriodo() {
		return this.modalidadePeriodo;
	}

	/**
	 * 
	 */
	public void setModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) {
		this.modalidadePeriodo = modalidadePeriodo;
	}
					
	/**
	 * 
	 */
	public Pessoa getRequerente() {
		return this.requerente;
	}

	/**
	 * 
	 */
	public void setRequerente(Pessoa requerente) {
		this.requerente = requerente;
	}
					
	/**
	 * 
	 */
	public SituacaoAutorizacaoPesca getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoAutorizacaoPesca situacao) {
		this.situacao = situacao;
	}
					
	/**
	 * 
	 */
	@OneToMany(mappedBy = "autorizacaoAmbientalPesca", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<MunicipioAutorizacaoPesca> municipioAutorizacaoPescas = new ArrayList<MunicipioAutorizacaoPesca>();
	
	/**
	 * 
	 */
	public List<MunicipioAutorizacaoPesca> getMunicipioAutorizacaoPescas() {
		return municipioAutorizacaoPescas;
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

	/**
	 * @param municipioAutorizacaoPescas the municipioAutorizacaoPescas to set
	 */
	public void setMunicipioAutorizacaoPescas(
			List<MunicipioAutorizacaoPesca> municipioAutorizacaoPescas) {
		this.municipioAutorizacaoPescas = municipioAutorizacaoPescas;
	}

	public Boolean getAposentadoIdoso() {
		return aposentadoIdoso;
	}

	public void setAposentadoIdoso(Boolean aposentadoIdoso) {
		this.aposentadoIdoso = aposentadoIdoso;
	}
	
	
}