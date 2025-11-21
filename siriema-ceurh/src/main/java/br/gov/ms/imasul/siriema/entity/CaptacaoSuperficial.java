package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.CaptacaoBarramento;
import br.gov.ms.imasul.siriema.domain.FonteCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.domain.MargemCaptacao;

/**
 * Entidade que representa um Ponto de Interferência do tipo Captação Superficial.
 * @author Helton M. Leite
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "CaptacaoSuperficial.findAll", query = "Select cs From CaptacaoSuperficial cs")
})	
@Table(name = "f_CaptacaoSuperficial")
@DiscriminatorValue(value = "super")
public class CaptacaoSuperficial extends Captacao {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Reservatório no qual a captação está sendo realizada. Deve ser preenchido somente quando CaptacaoBarramento = Sim.
	 */
	private String nomeReservatorio;

	/**
	 * Identifica se o Ponto de Interferência de Captação Superficial está captando água de um Barramento.
	 */
	@Column(name = "captacaoBarramento_id")
	@Enumerated(EnumType.ORDINAL)
	private CaptacaoBarramento captacaoBarramento;
		
	/**
	 * Fonte de Captação Superficial do Ponto de Interferência.
	 */
	@Column(name = "fonteCaptacaoSuperficial_id")
	@Enumerated(EnumType.ORDINAL)
	private FonteCaptacaoSuperficial fonteCaptacaoSuperficial;
		
	/**
	 * Margem do Corpo Hídrico no qual o Ponto de Interferêcia se encontra.
	 */
	@Column(name = "margemCaptacao_id")
	@Enumerated(EnumType.ORDINAL)
	private MargemCaptacao margemCaptacao;
	
	/**
	 * Declaração de uso que indica o barramento ao qual é feita a captação
	 */
	@JoinColumn(name = "declaracaoUsoBarramentoCaptacao_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoUsoBarramentoCaptacao;
	
	/**
	 * Identifica se o Barramento em que está sendo realizada a Captação é do mesmo requerente
	 */
	private Boolean barramentoMesmoRequerente;

	/**
	 * 
	 */
	public CaptacaoSuperficial() {
		super();
		this.fonteCaptacaoSuperficial = FonteCaptacaoSuperficial.CORPODAGUA;
		this.captacaoBarramento = CaptacaoBarramento.SIM;
	}
	
	/**
	 * 
	 */
	public String getNomeReservatorio() {
		return this.nomeReservatorio;
	}

	/**
	 * 
	 */
	public void setNomeReservatorio(String nomeReservatorio) {
		this.nomeReservatorio = nomeReservatorio;
	}

	/**
	 * 
	 */
	public CaptacaoBarramento getCaptacaoBarramento() {
		return this.captacaoBarramento;
	}

	/**
	 * 
	 */
	public void setCaptacaoBarramento(CaptacaoBarramento captacaoBarramento) {
		this.captacaoBarramento = captacaoBarramento;
	}
		
	/**
	 * 
	 */
	public FonteCaptacaoSuperficial getFonteCaptacaoSuperficial() {
		return this.fonteCaptacaoSuperficial;
	}

	/**
	 * 
	 */
	public void setFonteCaptacaoSuperficial(FonteCaptacaoSuperficial fonteCaptacaoSuperficial) {
		this.fonteCaptacaoSuperficial = fonteCaptacaoSuperficial;
	}
		
	/**
	 * 
	 */
	public MargemCaptacao getMargemCaptacao() {
		return this.margemCaptacao;
	}

	/**
	 * 
	 */
	public void setMargemCaptacao(MargemCaptacao margemCaptacao) {
		this.margemCaptacao = margemCaptacao;
	}
	
	/**
	 * 
	 */
	public DeclaracaoUso getDeclaracaoUsoBarramentoCaptacao() {
		return this.declaracaoUsoBarramentoCaptacao;
	}

	/**
	 * 
	 */
	public void setDeclaracaoUsoBarramentoCaptacao(DeclaracaoUso declaracaoUsoBarramentoCaptacao) {
		this.declaracaoUsoBarramentoCaptacao = declaracaoUsoBarramentoCaptacao;
	}
	
	/**
	 * 
	 */
	public Boolean getBarramentoMesmoRequerente() {
		return this.barramentoMesmoRequerente;
	}

	/**
	 * 
	 */
	public void setBarramentoMesmoRequerente(Boolean barramentoMesmoRequerente) {
		this.barramentoMesmoRequerente = barramentoMesmoRequerente;
	}
}