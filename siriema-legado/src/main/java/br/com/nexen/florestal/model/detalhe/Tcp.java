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
 * Title: Model de representação da entidade Tcp.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Termo de Compromisso de
 * Possuídor nÓRGÃO AMBIENTAL .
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
@Table( name = "f_tcp" )
@NamedQuery( name = "findTcpByProcesso", query = "Select t From Tcp t Where t.processo.pkProcesso = :pkProcesso" )
public class Tcp implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkTcp;

	/**
	 * Área Reserva Legal..
	 */

	private Double areaReservaLegal;

	/**
	 * Área Inexistente de Reserva Legal..
	 */

	private Double areaInexistenteReservaLegal;

	/**
	 * Área da Possse..
	 */

	private Double areaPosse;

	/**
	 * Unidade de Conservação Beneficiada pela Doação de Área Inexistente de Reserva Legal do Possuídor..
	 */

	private String uc;

	/**
	 * Matricula da Doação ref. a Unidade de Conservação Beneficiada pela Doação de Área Inexistente de
	 * Reserva
	 * Legal do Possuídor..
	 */

	private String ucMatricula;

	/**
	 * Nº da Folha da Doação ref. a Unidade de Conservação Beneficiada pela Doação de Área Inexistente de
	 * Reserva Legal do Possuídor..
	 */

	private String ucFolha;

	/**
	 * Nº do Livro da Doação ref. a Unidade de Conservação Beneficiada pela Doação de Área Inexistente de
	 * Reserva Legal do Possuídor..
	 */

	private String ucLivro;

	/**
	 * Comarca da Doação ref. a Unidade de Conservação Beneficiada pela Doação de Área Inexistente de Reserva
	 * Legal do Possuídor..
	 */

	private String ucComarca;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

	/**
	 * Documento que Comprava o Tipo de Posse..
	 */

	private String tipoPosse;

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
	 * Retorna o valor do pkTcp.
	 * 
	 * @return Integer
	 */
	public Integer getPkTcp() {
		return this.pkTcp;
	}

	/**
	 * Define o valor do atributo pkTcp.
	 * 
	 * @param pkTcp
	 *            Integer
	 */
	public void setPkTcp( Integer pkTcp ) {
		this.pkTcp = pkTcp;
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

	public Double getAreaPosse() {
		return areaPosse;
	}

	public void setAreaPosse( Double areaPosse ) {
		this.areaPosse = areaPosse;
	}

	public String getUc() {
		return uc;
	}

	public void setUc( String uc ) {
		this.uc = uc;
	}

	public String getUcMatricula() {
		return ucMatricula;
	}

	public void setUcMatricula( String ucMatricula ) {
		this.ucMatricula = ucMatricula;
	}

	public String getUcFolha() {
		return ucFolha;
	}

	public void setUcFolha( String ucFolha ) {
		this.ucFolha = ucFolha;
	}

	public String getUcLivro() {
		return ucLivro;
	}

	public void setUcLivro( String ucLivro ) {
		this.ucLivro = ucLivro;
	}

	public String getUcComarca() {
		return ucComarca;
	}

	public void setUcComarca( String ucComarca ) {
		this.ucComarca = ucComarca;
	}

	public String getTipoPosse() {
		return tipoPosse;
	}

	public void setTipoPosse( String tipoPosse ) {
		this.tipoPosse = tipoPosse;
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
		return "pkTcp = [" + this.pkTcp + "], areaInexistenteReservaLegal = ["
				+ this.areaInexistenteReservaLegal + "], distanciaImasul = [" + this.distanciaImasul
				+ "], areaReservaLegal [" + this.areaReservaLegal + "], areaPosse =[" + this.areaPosse
				+ "], uc = [" + this.uc + "], ucComarca = [" + this.ucComarca + "], ucMatricula = ["
				+ this.ucMatricula + "], ucFolha = [" + this.ucFolha + "], ucLivro = [" + this.ucLivro
				+ "], tipoPosse = [" + this.tipoPosse + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Tcp> findAll() {
		String order[] = { "areaPosse" };
		return QueryUtil.findAll( Tcp.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Tcp> findAll( Filter filter ) {
		return new PageIterator<Tcp>( Tcp.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Tcp
	 */
	public static Tcp findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Tcp.class, pk );
	}

	public static Tcp findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findTcpByProcesso", map, em );
	}
}
