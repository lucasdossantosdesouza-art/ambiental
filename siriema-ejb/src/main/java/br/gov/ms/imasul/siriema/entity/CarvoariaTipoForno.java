package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_carvoariatipoforno")
@AttributeOverride(name = "id", column = @Column(name = "pkCarvoariaTipoForno"))
@NamedQueries({
	@NamedQuery(name = "CarvoariaTipoForno.findAllByBateriaForno", query = "Select a1 From CarvoariaTipoForno a1 Where a1.bateriaForno = :bateriaForno")
})
public class CarvoariaTipoForno extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Integer qtdeForno;
		
	/**
	 * 
	 */
	private Double areaFornos;
		
	/**
	 * 
	 */
	private Double producaoForno;
		
	/**
	 * 
	 */
	private Double qtdeFornada;
		
	/**
	 * 
	 */
	private Double capacidadeMes;
		
	/**
	 * 
	 */
	private Double capacidadeAno;
		
	/**
	 * 
	 */
	@JoinColumn(name = "bateriaForno_id")
	@ManyToOne(targetEntity = BateriaForno.class)
	private BateriaForno bateriaForno;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fktipoForno")
	@ManyToOne(targetEntity = TipoForno.class)
	private TipoForno tipoForno;
				
	/**
	 * 
	 */
	public CarvoariaTipoForno() {
	}
	
	/**
	 * 
	 */
	public CarvoariaTipoForno(BateriaForno bateriaForno, TipoForno tipoForno) {
		this.bateriaForno = bateriaForno;
		this.tipoForno = tipoForno;
	}
	
	/**
	 * 
	 */
	public Integer getQtdeForno() {
		return this.qtdeForno;
	}

	/**
	 * 
	 */
	public void setQtdeForno(Integer qtdeForno) {
		this.qtdeForno = qtdeForno;
	}
		
	/**
	 * 
	 */
	public Double getAreaFornos() {
		return this.areaFornos;
	}

	/**
	 * 
	 */
	public void setAreaFornos(Double areaFornos) {
		this.areaFornos = areaFornos;
	}
		
	/**
	 * 
	 */
	public Double getProducaoForno() {
		return this.producaoForno;
	}

	/**
	 * 
	 */
	public void setProducaoForno(Double producaoForno) {
		this.producaoForno = producaoForno;
	}
		
	/**
	 * 
	 */
	public Double getQtdeFornada() {
		return this.qtdeFornada;
	}

	/**
	 * 
	 */
	public void setQtdeFornada(Double qtdeFornada) {
		this.qtdeFornada = qtdeFornada;
	}
		
	/**
	 * 
	 */
	public Double getCapacidadeMes() {
		return this.capacidadeMes;
	}

	/**
	 * 
	 */
	public void setCapacidadeMes(Double capacidadeMes) {
		this.capacidadeMes = capacidadeMes;
	}
		
	/**
	 * 
	 */
	public Double getCapacidadeAno() {
		return this.capacidadeAno;
	}

	/**
	 * 
	 */
	public void setCapacidadeAno(Double capacidadeAno) {
		this.capacidadeAno = capacidadeAno;
	}
		
	/**
	 * 
	 */
	public BateriaForno getBateriaForno() {
		return this.bateriaForno;
	}

	/**
	 * 
	 */
	public void setBateriaForno(BateriaForno bateriaForno) {
		this.bateriaForno = bateriaForno;
	}
					
	/**
	 * 
	 */
	public TipoForno getTipoForno() {
		return this.tipoForno;
	}

	/**
	 * 
	 */
	public void setTipoForno(TipoForno tipoForno) {
		this.tipoForno = tipoForno;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private BateriaForno owner;
		private List<TipoForno> members;
		
		public CollectionBuilder owner(BateriaForno owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<TipoForno> members) {
			this.members = members;
			return this;
		}
		
		public List<CarvoariaTipoForno> build() {
			List<CarvoariaTipoForno> list = new ArrayList<CarvoariaTipoForno>();
			for (TipoForno member : this.members) {
				list.add(new CarvoariaTipoForno(owner, member));
			}
			return list;
		}

	}
	
}
		