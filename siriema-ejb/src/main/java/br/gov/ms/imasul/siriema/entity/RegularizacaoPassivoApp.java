package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a Regularização de Passivo de APP
 */
@Entity
@Table(name = "f_RegularizacaoPassivoApp")
public class RegularizacaoPassivoApp extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public RegularizacaoPassivoApp(){
		super();
	}
	
	public RegularizacaoPassivoApp(Boolean possuiPassivoApp) {
		super();
		this.possuiPassivoApp = possuiPassivoApp;
	}
	
	

	/**
	 * Alternatica de Regularização de App por Regeneração de Vegetação Nativa.
	 */
	private Boolean regeracaoVegetacaoNativa;
		
	/**
	 * Alternativa de Regularização de App por Recomposição.
	 */
	private Boolean recomposicao;
		
	/**
	 * Campo verifica a pendência na entrega de PRADA de APP.
	 */
	private Boolean pendenciaPradaAPP;
	
	/**
	 * Identifica se o imovel possui passivo de App.
	 */
	private Boolean possuiPassivoApp;
		
	/**
	 * 
	 */
	public Boolean getRegeracaoVegetacaoNativa() {
		return this.regeracaoVegetacaoNativa;
	}

	/**
	 * 
	 */
	public void setRegeracaoVegetacaoNativa(Boolean regeracaoVegetacaoNativa) {
		this.regeracaoVegetacaoNativa = regeracaoVegetacaoNativa;
	}
		
	/**
	 * 
	 */
	public Boolean getRecomposicao() {
		return this.recomposicao;
	}

	/**
	 * 
	 */
	public void setRecomposicao(Boolean recomposicao) {
		this.recomposicao = recomposicao;
	}
		
	/**
	 * 
	 */
	public Boolean getPendenciaPradaAPP() {
		return this.pendenciaPradaAPP;
	}

	/**
	 * 
	 */
	public void setPendenciaPradaAPP(Boolean pendenciaPradaAPP) {
		this.pendenciaPradaAPP = pendenciaPradaAPP;
	}
	
	public boolean hasPendencia() {
		if (pendenciaPradaAPP != null && pendenciaPradaAPP) {
			return true;
		}
		return false;
	}
	
	/**
	 * 
	 */
	public Boolean getPossuiPassivoApp() {
		return possuiPassivoApp;
	}
	
	/**
	 * 
	 */
	public void setPossuiPassivoApp(Boolean possuiPassivoApp) {
		this.possuiPassivoApp = possuiPassivoApp;
	}
}
		