package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.ReusoAgua;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * @author lcmaia
 * 
 */
@Entity
@Table(name = "f_FinalidadeUso")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.STRING, length = 5)
public class FinalidadeUso extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String descricaoTipoTratamento;
	
	/**
	 * DBO do lançamento.
	 */
	private Double dbo;
		
	/**
	 * Temperatura.
	 */
	private Double temperatura;
		
	/**
	 * Nitrôgenio Amoniacal Total do lançamento.
	 */
	private Double nitrogenioAmoniacalTotal;
		
	/**
	 * Fósforo Total do lançamento.
	 */
	private Double fosforoTotal;
		
	/**
	 * DBO do lançamento.
	 */
	private Double mediaDbo;
		
	/**
	 * Nitrôgenio Amoniacal Total do lançamento.
	 */
	private Double mediaNitrogenioAmoniacalTotal;
		
	/**
	 * Fósforo Total do lançamento.
	 */
	private Double mediaFosforoTotal;
	
	/**
	 *Temperatura média.
	 */
	private Double mediaTemperatura;
	
	/**
	 * Identifica se a Finalidade de Uso faz Reuso da Água.
	 */
	@Column(name = "reusoAgua_id")
	@Enumerated(EnumType.ORDINAL)
	private ReusoAgua reusoAgua;

	private Boolean anteriorADataDaResolucaoCERHMSQuarentaEQuatro;

	public FinalidadeUso() {
		super();
	}

	/**
	 * 
	 */
	public ReusoAgua getReusoAgua() {
		return this.reusoAgua;
	}

	/**
	 * 
	 */
	public void setReusoAgua(ReusoAgua reusoAgua) {
		this.reusoAgua = reusoAgua;
	}

	public String getDescricaoTipoTratamento() {
		return descricaoTipoTratamento;
	}

	public void setDescricaoTipoTratamento(String descricaoTipoTratamento) {
		this.descricaoTipoTratamento = descricaoTipoTratamento;
	}
	
	/**
	 * 
	 */
	public Double getDbo() {
		return this.dbo;
	}

	/**
	 * 
	 */
	public void setDbo(Double dbo) {
		this.dbo = dbo;
	}
		
	/**
	 * 
	 */
	public Double getTemperatura() {
		return this.temperatura;
	}

	/**
	 * 
	 */
	public void setTemperatura(Double temperatura) {
		this.temperatura = temperatura;
	}
		
	/**
	 * 
	 */
	public Double getNitrogenioAmoniacalTotal() {
		return this.nitrogenioAmoniacalTotal;
	}

	/**
	 * 
	 */
	public void setNitrogenioAmoniacalTotal(Double nitrogenioAmoniacalTotal) {
		this.nitrogenioAmoniacalTotal = nitrogenioAmoniacalTotal;
	}
		
	/**
	 * 
	 */
	public Double getFosforoTotal() {
		return this.fosforoTotal;
	}

	/**
	 * 
	 */
	public void setFosforoTotal(Double fosforoTotal) {
		this.fosforoTotal = fosforoTotal;
	}
		
	/**
	 * 
	 */
	public Double getMediaDbo() {
		return this.mediaDbo;
	}

	/**
	 * 
	 */
	public void setMediaDbo(Double mediaDbo) {
		this.mediaDbo = mediaDbo;
	}
		
	/**
	 * 
	 */
	public Double getMediaNitrogenioAmoniacalTotal() {
		return this.mediaNitrogenioAmoniacalTotal;
	}

	/**
	 * 
	 */
	public void setMediaNitrogenioAmoniacalTotal(Double mediaNitrogenioAmoniacalTotal) {
		this.mediaNitrogenioAmoniacalTotal = mediaNitrogenioAmoniacalTotal;
	}
		
	/**
	 * 
	 */
	public Double getMediaFosforoTotal() {
		return this.mediaFosforoTotal;
	}

	/**
	 * 
	 */
	public void setMediaFosforoTotal(Double mediaFosforoTotal) {
		this.mediaFosforoTotal = mediaFosforoTotal;
	}

	public Double getMediaTemperatura() {
		return mediaTemperatura;
	}

	public void setMediaTemperatura(Double mediaTemperatura) {
		this.mediaTemperatura = mediaTemperatura;
	}

	public Boolean getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro() {
		return anteriorADataDaResolucaoCERHMSQuarentaEQuatro;
	}

	public void setAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(Boolean anteriorADataDaResolucaoCERHMSQuarentaEQuatro) {
		this.anteriorADataDaResolucaoCERHMSQuarentaEQuatro = anteriorADataDaResolucaoCERHMSQuarentaEQuatro;
	}

	public String getDescricaoDataLicencaAnteriorADataDaResolucaoCERHMSQuarentaEQuatro() {
		return anteriorADataDaResolucaoCERHMSQuarentaEQuatro != null && anteriorADataDaResolucaoCERHMSQuarentaEQuatro ? "Sim" : "Não";
	}
}
