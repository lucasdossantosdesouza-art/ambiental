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
 * Title: Model de representação da entidade Tcrc.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Termo de Compromisso de
 * Restauração de Reserva Legal em Condomínio nÓRGÃO AMBIENTAL .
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
@Table( name = "f_tcrc" )
@NamedQuery( name = "findTcrcByProcesso", query = "Select t From Tcrc t Where t.processo.pkProcesso = :pkProcesso" )
public class Tcrc implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkTcrc;

	/**
	 * Área Inexistente de Reserva Legal..
	 */

	private Double areaInexistenteReservaLegal;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

	/**
	 * Período Previsto para a Execução do Projeto Tecnico (anos)..
	 */

	private Integer periodoProjetoTecnico;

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
	 * Retorna o valor do pkTcrc.
	 * 
	 * @return Integer
	 */
	public Integer getPkTcrc() {
		return this.pkTcrc;
	}

	/**
	 * Define o valor do atributo pkTcrc.
	 * 
	 * @param pkTcrc
	 *            Integer
	 */
	public void setPkTcrc( Integer pkTcrc ) {
		this.pkTcrc = pkTcrc;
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

	public Integer getPeriodoProjetoTecnico() {
		return periodoProjetoTecnico;
	}

	public void setPeriodoProjetoTecnico( Integer periodoProjetoTecnico ) {
		this.periodoProjetoTecnico = periodoProjetoTecnico;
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
		return "pkTcrc = [" + this.pkTcrc + "], areaInexistenteReservaLegal = ["
				+ this.areaInexistenteReservaLegal + "], distanciaImasul = [" + this.distanciaImasul
				+ "], periodoProjetoTecnico = [" + this.periodoProjetoTecnico + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Tcrc> findAll() {
		String order[] = { "areaInexistenteReservaLegal" };
		return QueryUtil.findAll( Tcrc.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Tcrc> findAll( Filter filter ) {
		return new PageIterator<Tcrc>( Tcrc.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Tcrc
	 */
	public static Tcrc findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Tcrc.class, pk );
	}

	public static Tcrc findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findTcrcByProcesso", map, em );
	}
}
