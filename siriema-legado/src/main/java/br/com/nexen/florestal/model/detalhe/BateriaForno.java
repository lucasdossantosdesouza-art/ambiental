package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Collection;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.com.nexen.xfweb.util.QueryUtil;

@Entity
@Table(name = "f_BateriaForno")
@NamedQuery(name="BateriaForno.findAllByCarvoaria", query = "Select bf From BateriaForno bf Where bf.carvoaria.pkCarvoaria = :pkCarvoaria")
public class BateriaForno implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer id;
	
	/**
	 * Nome da Bateria
	 */

	private String nome;

	/**
	 * Nome da Bateria
	 */

	private Double areaBateria;
	
	/**
	 * Distancia mínima de Coleção Hídrica (min. 200m)..
	 */

	private Double distanciaColecaoHidrica;

	/**
	 * Distancia mínima de Rodovias (min. 500m)..
	 */

	private Double distanciaRodovia;

	/**
	 * Distancia mínima de Perímetro Urbano ou Concentração Habitacional (min 3km)..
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
	 * Outro destino para o carvão produzido..
	 */

	@Column( length = 80 )
	private String outrosDestino;

	/**
	 * Quantidade de mão de obra empregada no setor administrativo..
	 */

	private Integer maoObraAdm;

	/**
	 * Quantidade de mão de obra empregada no setor produtivo..
	 */

	private Integer maoObraProducao;

	/**
	 * Quantidade de mão de obra empregada em outros setores..
	 */

	private Integer maoObraOutro;

	
	@ManyToOne( targetEntity = Carvoaria.class )
	@JoinColumn( name = "carvoaria_id" )
	private Carvoaria carvoaria;
	
	@Transient
	private Collection<CarvoariaTipoForno> carvoariaTiposFornos;
	
	@Transient
	private Collection<CarvoariaFonteMateriaPrimaCarvoaria> carvoariaFontesMateriaPrimaCarvoaria;

	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Double getAreaBateria() {
		return areaBateria;
	}

	public void setAreaBateria(Double areaBateria) {
		this.areaBateria = areaBateria;
	}

	public Double getDistanciaColecaoHidrica() {
		return distanciaColecaoHidrica;
	}

	public void setDistanciaColecaoHidrica(Double distanciaColecaoHidrica) {
		this.distanciaColecaoHidrica = distanciaColecaoHidrica;
	}

	public Double getDistanciaRodovia() {
		return distanciaRodovia;
	}

	public void setDistanciaRodovia(Double distanciaRodovia) {
		this.distanciaRodovia = distanciaRodovia;
	}

	public Double getDistanciaPerimetroUrbano() {
		return distanciaPerimetroUrbano;
	}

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

	public String getOutrosDestino() {
		return outrosDestino;
	}

	public void setOutrosDestino(String outrosDestino) {
		this.outrosDestino = outrosDestino;
	}

	public Integer getMaoObraAdm() {
		return maoObraAdm;
	}

	public void setMaoObraAdm(Integer maoObraAdm) {
		this.maoObraAdm = maoObraAdm;
	}

	public Integer getMaoObraProducao() {
		return maoObraProducao;
	}

	public void setMaoObraProducao(Integer maoObraProducao) {
		this.maoObraProducao = maoObraProducao;
	}

	public Integer getMaoObraOutro() {
		return maoObraOutro;
	}

	public void setMaoObraOutro(Integer maoObraOutro) {
		this.maoObraOutro = maoObraOutro;
	}

	public Carvoaria getCarvoaria() {
		return carvoaria;
	}

	public void setCarvoaria(Carvoaria carvoaria) {
		this.carvoaria = carvoaria;
	}

	public Collection<CarvoariaTipoForno> getCarvoariaTiposFornos() {
		return carvoariaTiposFornos;
	}

	public void setCarvoariaTiposFornos(
			Collection<CarvoariaTipoForno> carvoariaTiposFornos) {
		this.carvoariaTiposFornos = carvoariaTiposFornos;
	}

	public Collection<CarvoariaFonteMateriaPrimaCarvoaria> getCarvoariaFontesMateriaPrimaCarvoaria() {
		return carvoariaFontesMateriaPrimaCarvoaria;
	}

	public void setCarvoariaFontesMateriaPrimaCarvoaria(
			Collection<CarvoariaFonteMateriaPrimaCarvoaria> carvoariaFontesMateriaPrimaCarvoaria) {
		this.carvoariaFontesMateriaPrimaCarvoaria = carvoariaFontesMateriaPrimaCarvoaria;
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<BateriaForno> findAll() {
		String order[] = { "areaBateria" };
		return QueryUtil.findAll( BateriaForno.class, order ).listIterator();
	}
	
	public static List<BateriaForno> findByCarvoaria( Carvoaria carvoaria, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkCarvoaria", carvoaria.getPkCarvoaria() );
		return QueryUtil.getResultListFromNamedQuery( "BateriaForno.findAllByCarvoaria", map, em );
	}

}
