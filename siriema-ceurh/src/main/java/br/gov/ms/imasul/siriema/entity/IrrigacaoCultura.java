package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que reprenta a associação das Culturas que são irrigadas na Irrigação.
 */
@Entity
@Table(name = "f_IrrigacaoCultura")
@NamedQueries({
	@NamedQuery(name = "IrrigacaoCultura.findAllBySistemaIrrigacao", query = "Select a1 From IrrigacaoCultura a1 Where a1.sistemaIrrigacao = :sistemaIrrigacao")
})
public class IrrigacaoCultura extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Área Irrigada da Cultura (m²).
	 */
	private Double areaIrrigada;
		
	/**
	 * Data de início do plantio de cada Cultura.
	 */
	@SQLDate(message = "Data de início do Plantio - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date inicioPlantio;
		
	/**
	 * Entidade que representa as Culturas irrigadas. 
	 */
	@JoinColumn(name = "cultura_id")
	@ManyToOne(targetEntity = Cultura.class)
	private Cultura cultura;
				
	/**
	 * Meses do Ano em que a Irrigação é realizada para a Cultura.
	 */
	@Column(name = "mesesAno_id")
	@Enumerated(EnumType.ORDINAL)
	private MesesAno mesesAno;
				
	/**
	 * Entidade que representa os sistemas que um finalidade de Uso tipo Irrigação pode ter.
	 */
	@JoinColumn(name = "sistemaIrrigacao_id")
	@ManyToOne(targetEntity = SistemaIrrigacao.class)
	private SistemaIrrigacao sistemaIrrigacao;
				
	/**
	 * 
	 */
	public IrrigacaoCultura() {
	}
	
	/**
	 * 
	 */
	public IrrigacaoCultura(SistemaIrrigacao sistemaIrrigacao, Cultura cultura) {
		this.sistemaIrrigacao = sistemaIrrigacao;
		this.cultura = cultura;
	}
	
	/**
	 * 
	 */
	public Double getAreaIrrigada() {
		return this.areaIrrigada;
	}

	/**
	 * 
	 */
	public void setAreaIrrigada(Double areaIrrigada) {
		this.areaIrrigada = areaIrrigada;
	}
		
	/**
	 * 
	 */
	public Date getInicioPlantio() {
		return this.inicioPlantio;
	}

	/**
	 * 
	 */
	public void setInicioPlantio(Date inicioPlantio) {
		this.inicioPlantio = inicioPlantio;
	}
		
	/**
	 * 
	 */
	public Cultura getCultura() {
		return this.cultura;
	}

	/**
	 * 
	 */
	public void setCultura(Cultura cultura) {
		this.cultura = cultura;
	}
					
	/**
	 * 
	 */
	public MesesAno getMesesAno() {
		return this.mesesAno;
	}

	/**
	 * 
	 */
	public void setMesesAno(MesesAno mesesAno) {
		this.mesesAno = mesesAno;
	}
					
	/**
	 * 
	 */
	public SistemaIrrigacao getSistemaIrrigacao() {
		return this.sistemaIrrigacao;
	}

	/**
	 * 
	 */
	public void setSistemaIrrigacao(SistemaIrrigacao sistemaIrrigacao) {
		this.sistemaIrrigacao = sistemaIrrigacao;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private SistemaIrrigacao owner;
		private List<Cultura> members;
		
		public CollectionBuilder owner(SistemaIrrigacao owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Cultura> members) {
			this.members = members;
			return this;
		}
		
		public List<IrrigacaoCultura> build() {
			List<IrrigacaoCultura> list = new ArrayList<IrrigacaoCultura>();
			for (Cultura member : this.members) {
				list.add(new IrrigacaoCultura(owner, member));
			}
			return list;
		}

	}
	
}
		