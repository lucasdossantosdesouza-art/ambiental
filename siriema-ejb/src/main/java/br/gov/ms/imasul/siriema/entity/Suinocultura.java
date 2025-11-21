package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_suinocultura")
@AttributeOverride(name = "id", column = @Column(name = "pkSuinocultura"))
public class Suinocultura extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Integer sistemaProducao;
		
	/**
	 * 
	 */
	private Double areaImplantacaoAtividade;
		
	/**
	 * 
	 */
	private Double areaTerraPropria;
		
	/**
	 * 
	 */
	private double areaArrendadaTerceiro;
		
	/**
	 * 
	 */
	private Double areaParceriaTerceiro;
		
	/**
	 * 
	 */
	private Double areaCulturaAnualPermanente;
		
	/**
	 * 
	 */
	private Double areaPastagem;
		
	/**
	 * 
	 */
	private Double areaReservaNativa;
		
	/**
	 * 
	 */
	private Double areaReflorestamento;
		
	/**
	 * 
	 */
	private String descricaoCompatibilidadeEntorno;
		
	/**
	 * 
	 */
	@JoinColumn(name = "fklicenca")
	@ManyToOne(targetEntity = Licenca.class)
	private Licenca licenca;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkprocesso")
	@ManyToOne(targetEntity = Processo.class)
	private Processo processo;
				
	/**
	 * 
	 */
	public Integer getSistemaProducao() {
		return this.sistemaProducao;
	}

	/**
	 * 
	 */
	public void setSistemaProducao(Integer sistemaProducao) {
		this.sistemaProducao = sistemaProducao;
	}
		
	/**
	 * 
	 */
	public Double getAreaImplantacaoAtividade() {
		return this.areaImplantacaoAtividade;
	}

	/**
	 * 
	 */
	public void setAreaImplantacaoAtividade(Double areaImplantacaoAtividade) {
		this.areaImplantacaoAtividade = areaImplantacaoAtividade;
	}
		
	/**
	 * 
	 */
	public Double getAreaTerraPropria() {
		return this.areaTerraPropria;
	}

	/**
	 * 
	 */
	public void setAreaTerraPropria(Double areaTerraPropria) {
		this.areaTerraPropria = areaTerraPropria;
	}
		
	/**
	 * 
	 */
	public double getAreaArrendadaTerceiro() {
		return this.areaArrendadaTerceiro;
	}

	/**
	 * 
	 */
	public void setAreaArrendadaTerceiro(double areaArrendadaTerceiro) {
		this.areaArrendadaTerceiro = areaArrendadaTerceiro;
	}
		
	/**
	 * 
	 */
	public Double getAreaParceriaTerceiro() {
		return this.areaParceriaTerceiro;
	}

	/**
	 * 
	 */
	public void setAreaParceriaTerceiro(Double areaParceriaTerceiro) {
		this.areaParceriaTerceiro = areaParceriaTerceiro;
	}
		
	/**
	 * 
	 */
	public Double getAreaCulturaAnualPermanente() {
		return this.areaCulturaAnualPermanente;
	}

	/**
	 * 
	 */
	public void setAreaCulturaAnualPermanente(Double areaCulturaAnualPermanente) {
		this.areaCulturaAnualPermanente = areaCulturaAnualPermanente;
	}
		
	/**
	 * 
	 */
	public Double getAreaPastagem() {
		return this.areaPastagem;
	}

	/**
	 * 
	 */
	public void setAreaPastagem(Double areaPastagem) {
		this.areaPastagem = areaPastagem;
	}
		
	/**
	 * 
	 */
	public Double getAreaReservaNativa() {
		return this.areaReservaNativa;
	}

	/**
	 * 
	 */
	public void setAreaReservaNativa(Double areaReservaNativa) {
		this.areaReservaNativa = areaReservaNativa;
	}
		
	/**
	 * 
	 */
	public Double getAreaReflorestamento() {
		return this.areaReflorestamento;
	}

	/**
	 * 
	 */
	public void setAreaReflorestamento(Double areaReflorestamento) {
		this.areaReflorestamento = areaReflorestamento;
	}
		
	/**
	 * 
	 */
	public String getDescricaoCompatibilidadeEntorno() {
		return this.descricaoCompatibilidadeEntorno;
	}

	/**
	 * 
	 */
	public void setDescricaoCompatibilidadeEntorno(String descricaoCompatibilidadeEntorno) {
		this.descricaoCompatibilidadeEntorno = descricaoCompatibilidadeEntorno;
	}
		
	/**
	 * 
	 */
	public Licenca getLicenca() {
		return this.licenca;
	}

	/**
	 * 
	 */
	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}
					
	/**
	 * 
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	/**
	 * 
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}
					
}
		