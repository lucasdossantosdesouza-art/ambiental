package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_comunicadoqueima")
@AttributeOverride(name = "id", column = @Column(name = "pkComunicadoQueima"))
public class ComunicadoQueima extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double areaTotalQueimaControlada;
		
	/**
	 * 
	 */
	private String objetivoQueimaControlada;
		
	/**
	 * 
	 */
	private Integer areaQueimaLimitrofe;
		
	/**
	 * 
	 */
	private Integer areaQueimaRestoExploracao;
		
	/**
	 * 
	 */
	private String informacaoComplementar;
		
	/**
	 * 
	 */
	private Integer distanciaImasul;
		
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
				
	/**
	 * 
	 */
	@JoinColumn(name = "fktipoQueimaControlada")
	@ManyToOne(targetEntity = TipoQueimaControlada.class)
	private TipoQueimaControlada tipoQueimaControlada;
				
	/**
	 * 
	 */
	public Double getAreaTotalQueimaControlada() {
		return this.areaTotalQueimaControlada;
	}

	/**
	 * 
	 */
	public void setAreaTotalQueimaControlada(Double areaTotalQueimaControlada) {
		this.areaTotalQueimaControlada = areaTotalQueimaControlada;
	}
		
	/**
	 * 
	 */
	public String getObjetivoQueimaControlada() {
		return this.objetivoQueimaControlada;
	}

	/**
	 * 
	 */
	public void setObjetivoQueimaControlada(String objetivoQueimaControlada) {
		this.objetivoQueimaControlada = objetivoQueimaControlada;
	}
		
	/**
	 * 
	 */
	public Integer getAreaQueimaLimitrofe() {
		return this.areaQueimaLimitrofe;
	}

	/**
	 * 
	 */
	public void setAreaQueimaLimitrofe(Integer areaQueimaLimitrofe) {
		this.areaQueimaLimitrofe = areaQueimaLimitrofe;
	}
		
	/**
	 * 
	 */
	public Integer getAreaQueimaRestoExploracao() {
		return this.areaQueimaRestoExploracao;
	}

	/**
	 * 
	 */
	public void setAreaQueimaRestoExploracao(Integer areaQueimaRestoExploracao) {
		this.areaQueimaRestoExploracao = areaQueimaRestoExploracao;
	}
		
	/**
	 * 
	 */
	public String getInformacaoComplementar() {
		return this.informacaoComplementar;
	}

	/**
	 * 
	 */
	public void setInformacaoComplementar(String informacaoComplementar) {
		this.informacaoComplementar = informacaoComplementar;
	}
		
	/**
	 * 
	 */
	public Integer getDistanciaImasul() {
		return this.distanciaImasul;
	}

	/**
	 * 
	 */
	public void setDistanciaImasul(Integer distanciaImasul) {
		this.distanciaImasul = distanciaImasul;
	}
		
	/**
	 * 
	 */
	public Licenca getLicenca() {
		return this.licenca;
	}

	/**
	 * 
	 */
	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}
					
	/**
	 * 
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	/**
	 * 
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}
					
	/**
	 * 
	 */
	public TipoQueimaControlada getTipoQueimaControlada() {
		return this.tipoQueimaControlada;
	}

	/**
	 * 
	 */
	public void setTipoQueimaControlada(TipoQueimaControlada tipoQueimaControlada) {
		this.tipoQueimaControlada = tipoQueimaControlada;
	}
					
}
		