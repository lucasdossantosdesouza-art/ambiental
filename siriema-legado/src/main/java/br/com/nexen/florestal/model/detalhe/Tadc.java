package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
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

import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Tadc.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Termo de Averbação Definitiva
 * de Reserva Legal em Condominio nÓRGÃO AMBIENTAL .
 * </p>
 * <p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.1
 * @see Licenca
 * @see Processo
 * @see Imovel
 */

@Entity
@Table( name = "f_tadc" )
@NamedQuery( name = "findTadcByProcesso", query = "Select t From Tadc t Where t.processo.pkProcesso = :pkProcesso" )
public class Tadc implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkTadc;

	/**
	 * Área Reserva Legal..
	 */

	private Double areaReservaLegal;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

	/**
	 * Número do TAPC caso o Requerente esteja solicitando um processo de TADC que já tem um TAPC emitido pelo Imasul..
	 */
	@Column( length = 10 )
	private String numeroTapc;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Licenca.class )
	@JoinColumn( name = "fklicenca" )
	private Licenca licenca;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkprocesso" )
	private Processo processo;

	/**
	 * Retorna o valor do pkTadc.
	 * 
	 * @return Integer
	 */
	public Integer getPkTadc() {
		return this.pkTadc;
	}

	/**
	 * Define o valor do atributo pkTadc.
	 * 
	 * @param pkTadc
	 *            Integer
	 */
	public void setPkTadc( Integer pkTadc ) {
		this.pkTadc = pkTadc;
	}

	public Double getAreaReservaLegal() {
		return areaReservaLegal;
	}

	public void setAreaReservaLegal( Double areaReservaLegal ) {
		this.areaReservaLegal = areaReservaLegal;
	}

	public Integer getDistanciaImasul() {
		return distanciaImasul;
	}

	public void setDistanciaImasul( Integer distanciaImasul ) {
		this.distanciaImasul = distanciaImasul;
	}

	public String getNumeroTapc() {
		return numeroTapc;
	}

	public void setNumeroTapc(String numeroTapc) {
		this.numeroTapc = numeroTapc;
	}

	/**
	 * Define o valor do atributo/objeto licenca.
	 * 
	 * @param licenca
	 *            Licenca
	 */
	public void setLicenca( Licenca licenca ) {
		this.licenca = licenca;
	}

	/**
	 * Retorna o valor do objeto licenca.
	 * 
	 * @return Licenca
	 */
	public Licenca getLicenca() {
		return this.licenca;
	}

	/**
	 * Define o valor do atributo/objeto processo.
	 * 
	 * @param processo
	 *            Processo
	 */
	public void setProcesso( Processo processo ) {
		this.processo = processo;
	}

	/**
	 * Retorna o valor do objeto processo.
	 * 
	 * @return Processo
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTadc = [" + this.pkTadc + "], areaReservaLegal = [" + this.areaReservaLegal
				+ "], distanciaImasul = [" + this.distanciaImasul + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Tadc> findAll() {
		String order[] = { "areaReservaLegal" };
		return QueryUtil.findAll( Tadc.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Tadc> findAll( Filter filter ) {
		return new PageIterator<Tadc>( Tadc.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Tadc
	 */
	public static Tadc findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Tadc.class, pk );
	}

	public static Tadc findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findTadcByProcesso", map, em );
	}
}
