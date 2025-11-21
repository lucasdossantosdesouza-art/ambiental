package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_carvoaria")
@AttributeOverride(name = "id", column = @Column(name = "pkCarvoaria"))
public class Carvoaria extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double areaCarvoaria;
		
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
				
	public Double getAreaCarvoaria() {
		return areaCarvoaria;
	}

	public void setAreaCarvoaria(Double areaCarvoaria) {
		this.areaCarvoaria = areaCarvoaria;
	}

	public Licenca getLicenca() {
		return licenca;
	}

	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}

	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
	}
	
	/**
	 * 
	 */
	@OneToMany(mappedBy = "carvoaria", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<BateriaForno> bateriaFornos = new ArrayList<BateriaForno>();

	public List<BateriaForno> getBateriaFornos() {
		return bateriaFornos;
	}

	public void setBateriaFornos(List<BateriaForno> bateriaFornos) {
		this.bateriaFornos = bateriaFornos;
	}
}
		