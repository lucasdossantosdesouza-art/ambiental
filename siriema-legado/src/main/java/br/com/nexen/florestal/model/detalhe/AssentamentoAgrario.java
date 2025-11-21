package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade AssentamentoAgrario.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a atividade de Assentamento de Reforma Agrária.
 * </p>
 * <p>
 * Copyright: SGI/Órgão Ambiental - 2011
 * </p>
 * <p>
 * Company: SGI/Imasul
 * </p>
 * 
 * @author Marcelo C. Souza
 * @version 1.0
 * @see Licenca
 * @see Processo
 */

@Entity
@Table( name = "f_assentamentoAgrario" )
public class AssentamentoAgrario implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkAssentamentoAgrario;

	/**
	 * Número de Familias a serem Assentadas).
	 */

	private Integer numeroFamilia;

	/**
	 * Descreve o nome do Projeto de Assentamento
	 */

	private String projetoAssentamento;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

	/**
	 * Área Remanescente do Imóvel..
	 */

	private Double areaRemanescente;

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
	 * Retorna o valor do pkAssentamentoAgrario.
	 * 
	 * @return int
	 */
	public Integer getPkAssentamentoAgrario() {
		return this.pkAssentamentoAgrario;
	}

	/**
	 * Define o valor do atributo pkAssentamentoAgrario.
	 * 
	 * @param pkAssentamentoAgrario
	 *            int
	 */
	public void setPkAssentamentoAgrario( Integer pkAssentamentoAgrario ) {
		this.pkAssentamentoAgrario = pkAssentamentoAgrario;
	}

	/**
	 * Retorna o valor de numeroFamilia.
	 * 
	 * @return integer
	 */
	public Integer getNumeroFamilia() {
		return this.numeroFamilia;
	}

	/**
	 * Define o valor do atributo numeroFamilia.
	 * 
	 * @param numeroFamilia
	 *            integer
	 */
	public void setNumeroFamilia( Integer numeroFamilia ) {
		this.numeroFamilia = numeroFamilia;
	}

	/**
	 * Retorna o valor de projetoAssentamento.
	 * 
	 * @return java.lang.String
	 */
	public String getProjetoAssentamento() {
		return this.projetoAssentamento;
	}

	/**
	 * Define o valor do atributo projetoAssentamento.
	 * 
	 * @param projetoAssentamento
	 *            java.lang.String
	 */
	public void setProjetoAssentamento( String projetoAssentamento ) {
		this.projetoAssentamento = projetoAssentamento;
	}

	public Integer getDistanciaImasul() {
		return distanciaImasul;
	}

	public void setDistanciaImasul( Integer distanciaImasul ) {
		this.distanciaImasul = distanciaImasul;
	}

	public Double getAreaRemanescente() {
		return areaRemanescente;
	}

	public void setAreaRemanescente( Double areaRemanescente ) {
		this.areaRemanescente = areaRemanescente;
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
	 * @return the processo
	 */
	public Processo getProcesso() {
		return processo;
	}

	/**
	 * @param processo
	 *            the processo to set
	 */
	public void setProcesso( Processo processo ) {
		this.processo = processo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkAssentamentoAgrario = [" + this.pkAssentamentoAgrario + "], numeroFamilia = ["
				+ this.numeroFamilia + "], projetoAssentamento = [" + this.projetoAssentamento + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AssentamentoAgrario> findAll() {
		String order[] = { "projetoAssentamento" };
		return QueryUtil.findAll( AssentamentoAgrario.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<AssentamentoAgrario> findAll( Filter filter ) {
		return new PageIterator<AssentamentoAgrario>( AssentamentoAgrario.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AssentamentoAgrario
	 */
	public static AssentamentoAgrario findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( AssentamentoAgrario.class, pk );
	}

	/**
	 * Retorna o detalhe de AssentamentoAgrario de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static AssentamentoAgrario findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( AssentamentoAgrario.class, map, em );
	}

}
