package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.FonteCaptacaoSubterranea;

/**
 * Entidade que representa um Ponto de Interferência do tipo Captação Subterrânea.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "CaptacaoSubterranea.findAll", query = "Select cs From CaptacaoSubterranea cs")
})	
@Table(name = "f_CaptacaoSubterranea")
@DiscriminatorValue(value = "subte")
public class CaptacaoSubterranea extends Captacao {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Diâmetro do Poço (polegadas) da Captação Subterranea
	 */
	private Double diametroPoco;
	
	/**
	 * Profundidade do Poço de Captação Subterrânea. Deve ser informado quando a Fonte de Captação for Poço Tubular ou Poço Cacimba.
	 */
	private Double profundidade;

	/**
	 * Fonte de Captação Subterrânea do Ponto de Interferência.
	 */
	@Column(name = "fonteCaptacaoSubterranea_id")
	@Enumerated(EnumType.ORDINAL)
	private FonteCaptacaoSubterranea fonteCaptacaoSubterranea;
	
	/**
	 * Identifica se o poço está perfurado.
	 */
	private Boolean pocoPerfurado;
	

	/**
	 * 
	 */
	public CaptacaoSubterranea() {
		super();
		this.fonteCaptacaoSubterranea = FonteCaptacaoSubterranea.POCOTUBULAR;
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
	public FonteCaptacaoSubterranea getFonteCaptacaoSubterranea() {
		return this.fonteCaptacaoSubterranea;
	}

	/**
	 * 
	 */
	public void setFonteCaptacaoSubterranea(FonteCaptacaoSubterranea fonteCaptacaoSubterranea) {
		this.fonteCaptacaoSubterranea = fonteCaptacaoSubterranea;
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

	public Boolean getPocoPerfurado() {
		if (getUsaAgua() != null) {
			if (getUsaAgua() == false
					&& this.fonteCaptacaoSubterranea
							.equals(FonteCaptacaoSubterranea.NASCENTE)) {
				return pocoPerfurado = null;
			} else {
				return pocoPerfurado;
			}
		}
		return pocoPerfurado;
	}

	public void setPocoPerfurado(Boolean pocoPerfurado) {
		this.pocoPerfurado = pocoPerfurado;
	}

}
	