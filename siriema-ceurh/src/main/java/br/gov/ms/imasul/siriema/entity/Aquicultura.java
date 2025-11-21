package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 * Entidade que representa a Finalidade de Uso do tipo Aqüicultura.
 */
@Entity
@Table(name = "f_Aquicultura")
@DiscriminatorValue(value = "aquic")
public class Aquicultura extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Tipo de Tratamento utilizado no Efluente lançado no Ponto de Interferência.
	 */
	@JoinColumn(name = "tipoTratamento_id")
	@ManyToOne(targetEntity = TipoTratamentoEfluente.class)
	private TipoTratamentoEfluente tipoTratamento;

	public TipoTratamentoEfluente getTipoTratamento() {
		return tipoTratamento;
	}

	public void setTipoTratamento(TipoTratamentoEfluente tipoTratamento) {
		this.tipoTratamento = tipoTratamento;
	}

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Aqüicultura.
	 */
	@OneToMany(mappedBy = "aquicultura", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AquiculturaCultura> culturas = new ArrayList<AquiculturaCultura>();
	
	/**
	 * 
	 */
	public List<AquiculturaCultura> getCulturas() {
		return culturas;
	}

}