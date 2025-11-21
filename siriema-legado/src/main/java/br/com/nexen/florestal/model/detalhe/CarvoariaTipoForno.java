package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade CarvoariaTipoForno.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre uma carvoaria e um tipo de forno .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Ronaldo Florence
 * @version 1.0
 * @see BateriaForno
 * @see TipoForno
 */

@Entity
@Table( name = "f_carvoariatipoforno" )
@NamedQuery( name = "CarvoariaTipoForno.findByBateriaForno", query = "Select ctf From CarvoariaTipoForno ctf Where ctf.bateriaForno.id = :id" )
public class CarvoariaTipoForno implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkCarvoariaTipoForno;

	/**
	 * Quantidade de fornos para esse tipo de forno em uma carvoaria..
	 */

	private Integer qtdeForno;

	/**
	 * Área dos fornos para esse tipo de forno em uma carvoaria..
	 */
	private Double areaFornos;

	/**
	 * Produção dos fornos para esse tipo de forno em uma carvoaria..
	 */

	private Double producaoForno;

	/**
	 * Quantidade de fornadas para esse tipo de forno em uma carvoaria..
	 */

	private Double qtdeFornada;

	/**
	 * Capacidade de Produção dos fornos para esse tipo de forno em uma
	 * carvoaria em um mês..
	 */

	private Double capacidadeMes;

	/**
	 * Capacidade de Produção dos fornos para esse tipo de forno em uma
	 * carvoaria em um ano..
	 */

	private Double capacidadeAno;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = BateriaForno.class )
	@JoinColumn( name = "bateriaForno_id" )
	private BateriaForno bateriaForno;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoForno.class )
	@JoinColumn( name = "fktipoForno" )
	private TipoForno tipoForno;

	/**
	 * Retorna o valor do pkCarvoariaTipoForno.
	 * 
	 * @return Integer
	 */
	public Integer getPkCarvoariaTipoForno() {
		return this.pkCarvoariaTipoForno;
	}

	/**
	 * Define o valor do atributo pkCarvoariaTipoForno.
	 * 
	 * @param pkCarvoariaTipoForno
	 *            Integer
	 */
	public void setPkCarvoariaTipoForno( Integer pkCarvoariaTipoForno ) {
		this.pkCarvoariaTipoForno = pkCarvoariaTipoForno;
	}

	/**
	 * Retorna o valor do qtdeForno.
	 * 
	 * @return Integer
	 */
	public Integer getQtdeForno() {
		return this.qtdeForno;
	}

	/**
	 * Define o valor do atributo qtdeForno.
	 * 
	 * @param qtdeForno
	 *            Integer
	 */
	public void setQtdeForno( Integer qtdeForno ) {
		this.qtdeForno = qtdeForno;
	}


	public void setAreaFornos( Double areaFornos ) {
		this.areaFornos = areaFornos;
	}

	public Double getAreaFornos() {
		return areaFornos;
	}

	/**
	 * Retorna o valor do producaoForno.
	 * 
	 * @return Double
	 */
	public Double getProducaoForno() {
		return this.producaoForno;
	}

	/**
	 * Define o valor do atributo producaoForno.
	 * 
	 * @param producaoForno
	 *            Double
	 */
	public void setProducaoForno( Double producaoForno ) {
		this.producaoForno = producaoForno;
	}

	/**
	 * Retorna o valor do qtdeFornada.
	 * 
	 * @return Integer
	 */
	public Double getQtdeFornada() {
		return this.qtdeFornada;
	}

	/**
	 * Define o valor do atributo qtdeFornada.
	 * 
	 * @param qtdeFornada
	 *            Integer
	 */
	public void setQtdeFornada( Double qtdeFornada ) {
		this.qtdeFornada = qtdeFornada;
	}

	/**
	 * Retorna o valor do capacidadeMes.
	 * 
	 * @return Double
	 */
	public Double getCapacidadeMes() {
		return this.capacidadeMes;
	}

	/**
	 * Define o valor do atributo capacidadeMes.
	 * 
	 * @param capacidadeMes
	 *            Double
	 */
	public void setCapacidadeMes( Double capacidadeMes ) {
		this.capacidadeMes = capacidadeMes;
	}

	/**
	 * Retorna o valor do capacidadeAno.
	 * 
	 * @return Double
	 */
	public Double getCapacidadeAno() {
		return this.capacidadeAno;
	}

	public BateriaForno getBateriaForno() {
		return bateriaForno;
	}

	public void setBateriaForno(BateriaForno bateriaForno) {
		this.bateriaForno = bateriaForno;
	}

	/**
	 * Define o valor do atributo capacidadeAno.
	 * 
	 * @param capacidadeAno
	 *            Double
	 */
	public void setCapacidadeAno( Double capacidadeAno ) {
		this.capacidadeAno = capacidadeAno;
	}

	/**
	 * Define o valor do atributo/objeto carvoaria.
	 * 
	 * @param carvoaria
	 *            Carvoaria
	 */
	public void setCarvoaria( BateriaForno carvoaria ) {
		this.bateriaForno = carvoaria;
	}

	/**
	 * Retorna o valor do objeto carvoaria.
	 * 
	 * @return Carvoaria
	 */
	public BateriaForno getCarvoaria() {
		return this.bateriaForno;
	}

	/**
	 * Define o valor do atributo/objeto tipoForno.
	 * 
	 * @param tipoForno
	 *            TipoForno
	 */
	public void setTipoForno( TipoForno tipoForno ) {
		this.tipoForno = tipoForno;
	}

	/**
	 * Retorna o valor do objeto tipoForno.
	 * 
	 * @return TipoForno
	 */
	public TipoForno getTipoForno() {
		return this.tipoForno;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkCarvoariaTipoForno = [" + this.pkCarvoariaTipoForno + "], qtdeForno = [" + this.qtdeForno
				+ "], producaoForno = [" + this.producaoForno
				+ "], qtdeFornada = [" + this.qtdeFornada + "], capacidadeMes = [" + this.capacidadeMes
				+ "], capacidadeAno = [" + this.capacidadeAno + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CarvoariaTipoForno> findAll() {
		String order[] = { "qtdeForno" };
		return QueryUtil.findAll( CarvoariaTipoForno.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<CarvoariaTipoForno> findAll( Filter filter ) {
		return new PageIterator<CarvoariaTipoForno>( CarvoariaTipoForno.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CarvoariaTipoForno
	 */
	public static CarvoariaTipoForno findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( CarvoariaTipoForno.class, pk );
	}

	public static List<CarvoariaTipoForno> findAllByBateriaForno( BateriaForno bateriaForno ) {
		Map<String, Object> map = new Hashtable<String, Object>( 1 );
		map.put( "id", bateriaForno.getId() );

		return QueryUtil.getResultListFromNamedQuery( "CarvoariaTipoForno.findByBateriaForno", map );
	}

	public static List<CarvoariaTipoForno> findAllByBateriaForno( BateriaForno bateriaForno, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>( 1 );
		map.put( "id", bateriaForno.getId() );

		return QueryUtil.getResultListFromNamedQuery( "CarvoariaTipoForno.findByBateriaForno", map, em );
	}
}
