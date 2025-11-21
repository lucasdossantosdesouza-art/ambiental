package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a configuração de cobrança a serem utilizadas para calcular o custo processual de uma solicitação de CAR pelo ÓRGÃO AMBIENTAL.
 */
@Entity
@Table(name = "f_ConfiguracaoCobrancaCAR")
@NamedQueries({
	@NamedQuery(name = "ConfiguracaoCobrancaCAR.findByIntervalo", query = "Select c From ConfiguracaoCobrancaCAR c" +
																" Where (c.quantidadeMinModulosFiscais <= :modulosFiscais OR c.quantidadeMinModulosFiscais is null)" +
																" And (c.quantidadeMaxModulosFiscais >= :modulosFiscais OR c.quantidadeMaxModulosFiscais is null)")
})
public class ConfiguracaoCobrancaCAR extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Valor numérico que representa a quantidade Mínima de Módulos Fiscais de um imóvel.
	 */
	private Double quantidadeMinModulosFiscais;
		
	/**
	 * Valor numérico que representa a quantidade Máxima de Módulos Fiscais de um imóvel.
	 */
	private Double quantidadeMaxModulosFiscais;
		
	/**
	 * Valor, em UFERMS, a ser cobrado para qualquer CAR que se enquadre na Configurção de Cobrança.
	 */
	private Double custoAnalise;
		
	/**
	 * Valor, em UFERMS, a ser cobrado para qualquer CAR que solicitar emissão de TCRAE e se enquadre na Configuração de Cobrança.
	 */
	private Double custoEmissaoTCRAE;
		
	/**
	 * Valor, em UFERMS, a ser cobrado para qualquer CAR que solicitar adesão ao Programa Mais Sustentável e se enquadre na Configurção de Cobrança.
	 */
	private Double custoAdesaoPRA;
		
	/**
	 * Opção de que define se a Configuração de Cobrança é isenta de custo de análise de CAR ou não;
	 */
	private Boolean isentoCustoAnalise;
		
	/**
	 * Opção de que define se a Configuração de Cobrança é isenta de custo de emissão de TCRAE ou não;
	 */
	private Boolean isentoCustoEmissaoTCRAE;
		
	/**
	 * Opção de que define se a Configuração de Cobrança é isenta de custo de para adesão ao PRA ou não;
	 */
	private Boolean isentoCustoAdesaoPRA;
		
		
	/**
	 * @return the quantidadeMinModulosFiscais
	 */
	public Double getQuantidadeMinModulosFiscais() {
		return quantidadeMinModulosFiscais;
	}

	/**
	 * @param quantidadeMinModulosFiscais the quantidadeMinModulosFiscais to set
	 */
	public void setQuantidadeMinModulosFiscais(Double quantidadeMinModulosFiscais) {
		this.quantidadeMinModulosFiscais = quantidadeMinModulosFiscais;
	}

	/**
	 * @return the quantidadeMaxModulosFiscais
	 */
	public Double getQuantidadeMaxModulosFiscais() {
		return quantidadeMaxModulosFiscais;
	}

	/**
	 * @param quantidadeMaxModulosFiscais the quantidadeMaxModulosFiscais to set
	 */
	public void setQuantidadeMaxModulosFiscais(Double quantidadeMaxModulosFiscais) {
		this.quantidadeMaxModulosFiscais = quantidadeMaxModulosFiscais;
	}

	/**
	 * 
	 */
	public Double getCustoAnalise() {
		return this.custoAnalise;
	}

	/**
	 * 
	 */
	public void setCustoAnalise(Double custoAnalise) {
		this.custoAnalise = custoAnalise;
	}
		
	/**
	 * 
	 */
	public Double getCustoEmissaoTCRAE() {
		return this.custoEmissaoTCRAE;
	}

	/**
	 * 
	 */
	public void setCustoEmissaoTCRAE(Double custoEmissaoTCRAE) {
		this.custoEmissaoTCRAE = custoEmissaoTCRAE;
	}
		
	/**
	 * 
	 */
	public Double getCustoAdesaoPRA() {
		return this.custoAdesaoPRA;
	}

	/**
	 * 
	 */
	public void setCustoAdesaoPRA(Double custoAdesaoPRA) {
		this.custoAdesaoPRA = custoAdesaoPRA;
	}
		
	/**
	 * 
	 */
	public Boolean getIsentoCustoAnalise() {
		return this.isentoCustoAnalise;
	}

	/**
	 * 
	 */
	public void setIsentoCustoAnalise(Boolean isentoCustoAnalise) {
		this.isentoCustoAnalise = isentoCustoAnalise;
	}
		
	/**
	 * 
	 */
	public Boolean getIsentoCustoEmissaoTCRAE() {
		return this.isentoCustoEmissaoTCRAE;
	}

	/**
	 * 
	 */
	public void setIsentoCustoEmissaoTCRAE(Boolean isentoCustoEmissaoTCRAE) {
		this.isentoCustoEmissaoTCRAE = isentoCustoEmissaoTCRAE;
	}
		
	/**
	 * 
	 */
	public Boolean getIsentoCustoAdesaoPRA() {
		return this.isentoCustoAdesaoPRA;
	}

	/**
	 * 
	 */
	public void setIsentoCustoAdesaoPRA(Boolean isentoCustoAdesaoPRA) {
		this.isentoCustoAdesaoPRA = isentoCustoAdesaoPRA;
	}
	
	public String getNomeCompleto(){
		String nomeCompleto = "";
		if(this.quantidadeMinModulosFiscais != null && this.quantidadeMaxModulosFiscais != null){
			nomeCompleto = "De "+this.quantidadeMinModulosFiscais+" a "+this.quantidadeMaxModulosFiscais;
		} else {
			if(this.quantidadeMinModulosFiscais != null && this.quantidadeMaxModulosFiscais == null){
				nomeCompleto = "Maior ou igual a "+this.quantidadeMinModulosFiscais;
			} else if(this.quantidadeMinModulosFiscais == null && this.quantidadeMaxModulosFiscais != null){
				nomeCompleto = "Menor ou igual a "+this.quantidadeMaxModulosFiscais;
			}
		}
		return nomeCompleto;
	}
	
	public Boolean isTotamenteIsento(){
		if(this.isentoCustoAnalise && this.isentoCustoEmissaoTCRAE && this.isentoCustoAdesaoPRA){
			return true;
		} else {
			return false;
		}
	}
}
		