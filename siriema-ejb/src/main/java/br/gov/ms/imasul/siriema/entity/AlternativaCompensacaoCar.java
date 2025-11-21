package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.RazaoCancelamentoCompensacao;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoTemporariedadeTCRAE;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import java.util.Date;

/**
 * 
 */
@Entity
@Table(name = "f_AlternativaCompensacaoCar")
@NamedQueries({
	@NamedQuery(name = "AlternativaCompensacaoCar.findAllByCAR", query = "Select a1 From AlternativaCompensacaoCar a1 Where a1.car = :cAR"),
	@NamedQuery(name = "AlternativaCompensacaoCar.findAllByCARAndCARCompensacao", query = "Select a1 From AlternativaCompensacaoCar a1 Where a1.car = :car and a1.carCompensacao = :carCompensacao"),
	@NamedQuery(name = "AlternativaCompensacaoCar.findAllByCARCompensacao", query = "Select a1 From AlternativaCompensacaoCar a1 Where a1.carCompensacao = :carCompensacao"),
	@NamedQuery(name = "AlternativaCompensacaoCar.findAllByCARAndTipo", query = "Select a1 From AlternativaCompensacaoCar a1 Where a1.car = :cAR And a1.tipoAlternativaCompensacaoCar = :tipo"),
	@NamedQuery(name = "AlternativaCompensacaoCar.findAllByCARAndTipoAndCarCompensacaoNaoAprovado", 
		query = "Select a1 From AlternativaCompensacaoCar a1 Where a1.car = :cAR And a1.tipoAlternativaCompensacaoCar = :tipo And a1.carCompensacao.situacaoCar != :situacaoCarCompensacao"),
	@NamedQuery(name = "AlternativaCompensacaoCar.findAlternativasCompensacaoCarComSolicitacaoCancelamentoCompensacoes",
		query = "      select mc.alternativaCompensacao "+
				"      from MovimentacaoCompensacao mc join "+
				"      mc.transacaoMovimentacaoCompensacao tmc join tmc.solicitacaoCancelamentoTCRAE sct"+
				"      where mc.carDestino = :car"+
				"      and mc.alternativaCompensacao is not null"+
				"      and sct.situacaoSolicitacaoCancelamentoTCRAE = br.gov.ms.imasul.siriema.domain.SituacaoSolicitacaoCancelamentoTCRAE.ENVIADA " +
			"      and mc.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO "),
	@NamedQuery(name = "AlternativaCompensacaoCar.findAllByCARAndUnidadeConservacao", query = "Select a1 From AlternativaCompensacaoCar a1 Where a1.car = :car And a1.unidadeConservacao is not null")
})
public class AlternativaCompensacaoCar extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Quantidade de cotas que será utilizada na compensação.
	 */
	private Double quantidadeCotas;
		
	/**
	 * Tamanho da Área em hectare (ha).
	 */
	private Double tamanhoArea;
	
	/**
	 * Certidão de Habilitação de Imóvel para Compensação de Reserva Legal.
	 */
	private String certidaoHabilitacao;
		
	/**
	 * Aquele que pede as cotas.
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR car;
				
	/**
	 * Aquele que doa as cotas.
	 */
	@JoinColumn(name = "carCompensacao_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR carCompensacao;
				
	/**
	 * 
	 */
	@Column(name = "tipoAlternativaCompensacaoCar_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar;
				
	/**
	 * 
	 */
	@JoinColumn(name = "unidadeConservacao_id")
	@ManyToOne(targetEntity = UnidadeConservacao.class)
	private UnidadeConservacao unidadeConservacao;
	/**
	 *
	 */

	private Integer duracao;

	@Column(name = "tipoTemporariedadeTcrae_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE;
	
	/**
	 * 
	 */
	@JoinColumn(name = "bioma_id")
	@ManyToOne(targetEntity = Bioma.class)
	private Bioma bioma;

	@Transient
	private TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao;

	@Transient
	private String arquivoTermoCompensacaoReserva;

	@Transient
	private String arquivoSolicitacaoCancelamento;

	@Transient
	private RazaoCancelamentoCompensacao razaoCancelamentoCompensacao;

	public Bioma getBioma() {
		return bioma;
	}

	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
	}

	public Double getQuantidadeCotas() {
		return quantidadeCotas;
	}

	public void setQuantidadeCotas(Double quantidadeCotas) {
		this.quantidadeCotas = quantidadeCotas;
	}

	/**
	 * 
	 */
	public Double getTamanhoArea() {
		return this.tamanhoArea;
	}

	/**
	 * 
	 */
	public void setTamanhoArea(Double tamanhoArea) {
		this.tamanhoArea = tamanhoArea;
	}
		
	/**
	 * 
	 */
	public CAR getCAR() {
		return this.car;
	}

	/**
	 * 
	 */
	public void setCAR(CAR cAR) {
		this.car = cAR;
	}
					
	/**
	 * 
	 */
	public CAR getCarCompensacao() {
		return this.carCompensacao;
	}

	/**
	 * 
	 */
	public void setCarCompensacao(CAR carCompensacao) {
		this.carCompensacao = carCompensacao;
	}
					
	/**
	 * 
	 */
	public TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar() {
		return this.tipoAlternativaCompensacaoCar;
	}

	/**
	 * 
	 */
	public void setTipoAlternativaCompensacaoCar(TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		this.tipoAlternativaCompensacaoCar = tipoAlternativaCompensacaoCar;
	}
					
	/**
	 * 
	 */
	public UnidadeConservacao getUnidadeConservacao() {
		return this.unidadeConservacao;
	}

	/**
	 * 
	 */
	public void setUnidadeConservacao(UnidadeConservacao unidadeConservacao) {
		this.unidadeConservacao = unidadeConservacao;
	}
	
	/**
	 * 
	 */
	public String getCertidaoHabilitacao() {
		return certidaoHabilitacao;
	}

	/**
	 * 
	 */
	public void setCertidaoHabilitacao(String certidaoHabilitacao) {
		this.certidaoHabilitacao = certidaoHabilitacao;
	}

	public void setDuracao(Integer duracao) {
		this.duracao = duracao;
	}
	public Integer getDuracao(){
		return duracao;
	}

	public void setTipoTemporariedadeTCRAE(TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE) {
		this.tipoTemporariedadeTCRAE = tipoTemporariedadeTCRAE;
	}

	public TipoTemporariedadeTCRAE getTipoTemporariedadeTCRAE() {
		return tipoTemporariedadeTCRAE;
	}

	public String getArquivoSolicitacaoCancelamento() {
		return arquivoSolicitacaoCancelamento;
	}

	public void setArquivoSolicitacaoCancelamento(String arquivoSolicitacaoCancelamento) {
		this.arquivoSolicitacaoCancelamento = arquivoSolicitacaoCancelamento;
	}

	public String getArquivoTermoCompensacaoReserva() {
		return arquivoTermoCompensacaoReserva;
	}

	public void setArquivoTermoCompensacaoReserva(String arquivoTermoCompensacaoReserva) {
		this.arquivoTermoCompensacaoReserva = arquivoTermoCompensacaoReserva;
	}
	public TransacaoMovimentacaoCompensacao getTransacaoMovimentacaoCompensacao() {
		return transacaoMovimentacaoCompensacao;
	}

	public void setTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
		this.transacaoMovimentacaoCompensacao = transacaoMovimentacaoCompensacao;
	}

	public RazaoCancelamentoCompensacao getRazaoCancelamentoCompensacao() {
		return razaoCancelamentoCompensacao;
	}

	public void setRazaoCancelamentoCompensacao(RazaoCancelamentoCompensacao razaoCancelamentoCompensacao) {
		this.razaoCancelamentoCompensacao = razaoCancelamentoCompensacao;
	}
}
		