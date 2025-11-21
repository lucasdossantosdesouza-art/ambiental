package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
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

import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Tct.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Título de Cotas de Reserva
 * Legal ao Órgão Ambiental - Tct
 * </p>
 * <p>
 * Copyright: SGI/Imasul. Copyright (c) 2011
 * </p>
 * <p>
 * Company: SGI/Imasul
 * </p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.1
 * @see TctImovelBeneficiado
 * @see Licenca
 * @see Processo
 * @see Imovel
 */

@Entity
@Table( name = "f_tct" )
@NamedQuery( name = "findTctByProcesso", query = "Select ev From Tct ev Where ev.processo.pkProcesso = :pkProcesso" )
public class Tct implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkTct;

	/**
	 * Área Requerida (Número de Cotas) em (ha)..
	 */

	private Double cotas;

	/**
	 * Número do Título de Cotas a ser Desmembrado ou Retificado..
	 */

	@Column( length = 10 )
	private String tituloDesmembramentoRetificacao;

	/**
	 * Tipologia Vegetal ..
	 */

	@Column( length = 80 )
	private String tipologiaVegetal;

	/**
	 * Regime do Titulo de Cotas..
	 */

	private Regime regime;

	public enum Regime {
		SERVIDAO_FLORESTAL( "Servidão Florestal" ), RESERVA_LEGAL( "Reserva Legal" );
		private final String nome;

		private Regime( String nome ) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}

	}

	/**
	 * Validade do Titulo de Cotas..
	 */

	private Integer validade;

	/**
	 * MicroBacia do Imóvel..
	 */

	@Column( length = 50 )
	private String microbaciaImovel;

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
	 * Retorna o valor do pkTct.
	 * 
	 * @return Integer
	 */
	public Integer getPkTct() {
		return this.pkTct;
	}

	/**
	 * Define o valor do atributo pkTct.
	 * 
	 * @param pkTct
	 *            Integer
	 */
	public void setPkTct( Integer pkTct ) {
		this.pkTct = pkTct;
	}

	public Double getCotas() {
		return cotas;
	}

	public void setCotas( Double cotas ) {
		this.cotas = cotas;
	}

	public String getTituloDesmembramentoRetificacao() {
		return tituloDesmembramentoRetificacao;
	}

	public void setTituloDesmembramentoRetificacao( String tituloDesmembramentoRetificacao ) {
		this.tituloDesmembramentoRetificacao = tituloDesmembramentoRetificacao;
	}

	public String getTipologiaVegetal() {
		return tipologiaVegetal;
	}

	public void setTipologiaVegetal( String tipologiaVegetal ) {
		this.tipologiaVegetal = tipologiaVegetal;
	}

	public Regime getRegime() {
		return regime;
	}

	public void setRegime( Regime regime ) {
		this.regime = regime;
	}

	public Integer getValidade() {
		return validade;
	}

	public void setValidade( Integer validade ) {
		this.validade = validade;
	}

	public String getMicrobaciaImovel() {
		return microbaciaImovel;
	}

	public void setMicrobaciaImovel( String microbaciaImovel ) {
		this.microbaciaImovel = microbaciaImovel;
	}

	public Integer getDistanciaImasul() {
		return distanciaImasul;
	}

	public void setDistanciaImasul( Integer distanciaImasul ) {
		this.distanciaImasul = distanciaImasul;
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

	public List<TctImovelBeneficiado> getTctImoveisBeneficiados() {
		return TctImovelBeneficiado.findAllByTct( this );
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTct = [" + this.pkTct + "], cotas = [" + this.cotas
				+ "], tituloDesmembramentoRetificacao = [" + this.tituloDesmembramentoRetificacao
				+ "], tipologiaVegetal = [" + this.tipologiaVegetal + "], regime = [" + this.regime
				+ "], validade = [" + this.validade + "], microbacia = [" + this.microbaciaImovel
				+ "], distanciaImasul = [" + this.distanciaImasul + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Tct> findAll() {
		String order[] = { "cotas" };
		return QueryUtil.findAll( Tct.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Tct> findAll( Filter filter ) {
		return new PageIterator<Tct>( Tct.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Tct
	 */
	public static Tct findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Tct.class, pk );
	}

	public static Tct findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findTctByProcesso", map, em );
	}
}
