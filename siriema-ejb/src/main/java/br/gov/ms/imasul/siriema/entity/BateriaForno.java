package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_BateriaForno")
@NamedQueries({
	@NamedQuery(name = "BateriaForno.findAllByCarvoaria", query = "Select a1 From BateriaForno a1 Where a1.carvoaria = :carvoaria")
})
public class BateriaForno extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private String nome;
		
	/**
	 * 
	 */
	private Double areaBateria;
		
	/**
	 * 
	 */
	private Double distanciaColecaoHidrica;
		
	/**
	 * 
	 */
	private Double distanciaRodovia;
		
	/**
	 * 
	 */
	private Double distanciaPerimetroUrbano;
		
	/**
	 * Destino do carvão produzido..
	 */

	private DestinoCarvao destinoCarvao;

	public enum DestinoCarvao {
		COMERCIO( "Comércio" ), INDUSTRIA( "Indústria" ), OUTRO( "Outros" );

		private final String nome;

		private DestinoCarvao( String nome ) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	}
		
	/**
	 * Localização dos Fornos..
	 */

	private LocalizacaoForno localizacaoForno;

	public enum LocalizacaoForno {
		PROPRIA( "Área Própria" ), TERCEIRO( "Área de Terceiros" );

		private final String nome;

		private LocalizacaoForno( String nome ) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	}
		
	/**
	 * 
	 */
	private String outrosDestino;
		
	/**
	 * 
	 */
	private Integer maoObraAdm;
		
	/**
	 * 
	 */
	private Integer maoObraProducao;
		
	/**
	 * 
	 */
	private Integer maoObraOutro;
		
	/**
	 * 
	 */
	@JoinColumn(name = "carvoaria_id")
	@ManyToOne(targetEntity = Carvoaria.class)
	private Carvoaria carvoaria;
				
	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}
		
	/**
	 * 
	 */
	public Double getAreaBateria() {
		return this.areaBateria;
	}

	/**
	 * 
	 */
	public void setAreaBateria(Double areaBateria) {
		this.areaBateria = areaBateria;
	}
		
	/**
	 * 
	 */
	public Double getDistanciaColecaoHidrica() {
		return this.distanciaColecaoHidrica;
	}

	/**
	 * 
	 */
	public void setDistanciaColecaoHidrica(Double distanciaColecaoHidrica) {
		this.distanciaColecaoHidrica = distanciaColecaoHidrica;
	}
		
	/**
	 * 
	 */
	public Double getDistanciaRodovia() {
		return this.distanciaRodovia;
	}

	/**
	 * 
	 */
	public void setDistanciaRodovia(Double distanciaRodovia) {
		this.distanciaRodovia = distanciaRodovia;
	}
		
	/**
	 * 
	 */
	public Double getDistanciaPerimetroUrbano() {
		return this.distanciaPerimetroUrbano;
	}

	/**
	 * 
	 */
	public void setDistanciaPerimetroUrbano(Double distanciaPerimetroUrbano) {
		this.distanciaPerimetroUrbano = distanciaPerimetroUrbano;
	}
		
	public DestinoCarvao getDestinoCarvao() {
		return destinoCarvao;
	}

	public void setDestinoCarvao(DestinoCarvao destinoCarvao) {
		this.destinoCarvao = destinoCarvao;
	}

	public LocalizacaoForno getLocalizacaoForno() {
		return localizacaoForno;
	}

	public void setLocalizacaoForno(LocalizacaoForno localizacaoForno) {
		this.localizacaoForno = localizacaoForno;
	}

	/**
	 * 
	 */
	public String getOutrosDestino() {
		return this.outrosDestino;
	}

	/**
	 * 
	 */
	public void setOutrosDestino(String outrosDestino) {
		this.outrosDestino = outrosDestino;
	}
		
	/**
	 * 
	 */
	public Integer getMaoObraAdm() {
		return this.maoObraAdm;
	}

	/**
	 * 
	 */
	public void setMaoObraAdm(Integer maoObraAdm) {
		this.maoObraAdm = maoObraAdm;
	}
		
	/**
	 * 
	 */
	public Integer getMaoObraProducao() {
		return this.maoObraProducao;
	}

	/**
	 * 
	 */
	public void setMaoObraProducao(Integer maoObraProducao) {
		this.maoObraProducao = maoObraProducao;
	}
		
	/**
	 * 
	 */
	public Integer getMaoObraOutro() {
		return this.maoObraOutro;
	}

	/**
	 * 
	 */
	public void setMaoObraOutro(Integer maoObraOutro) {
		this.maoObraOutro = maoObraOutro;
	}
		
	/**
	 * 
	 */
	public Carvoaria getCarvoaria() {
		return this.carvoaria;
	}

	/**
	 * 
	 */
	public void setCarvoaria(Carvoaria carvoaria) {
		this.carvoaria = carvoaria;
	}
					
	/**
	 * 
	 */
	@OneToMany(mappedBy = "bateriaForno", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<CarvoariaTipoForno> carvoariaTipoFornos = new ArrayList<CarvoariaTipoForno>();
	
	/**
	 * 
	 */
	public List<CarvoariaTipoForno> getCarvoariaTipoFornos() {
		return carvoariaTipoFornos;
	}
		
	public void setCarvoariaTipoFornos(List<CarvoariaTipoForno> carvoariaTipoFornos) {
		this.carvoariaTipoFornos = carvoariaTipoFornos;
	}

	/**
	 * 
	 */
	@OneToMany(mappedBy = "bateriaForno", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<CarvoariaFonteMateriaPrimaCarvoaria> carvoariaFonteMateriaPrimaCarvoarias = new ArrayList<CarvoariaFonteMateriaPrimaCarvoaria>();
	
	/**
	 * 
	 */
	public List<CarvoariaFonteMateriaPrimaCarvoaria> getCarvoariaFonteMateriaPrimaCarvoarias() {
		return carvoariaFonteMateriaPrimaCarvoarias;
	}

	public void setCarvoariaFonteMateriaPrimaCarvoarias(
			List<CarvoariaFonteMateriaPrimaCarvoaria> carvoariaFonteMateriaPrimaCarvoarias) {
		this.carvoariaFonteMateriaPrimaCarvoarias = carvoariaFonteMateriaPrimaCarvoarias;
	}
		
}
		