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
 * Entidade que representa a Finalidade de Uso do tipo Indústria.
 */
@Entity
@Table(name = "f_Industria")
@DiscriminatorValue(value = "indus")
public class Industria extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Ramo de Atividade da Indústria.
	 */
	@JoinColumn(name = "ramoAtividade_id")
	@ManyToOne(targetEntity = RamoAtividade.class)
	private RamoAtividade ramoAtividade;
	
	/**
	 * Tipo de Tratamento utilizado no Efluente lançado na Finalidade de Uso.
	 */
	@JoinColumn(name = "tipoTratamento_id")
	@ManyToOne(targetEntity = TipoTratamentoEfluente.class)
	private TipoTratamentoEfluente tipoTratamento;
		
	/**
	 * 
	 */
	public RamoAtividade getRamoAtividade() {
		return this.ramoAtividade;
	}

	/**
	 * 
	 */
	public void setRamoAtividade(RamoAtividade ramoAtividade) {
		this.ramoAtividade = ramoAtividade;
	}
		
	public TipoTratamentoEfluente getTipoTratamento() {
		return tipoTratamento;
	}

	public void setTipoTratamento(TipoTratamentoEfluente tipoTratamento) {
		this.tipoTratamento = tipoTratamento;
	}

	/**
	 * Produtos produzidos pela Indústria.
	 */
	@OneToMany(mappedBy = "industria", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<IndustriaProdutoUnidade> industriaProdutoUnidades = new ArrayList<IndustriaProdutoUnidade>();
	
	/**
	 * 
	 */
	public List<IndustriaProdutoUnidade> getIndustriaProdutoUnidades() {
		return industriaProdutoUnidades;
	}

}