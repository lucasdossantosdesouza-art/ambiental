package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Condicionantes Gerais de um Tipo De Processo Outorga.
 */
@Entity
@Table(name = "f_TipoProcessoCondicionanteGeralOutorga")
@NamedQueries({
	@NamedQuery(name = "TipoProcessoCondicionanteGeralOutorga.findAllByTipoProcessoOutorga", query = "Select a1 From TipoProcessoCondicionanteGeralOutorga a1 Where a1.tipoProcessoOutorga = :tipoProcessoOutorga")
})
public class TipoProcessoCondicionanteGeralOutorga extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	
	public TipoProcessoCondicionanteGeralOutorga(CondicionanteGeralOutorga condicionanteGeralOutorga) {
		super();
		this.condicionanteGeralOutorga = condicionanteGeralOutorga;
	}

	/**
	 * 
	 */
	@JoinColumn(name = "condicionanteGeralOutorga_id")
	@ManyToOne(targetEntity = CondicionanteGeralOutorga.class)
	private CondicionanteGeralOutorga condicionanteGeralOutorga;
				
	/**
	 * Tipo Finalidade de Uso de uma Condicionante Geral.
	 */
	@Column(name = "tipoFinalidadeUso_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoFinalidadeUso tipoFinalidadeUso;
				
	/**
	 * Tipo de Ponto de Interferencia de uma Condicionante Geral.
	 */
	@Column(name = "tipoPontoInterferencia_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPontoInterferencia tipoPontoInterferencia;
				
	/**
	 * Entidade que representa um Tipo de Processo de Outorga de Uso de Água.
	 */
	@JoinColumn(name = "tipoProcessoOutorga_id")
	@ManyToOne(targetEntity = TipoProcessoOutorga.class)
	private TipoProcessoOutorga tipoProcessoOutorga;
	
	private Integer ordem;
				
	/**
	 * 
	 */
	public TipoProcessoCondicionanteGeralOutorga() {
	}
	
	/**
	 * 
	 */
	public TipoProcessoCondicionanteGeralOutorga(TipoProcessoOutorga tipoProcessoOutorga, CondicionanteGeralOutorga condicionanteGeralOutorga) {
		this.tipoProcessoOutorga = tipoProcessoOutorga;
		this.condicionanteGeralOutorga = condicionanteGeralOutorga;
	}
	
	/**
	 * 
	 */
	public CondicionanteGeralOutorga getCondicionanteGeralOutorga() {
		return this.condicionanteGeralOutorga;
	}

	/**
	 * 
	 */
	public void setCondicionanteGeralOutorga(CondicionanteGeralOutorga condicionanteGeralOutorga) {
		this.condicionanteGeralOutorga = condicionanteGeralOutorga;
	}
					
	/**
	 * 
	 */
	public TipoFinalidadeUso getTipoFinalidadeUso() {
		return this.tipoFinalidadeUso;
	}

	/**
	 * 
	 */
	public void setTipoFinalidadeUso(TipoFinalidadeUso tipoFinalidadeUso) {
		this.tipoFinalidadeUso = tipoFinalidadeUso;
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
	public TipoProcessoOutorga getTipoProcessoOutorga() {
		return this.tipoProcessoOutorga;
	}

	/**
	 * 
	 */
	public void setTipoProcessoOutorga(TipoProcessoOutorga tipoProcessoOutorga) {
		this.tipoProcessoOutorga = tipoProcessoOutorga;
	}

	public Integer getOrdem() {
		return ordem;
	}

	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}
}
		