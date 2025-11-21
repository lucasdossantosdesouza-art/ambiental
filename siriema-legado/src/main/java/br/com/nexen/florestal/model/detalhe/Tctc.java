package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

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
 * Title: Model de representação da entidade Tctc.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Termo de Compensação de
 * Reserva Legal por Título de Cotas - TCTC nÓRGÃO AMBIENTAL .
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
@Table( name = "f_tctc" )
@NamedQuery( name = "findTctcByProcesso", query = "Select t From Tctc t Where t.processo.pkProcesso = :pkProcesso" )
public class Tctc implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkTctc;

	/**
	 * Área Reserva Legal..
	 */

	private Double areaReservaLegal;

	/**
	 * Área Inexistente de Reserva Legal..
	 */

	private Double areaInexistenteReservaLegal;

	/**
	 * Número do Título de Cotas (TCT) do Imóvel que será Utilizado para Compensar a Inexistencia da Reserva
	 * Legal
	 */

	private String tct;

	/**
	 * Matricula da Doação ref. a Unidade de Conservação Beneficiada pela Doação de Área Inexistente de
	 * Reserva
	 * Legal do Possuídor..
	 */

	/**
	 * Validade do Titulo de Cotas..
	 */

	private Integer validade;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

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
	 * Retorna o valor do pkTctc.
	 * 
	 * @return Integer
	 */
	public Integer getPkTctc() {
		return this.pkTctc;
	}

	/**
	 * Define o valor do atributo pkTctc.
	 * 
	 * @param pkTctc
	 *            Integer
	 */
	public void setPkTctc( Integer pkTctc ) {
		this.pkTctc = pkTctc;
	}

	public Double getAreaInexistenteReservaLegal() {
		return areaInexistenteReservaLegal;
	}

	public void setAreaInexistenteReservaLegal( Double areaInexistenteReservaLegal ) {
		this.areaInexistenteReservaLegal = areaInexistenteReservaLegal;
	}

	public Integer getDistanciaImasul() {
		return distanciaImasul;
	}

	public void setDistanciaImasul( Integer distanciaImasul ) {
		this.distanciaImasul = distanciaImasul;
	}

	public Double getAreaReservaLegal() {
		return areaReservaLegal;
	}

	public void setAreaReservaLegal( Double areaReservaLegal ) {
		this.areaReservaLegal = areaReservaLegal;
	}

	public String getTct() {
		return tct;
	}

	public void setTct( String tct ) {
		this.tct = tct;
	}

	public Integer getValidade() {
		return validade;
	}

	public void setValidade( Integer validade ) {
		this.validade = validade;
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
		return "pkTctc = [" + this.pkTctc + "], areaInexistenteReservaLegal = ["
				+ this.areaInexistenteReservaLegal + "], distanciaImasul = [" + this.distanciaImasul
				+ "], areaReservaLegal [" + this.areaReservaLegal + "], tct =[" + this.tct
				+ "], validade = [" + this.validade + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Tctc> findAll() {
		String order[] = { "areaReservaLegal" };
		return QueryUtil.findAll( Tctc.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Tctc> findAll( Filter filter ) {
		return new PageIterator<Tctc>( Tctc.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Tctc
	 */
	public static Tctc findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Tctc.class, pk );
	}

	public static Tctc findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findTctcByProcesso", map, em );
	}
}
