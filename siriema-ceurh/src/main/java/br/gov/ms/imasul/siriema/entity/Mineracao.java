package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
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

import br.gov.ms.imasul.siriema.domain.MetodoExtracao;

/**
 * Entidade que representa a Finalidade de Uso do tipo Mineração.
 */
@Entity
@Table(name = "f_Mineracao")
@DiscriminatorValue(value = "miner")
public class Mineracao extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Área do Espelho D'água da Cava.
	 */
	private Double areaEspelhoDagua;

	/**
	 * Extensão do Trecho do Curso D'água Utilizado.
	 */
	private Double extensaoTrechoUtilizado;

	/**
	 * Número do Processo DNPM.
	 */
	private String numeroDNPM;

	/**
	 * Profundidade Média da Cava.
	 */
	private Double profundidadeMedia;
	
	/**
	 * Método de Extração utilizado na Mineração.
	 */
	@Column(name = "metodoExtracao_id")
	@Enumerated(EnumType.ORDINAL)
	private MetodoExtracao metodoExtracao;
	
	/**
	 * 
	 */
	@JoinColumn(name = "tipoTratamento_id")
	@ManyToOne(targetEntity = TipoTratamentoEfluente.class)
	private TipoTratamentoEfluente tipoTratamento;
	
	/**
	 * 
	 */
	public Double getAreaEspelhoDagua() {
		return this.areaEspelhoDagua;
	}

	/**
	 * 
	 */
	public void setAreaEspelhoDagua(Double areaEspelhoDagua) {
		this.areaEspelhoDagua = areaEspelhoDagua;
	}

	/**
	 * 
	 */
	public Double getExtensaoTrechoUtilizado() {
		return this.extensaoTrechoUtilizado;
	}

	/**
	 * 
	 */
	public void setExtensaoTrechoUtilizado(Double extensaoTrechoUtilizado) {
		this.extensaoTrechoUtilizado = extensaoTrechoUtilizado;
	}

	/**
	 * 
	 */
	public String getNumeroDNPM() {
		return this.numeroDNPM;
	}

	/**
	 * 
	 */
	public void setNumeroDNPM(String numeroDNPM) {
		this.numeroDNPM = numeroDNPM;
	}

	/**
	 * 
	 */
	public Double getProfundidadeMedia() {
		return this.profundidadeMedia;
	}

	/**
	 * 
	 */
	public void setProfundidadeMedia(Double profundidadeMedia) {
		this.profundidadeMedia = profundidadeMedia;
	}

	/**
	 * 
	 */
	public MetodoExtracao getMetodoExtracao() {
		return this.metodoExtracao;
	}

	/**
	 * 
	 */
	public void setMetodoExtracao(MetodoExtracao metodoExtracao) {
		this.metodoExtracao = metodoExtracao;
	}
		
	/**
	 * Entidade que representa a Finalidade de Uso do tipo Mineração.
	 */
	@OneToMany(mappedBy = "mineracao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<MineracaoSubstanciaMineral> substanciaMinerais = new ArrayList<MineracaoSubstanciaMineral>();
	
	/**
	 * 
	 */
	public List<MineracaoSubstanciaMineral> getSubstanciaMinerais() {
		return substanciaMinerais;
	}
	
	public TipoTratamentoEfluente getTipoTratamento() {
		return tipoTratamento;
	}
	
	public void setTipoTratamento(TipoTratamentoEfluente tipoTratamento) {
		this.tipoTratamento = tipoTratamento;
	}
}