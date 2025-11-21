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

import br.gov.ms.imasul.siriema.domain.TipoAproveitamento;
import br.gov.ms.imasul.siriema.domain.TipoTurbina;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;

/**
 * Entidade que representa a Finalidade de Uso do tipo Geração de Energia por Hidrelétrica.
 */
@Entity
@Table(name = "f_Hidreletrica")
@DiscriminatorValue(value = "hidre")
public class Hidreletrica extends FinalidadeUso {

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
	 * Energia Firme.
	 */
	private Double energiaFirme;

	/**
	 * Extensão do Trecho Reduzido.
	 */
	private Double extensaoTrechoReduzido;

	/**
	 * Número de Unidades Geradoras.
	 */
	private Integer numeroUnidadesGeradoras;

	/**
	 * Potência Instalada.
	 */
	private Double potenciaInstalada;

	/**
	 * Vazão do Trecho Reduzido.
	 */
	private Double vazaoTrechoReduzido;

	/**
	 * Vazão Turbinada.
	 */
	private Double vazaoTurbinada;

	/**
	 * Tipo de Aproveitamento utilizado pela Hidrelétrica.
	 */
	@Column(name = "tipoAproveitamento_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAproveitamento tipoAproveitamento;
		
	/**
	 * Tipo de Turbina utilizado pela Hidrelétrica.
	 */
	@Column(name = "tipoTurbina_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoTurbina tipoTurbina;
		
	/**
	 * Unidade de medida referente à Vazão do Trecho Reduzido.
	 */
	
	@Column(name = "unidadeVazaoTrechoReduzido_id")
	@Enumerated(EnumType.ORDINAL)
	private UnidadeVazao unidadeVazaoTrechoReduzido;
		
	/**
	 * Unidade de medida referente à Vazão Turbinada.
	 */
	@JoinColumn(name = "unidadeVazaoTurbinada_id")
	@ManyToOne(targetEntity = Unidade.class)
	private Unidade unidadeVazaoTurbinada;
	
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
	public Double getEnergiaFirme() {
		return this.energiaFirme;
	}

	/**
	 * 
	 */
	public void setEnergiaFirme(Double energiaFirme) {
		this.energiaFirme = energiaFirme;
	}

	/**
	 * 
	 */
	public Double getExtensaoTrechoReduzido() {
		return this.extensaoTrechoReduzido;
	}

	/**
	 * 
	 */
	public void setExtensaoTrechoReduzido(Double extensaoTrechoReduzido) {
		this.extensaoTrechoReduzido = extensaoTrechoReduzido;
	}

	/**
	 * 
	 */
	public Integer getNumeroUnidadesGeradoras() {
		return this.numeroUnidadesGeradoras;
	}

	/**
	 * 
	 */
	public void setNumeroUnidadesGeradoras(Integer numeroUnidadesGeradoras) {
		this.numeroUnidadesGeradoras = numeroUnidadesGeradoras;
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
	public Double getVazaoTrechoReduzido() {
		return this.vazaoTrechoReduzido;
	}

	/**
	 * 
	 */
	public void setVazaoTrechoReduzido(Double vazaoTrechoReduzido) {
		this.vazaoTrechoReduzido = vazaoTrechoReduzido;
	}

	/**
	 * 
	 */
	public Double getVazaoTurbinada() {
		return this.vazaoTurbinada;
	}

	/**
	 * 
	 */
	public void setVazaoTurbinada(Double vazaoTurbinada) {
		this.vazaoTurbinada = vazaoTurbinada;
	}

	/**
	 * 
	 */
	public TipoAproveitamento getTipoAproveitamento() {
		return this.tipoAproveitamento;
	}

	public UnidadeVazao getUnidadeVazaoTrechoReduzido() {
		return unidadeVazaoTrechoReduzido;
	}

	public void setUnidadeVazaoTrechoReduzido(
			UnidadeVazao unidadeVazaoTrechoReduzido) {
		this.unidadeVazaoTrechoReduzido = unidadeVazaoTrechoReduzido;
	}
	
	public void setTipoAproveitamento(TipoAproveitamento tipoAproveitamento) {
		this.tipoAproveitamento = tipoAproveitamento;
	}
		
	/**
	 * 
	 */
	public TipoTurbina getTipoTurbina() {
		return this.tipoTurbina;
	}

	/**
	 * 
	 */
	public void setTipoTurbina(TipoTurbina tipoTurbina) {
		this.tipoTurbina = tipoTurbina;
	}
		
	/**
	 * 
	 */
	public Unidade getUnidadeVazaoTurbinada() {
		return this.unidadeVazaoTurbinada;
	}

	/**
	 * 
	 */
	public void setUnidadeVazaoTurbinada(Unidade unidadeVazaoTurbinada) {
		this.unidadeVazaoTurbinada = unidadeVazaoTurbinada;
	}

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Geração de Energia por Hidrelétrica.
	 */
	@OneToMany(mappedBy = "hidreletrica", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PrevisaoGeracaoHidreletrica> mesesAnos = new ArrayList<PrevisaoGeracaoHidreletrica>();
	
	/**
	 * 
	 */
	public List<PrevisaoGeracaoHidreletrica> getMesesAnos() {
		return mesesAnos;
	}

}