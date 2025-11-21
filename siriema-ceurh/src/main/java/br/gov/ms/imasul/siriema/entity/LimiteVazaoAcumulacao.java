package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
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
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.FonteCaptacaoSubterranea;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que possibilita a configuração dos Limites de Vazão/Acumulação para identificar se uma Declaração de Uso de Recursos Hídricos é sujeita a Outorga ou não.
 */
@Entity
@Table(name = "f_LimiteVazaoAcumulacao")
@NamedQueries({ 
	@NamedQuery(name = "LimiteVazaoAcumulacao.findAllByTipoPontoInterferencia", 
				query = "Select o From LimiteVazaoAcumulacao o Where o.tipoPontoInterferencia = :tipoPontoInterferencia")
})
public class LimiteVazaoAcumulacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Limite de Vazão do Limite Vazão/Acumulação.
	 */
	private Double limiteVazao;
		
	/**
	 * Regime de Bombeamento (h/dia) do Limite Vazão/Acumulação.
	 */
	private Double regimeBombeamento;
		
	/**
	 * Limite de Acumulação (m³) do Limite Vazão/Acumulação.
	 */
	private Double limiteAcumulacao;
		
	/**
	 * Profundidade (m) do Limite de Vazão/Acumulação
	 */
	private Double profundidade;
		
	/**
	 * Diâmetro do Poço (polegadas) do Limite de Vazão/Acumulação
	 */
	private Double diametroPoco;
		
	/**
	 * Corpo d'Água do Limite de Vazão/Acumulação.
	 */
	@JoinColumn(name = "corpoDagua_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	private CorpoDagua corpoDagua;
				
	/**
	 * Fonte de Captacão do Limite de Vazão/Acumulação.
	 */
	@Column(name = "fonteCaptacao_id")
	@Enumerated(EnumType.ORDINAL)
	private FonteCaptacaoSubterranea fonteCaptacao;
		
					
	/**
	 * Tipo de Ponto de Interferência do Limite de Vazão/Acumulação.
	 */
	@Column(name = "tipoPontoInterferencia_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPontoInterferencia tipoPontoInterferencia;
				
	/**
	 * Unidade de Medida Limite de Vazão/Acumulação.
	 */
	@Column(name = "unidadeMedidaLimiteVazao_id")
	@Enumerated(EnumType.ORDINAL)
	private UnidadeVazao unidadeMedidaLimiteVazao;
	
				
	/**
	 * 
	 */
	public Double getLimiteVazao() {
		return this.limiteVazao;
	}

	/**
	 * 
	 */
	public void setLimiteVazao(Double limiteVazao) {
		this.limiteVazao = limiteVazao;
	}
		
	/**
	 * 
	 */
	public Double getRegimeBombeamento() {
		return this.regimeBombeamento;
	}

	/**
	 * 
	 */
	public void setRegimeBombeamento(Double regimeBombeamento) {
		this.regimeBombeamento = regimeBombeamento;
	}
		
	/**
	 * 
	 */
	public Double getProfundidade() {
		return this.profundidade;
	}
	
	/**
	 * 
	 */
	public void setProfundidade(Double profundidade) {
		this.profundidade = profundidade;
	}

	/**
	 * 
	 */
	public Double getLimiteAcumulacao() {
		return limiteAcumulacao;
	}

	/**
	 * 
	 */
	public void setLimiteAcumulacao(Double limiteAcumulacao) {
		this.limiteAcumulacao = limiteAcumulacao;
	}
		
	/**
	 * 
	 */
	public Double getDiametroPoco() {
		return this.diametroPoco;
	}

	/**
	 * 
	 */
	public void setDiametroPoco(Double diametroPoco) {
		this.diametroPoco = diametroPoco;
	}
		
	/**
	 * 
	 */
	public CorpoDagua getCorpoDagua() {
		
			return this.corpoDagua;
	}

	/**
	 * 
	 */
	public void setCorpoDagua(CorpoDagua corpoDagua) {
		this.corpoDagua = corpoDagua;
	}
					
	/**
	 * 
	 */
	public FonteCaptacaoSubterranea getFonteCaptacao() {
		return this.fonteCaptacao;
	}

	/**
	 * 
	 */
	public void setFonteCaptacao(FonteCaptacaoSubterranea fonteCaptacao) {
		this.fonteCaptacao = fonteCaptacao;
	}
		
	/**
	 * 
	 */
	public TipoPontoInterferencia getTipoPontoInterferencia() {
		return this.tipoPontoInterferencia;
	}

	/**
	 * 
	 */
	public void setTipoPontoInterferencia(TipoPontoInterferencia tipoPontoInterferencia) {
		this.tipoPontoInterferencia = tipoPontoInterferencia;
	}
					
	/**
	 * 
	 */
	public UnidadeVazao getUnidadeMedidaLimiteVazao() {
		return this.unidadeMedidaLimiteVazao;
	}

	/**
	 * 
	 */
	public void setUnidadeMedidaLimiteVazao(UnidadeVazao unidadeMedidaLimiteVazao) {
		this.unidadeMedidaLimiteVazao = unidadeMedidaLimiteVazao;
	}
	
	/**
	 * Entidade que representa as Formas de Captacao  vinculados a um Limite Vazao Acumulacao.
	 */
	@OneToMany(mappedBy = "limiteVazaoAcumulacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<LimiteVazaoAcumulacaoFormaCaptacao> limiteVazaoAcumulacaoFormaCaptacoes = new ArrayList<LimiteVazaoAcumulacaoFormaCaptacao>();
	
	/**
	 * 
	 */
	public List<LimiteVazaoAcumulacaoFormaCaptacao> getLimiteVazaoAcumulacaoFormaCaptacoes() {
		return limiteVazaoAcumulacaoFormaCaptacoes;
	}
					
}
		