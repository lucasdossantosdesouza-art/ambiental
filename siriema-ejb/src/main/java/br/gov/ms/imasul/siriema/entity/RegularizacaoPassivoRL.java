package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a Regularização de Passivo de Reserva Legal
 */
@Entity
@Table(name = "f_RegularizacaoPassivoRL")
public class RegularizacaoPassivoRL extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public RegularizacaoPassivoRL() {
		super();
	}
	
	public RegularizacaoPassivoRL(Boolean possuiPassivoRL) {
		super();
		this.possuiPassivoRL = possuiPassivoRL;
	}

	/**
	 * Alternatica de Regularização de Reserva legal por Regeneração da vegetação nativa.
	 */
	private Boolean regeracaoVegetacaoNativa;
		
	/**
	 * Alternatica de Regularização de Reserva legal por Recomposição
	 */
	private Boolean recomposicao;
		
	/**
	 * Alternatica de Regularização de Reserva legal por Compensação
	 */
	private Boolean compensacao;
		
	/**
	 * Campo verifica a pendência na entrega de PRADA de Reserva Legal
	 */
	private Boolean pendenciaPradaRL;
		
	/**
	 * Campo verifica se existe pendencia na entrega de Alternativa de Compensação de reserva Legal
	 */
	private Boolean pendenciaAlternativaCompensacaoRL;
	
	/**
	 * identifica se o imovel possui Passivo de Reserva Legal.
	 */
	private Boolean possuiPassivoRL;
		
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
	public Boolean getCompensacao() {
		return this.compensacao;
	}

	/**
	 * 
	 */
	public void setCompensacao(Boolean compensacao) {
		this.compensacao = compensacao;
	}
		
	/**
	 * 
	 */
	public Boolean getPendenciaPradaRL() {
		return this.pendenciaPradaRL;
	}

	/**
	 * 
	 */
	public void setPendenciaPradaRL(Boolean pendenciaPradaRL) {
		this.pendenciaPradaRL = pendenciaPradaRL;
	}
		
	/**
	 * 
	 */
	public Boolean getPendenciaAlternativaCompensacaoRL() {
		return this.pendenciaAlternativaCompensacaoRL;
	}

	/**
	 * 
	 */
	public void setPendenciaAlternativaCompensacaoRL(Boolean pendenciaAlternativaCompensacaoRL) {
		this.pendenciaAlternativaCompensacaoRL = pendenciaAlternativaCompensacaoRL;
	}
	
	public boolean hasPendencia() {
		if (pendenciaPradaRL != null && pendenciaPradaRL) {
			return true;
		}
		if (pendenciaAlternativaCompensacaoRL != null && pendenciaAlternativaCompensacaoRL) {
			return true;
		}
		return false;
	}
	
	/**
	 * 
	 */
	public Boolean getPossuiPassivoRL() {
		return possuiPassivoRL;
	}

	/**
	 * 
	 */
	public void setPossuiPassivoRL(Boolean possuiPassivoRL) {
		this.possuiPassivoRL = possuiPassivoRL;
	}	
}
		