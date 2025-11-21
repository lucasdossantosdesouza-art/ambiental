package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.TipoPlanta;
import br.gov.ms.imasul.siriema.domain.TrocadorCalorPrincipal;

/**
 * Entidade que representa a Finalidade de Uso do tipo Geração de Energia por Termelétrica.
 */
@Entity
@Table(name = "f_Termeletrica")
@DiscriminatorValue(value = "terme")
public class Termeletrica extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Número de Autorização/Concessão da ANEEL.
	 */
	private String concessaoANEEL;

	/**
	 * Data de Autorização/Concessão da ANEEL.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataConcessao;

	/**
	 * Mês/Ano de Início das Operações.
	 */
	private String mesAnoInicio;

	/**
	 * Potência Instalada.
	 */
	private Double potenciaInstalada;

	/**
	 * Combustível utilizado pela Termelétrica.
	 */
	@JoinColumn(name = "combustivel_id")
	@ManyToOne(targetEntity = Combustivel.class)
	private Combustivel combustivel;
		
	/**
	 * Tipo de Planta utilizado pela Termelétrica.
	 */
	@Column(name = "tipoPlanta_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPlanta tipoPlanta;
		
	/**
	 * Trocador Principal utilizado pela Termelétrica.
	 */
	@Column(name = "trocadorCalorPrincipal_id")
	@Enumerated(EnumType.ORDINAL)
	private TrocadorCalorPrincipal trocadorCalorPrincipal;
	
	/**
	 * Tipo de Tratamento utilizado no Efluente lançado no Ponto de Interferência.
	 */
	@JoinColumn(name = "tipoTratamento_id")
	@ManyToOne(targetEntity = TipoTratamentoEfluente.class)
	private TipoTratamentoEfluente tipoTratamento;
		
	/**
	 * 
	 */
	public String getConcessaoANEEL() {
		return this.concessaoANEEL;
	}

	/**
	 * 
	 */
	public void setConcessaoANEEL(String concessaoANEEL) {
		this.concessaoANEEL = concessaoANEEL;
	}

	/**
	 * 
	 */
	public Date getDataConcessao() {
		return this.dataConcessao;
	}

	/**
	 * 
	 */
	public void setDataConcessao(Date dataConcessao) {
		this.dataConcessao = dataConcessao;
	}

	/**
	 * 
	 */
	public String getMesAnoInicio() {
		return this.mesAnoInicio;
	}

	/**
	 * 
	 */
	public void setMesAnoInicio(String mesAnoInicio) {
		this.mesAnoInicio = mesAnoInicio;
	}

	/**
	 * 
	 */
	public Double getPotenciaInstalada() {
		return this.potenciaInstalada;
	}

	/**
	 * 
	 */
	public void setPotenciaInstalada(Double potenciaInstalada) {
		this.potenciaInstalada = potenciaInstalada;
	}

	/**
	 * 
	 */
	public Combustivel getCombustivel() {
		return this.combustivel;
	}

	/**
	 * 
	 */
	public void setCombustivel(Combustivel combustivel) {
		this.combustivel = combustivel;
	}
		
	/**
	 * 
	 */
	public TipoPlanta getTipoPlanta() {
		return this.tipoPlanta;
	}

	/**
	 * 
	 */
	public void setTipoPlanta(TipoPlanta tipoPlanta) {
		this.tipoPlanta = tipoPlanta;
	}
		
	/**
	 * 
	 */
	public TrocadorCalorPrincipal getTrocadorCalorPrincipal() {
		return this.trocadorCalorPrincipal;
	}

	/**
	 * 
	 */
	public void setTrocadorCalorPrincipal(TrocadorCalorPrincipal trocadorCalorPrincipal) {
		this.trocadorCalorPrincipal = trocadorCalorPrincipal;
	}
		
	public TipoTratamentoEfluente getTipoTratamento() {
		return tipoTratamento;
	}

	public void setTipoTratamento(TipoTratamentoEfluente tipoTratamento) {
		this.tipoTratamento = tipoTratamento;
	}

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Geração de Energia por Termelétrica.
	 */
	@OneToMany(mappedBy = "termeletrica", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PrevisaoGeracaoTermeletrica> mesesAnos = new ArrayList<PrevisaoGeracaoTermeletrica>();
	
	/**
	 * 
	 */
	public List<PrevisaoGeracaoTermeletrica> getMesesAnos() {
		return mesesAnos;
	}

}