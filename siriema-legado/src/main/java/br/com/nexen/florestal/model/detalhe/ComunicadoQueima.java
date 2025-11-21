package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ComunicadoQueima.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a atividade de comunicado de queima (queima controlada) .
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
 * @see Licenca
 * @see TipoQueimaControlada
 * @see Processo
 */

@Entity
@Table( name = "f_comunicadoqueima" )
public class ComunicadoQueima implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkComunicadoQueima;

	/**
	 * Área total da queima controlada (ha).
	 */

	private Double areaTotalQueimaControlada;

	/**
	 * Descreva o objetivo da queima controlada.
	 */

	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String objetivoQueimaControlada;

	/**
	 * Área limítrofe da queima.
	 */
	@Enumerated( EnumType.ORDINAL )
	private AreaQueimaLimitrofe areaQueimaLimitrofe;

	public enum AreaQueimaLimitrofe {
		Sim, Não
	}

	/**
	 * Se a área da queima contém restos de exploração florestal..
	 */
	@Enumerated( EnumType.ORDINAL )
	private AreaQueimaRestoExploracao areaQueimaRestoExploracao;

	public enum AreaQueimaRestoExploracao {
		Sim, Não
	}

	/**
	 * Descreva as Informações Complementares da queima controlada.
	 */

	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String informacaoComplementar;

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
	@ManyToOne( targetEntity = TipoQueimaControlada.class )
	@JoinColumn( name = "fktipoQueimaControlada" )
	private TipoQueimaControlada tipoQueimaControlada;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkprocesso" )
	private Processo processo;

	/**
	 * Retorna o valor do pkComunicadoQueima.
	 * 
	 * @return int
	 */
	public Integer getPkComunicadoQueima() {
		return this.pkComunicadoQueima;
	}

	/**
	 * Define o valor do atributo pkComunicadoQueima.
	 * 
	 * @param pkComunicadoQueima
	 *            int
	 */
	public void setPkComunicadoQueima( Integer pkComunicadoQueima ) {
		this.pkComunicadoQueima = pkComunicadoQueima;
	}

	/**
	 * Retorna o valor do areaTotalQueimaControlada.
	 * 
	 * @return double
	 */
	public Double getAreaTotalQueimaControlada() {
		return this.areaTotalQueimaControlada;
	}

	/**
	 * Define o valor do atributo areaTotalQueimaControlada.
	 * 
	 * @param areaTotalQueimaControlada
	 *            double
	 */
	public void setAreaTotalQueimaControlada( Double areaTotalQueimaControlada ) {
		this.areaTotalQueimaControlada = areaTotalQueimaControlada;
	}

	/**
	 * Retorna o valor do objetivoQueimaControlada.
	 * 
	 * @return java.lang.String
	 */
	public java.lang.String getObjetivoQueimaControlada() {
		return this.objetivoQueimaControlada;
	}

	/**
	 * Define o valor do atributo objetivoQueimaControlada.
	 * 
	 * @param objetivoQueimaControlada
	 *            java.lang.String
	 */
	public void setObjetivoQueimaControlada( java.lang.String objetivoQueimaControlada ) {
		this.objetivoQueimaControlada = objetivoQueimaControlada;
	}

	/**
	 * @return the areaQueimaLimitrofe
	 */
	public AreaQueimaLimitrofe getAreaQueimaLimitrofe() {
		return areaQueimaLimitrofe;
	}

	/**
	 * @param areaQueimaLimitrofe
	 *            the areaQueimaLimitrofe to set
	 */
	public void setAreaQueimaLimitrofe( AreaQueimaLimitrofe areaQueimaLimitrofe ) {
		this.areaQueimaLimitrofe = areaQueimaLimitrofe;
	}

	/**
	 * @return the areaQueimaRestoExploracao
	 */
	public AreaQueimaRestoExploracao getAreaQueimaRestoExploracao() {
		return areaQueimaRestoExploracao;
	}

	/**
	 * @param areaQueimaRestoExploracao
	 *            the areaQueimaRestoExploracao to set
	 */
	public void setAreaQueimaRestoExploracao( AreaQueimaRestoExploracao areaQueimaRestoExploracao ) {
		this.areaQueimaRestoExploracao = areaQueimaRestoExploracao;
	}

	/**
	 * Retorna o valor da informacaoComplementar.
	 * 
	 * @return java.lang.String
	 */
	public java.lang.String getInformacaoComplementar() {
		return this.informacaoComplementar;
	}

	public Integer getDistanciaImasul() {
		return distanciaImasul;
	}

	public void setDistanciaImasul( Integer distanciaImasul ) {
		this.distanciaImasul = distanciaImasul;
	}

	/**
	 * Define o valor do atributo informacaoComplementar.
	 * 
	 * @param informacaoComplementar
	 *            java.lang.String
	 */
	public void setInformacaoComplementar( java.lang.String informacaoComplementar ) {
		this.informacaoComplementar = informacaoComplementar;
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
	 * Define o valor do atributo/objeto tipoQueimaControlada.
	 * 
	 * @param tipoQueimaControlada
	 *            TipoQueimaControlada
	 */
	public void setTipoQueimaControlada( TipoQueimaControlada tipoQueimaControlada ) {
		this.tipoQueimaControlada = tipoQueimaControlada;
	}

	/**
	 * Retorna o valor do objeto tipoQueimaControlada.
	 * 
	 * @return TipoQueimaControlada
	 */
	public TipoQueimaControlada getTipoQueimaControlada() {
		return this.tipoQueimaControlada;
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
		return "pkComunicadoQueima = [" + this.pkComunicadoQueima + "], tipoQueimaControlada = ["
				+ this.tipoQueimaControlada + "], areaTotalQueimaControlada = ["
				+ this.areaTotalQueimaControlada + "], objetivoQueimaControlada = ["
				+ this.objetivoQueimaControlada + "], areaQueimaLimitrofe = [" + this.areaQueimaLimitrofe
				+ "], areaQueimaRestoExploracao = [" + this.areaQueimaRestoExploracao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ComunicadoQueima> findAll() {
		String order[] = { "tipoQueimaControlada" };
		return QueryUtil.findAll( ComunicadoQueima.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<ComunicadoQueima> findAll( Filter filter ) {
		return new PageIterator<ComunicadoQueima>( ComunicadoQueima.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ComunicadoQueima
	 */
	public static ComunicadoQueima findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( ComunicadoQueima.class, pk );
	}

	/**
	 * Retorna o detalhe de Comunicado Queima de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static ComunicadoQueima findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( ComunicadoQueima.class, map, em );
	}

}
