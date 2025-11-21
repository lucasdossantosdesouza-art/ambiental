package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TipoProcessoDocumento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre um tipo de processo e os documentos que se fazem
 * necessarios para o mesmo .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia
 * @version 1.0
 * @see Documento
 * @see TipoProcesso
 */
@Entity
@Table( name = "f_TipoProcessoDocumento" )
@NamedQueries( { @NamedQuery( name = "TipoProcessoDocumento.findByTipoProcesso", query = "Select tptd From TipoProcessoDocumento tptd Where tptd.tipoProcesso.pkTipoProcesso = :pkTipoProcesso" ),

	@NamedQuery( name = "TipoProcessoDocumento.findByTipoProcessoPessoaFisicaGRF", query = "Select doc From Documento doc, ReferenciaDocumento referenciaDoc " +
			" Where doc.pkDocumento = referenciaDoc.documento.pkDocumento" +
			" and doc.requeridoPF = 1 and referenciaDoc.documentoReferente IN (br.com.nexen.florestal.model.DocumentoReferente.PESSOA_GRF)"  ),

	@NamedQuery(name = "TipoProcessoDocumento.findByTipoProcessoPessoaFisica", query = "Select tptd From TipoProcessoDocumento tptd, Documento doc" +
				" WHERE tptd.tipoProcesso.pkTipoProcesso = :pkTipoProcesso" +
				" AND doc.pkDocumento = tptd.documento.pkDocumento " +
				" AND doc.requeridoPF = 1"),

	@NamedQuery( name = "TipoProcessoDocumento.findByTipoProcessoPessoaJuridica", query = "Select tptd From TipoProcessoDocumento tptd, Documento doc" +
			" Where tptd.tipoProcesso.pkTipoProcesso = :pkTipoProcesso " +
			" AND doc.pkDocumento = tptd.documento.pkDocumento " +
			" AND doc.requeridoPJ = 1 " ),

	@NamedQuery( name = "TipoProcessoDocumento.findByTipoProcessoPessoaJuridicaGRF", query = "Select doc From Documento doc, ReferenciaDocumento referenciaDoc " +
			" Where doc.pkDocumento = referenciaDoc.documento.pkDocumento" +
			" and doc.requeridoPJ = 1 and referenciaDoc.documentoReferente IN (br.com.nexen.florestal.model.DocumentoReferente.PESSOA_GRF)"  ),

			@NamedQuery(name = "TipoProcessoDocumentoByTipoProcessoAndDocumento", query = "Select tpd From TipoProcessoDocumento tpd "
			+ " Where tpd.tipoProcesso.pkTipoProcesso = :fkTipoProcesso " +
			"and tpd.documento.pkDocumento = :fkDocumento")
} )
public class TipoProcessoDocumento implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8274149078833640548L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkTipoProcessoDocumento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Documento.class )
	@JoinColumn( name = "fkDocumento" )
	private Documento documento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoProcesso.class )
	@JoinColumn( name = "fkTipoProcesso" )
	private TipoProcesso tipoProcesso;

	private boolean docObrigatorio;

	/**
	 * Retorna o valor do pkTipoProcessoDocumento.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoProcessoDocumento() {
		return this.pkTipoProcessoDocumento;
	}

	/**
	 * Define o valor do atributo pkTipoProcessoDocumento.
	 * 
	 * @param pkTipoProcessoDocumento
	 *            Integer
	 */
	public void setPkTipoProcessoDocumento( Integer pkTipoProcessoDocumento ) {
		this.pkTipoProcessoDocumento = pkTipoProcessoDocumento;
	}

	/**
	 * Define o valor do atributo fkDocumento.
	 * 
	 * @param fkDocumento
	 *            Integer
	 */

	/**
	 * Define o valor do atributo/objeto documento.
	 * 
	 * @param documento
	 *            Documento
	 */
	public void setDocumento( Documento documento ) {
		this.documento = documento;
	}

	/**
	 * Retorna o valor do objeto documento.
	 * 
	 * @return Documento
	 */
	public Documento getDocumento() {
		return this.documento;
	}

	/**
	 * Define o valor do atributo/objeto tipoProcesso.
	 * 
	 * @param tipoProcesso
	 *            TipoProcesso
	 */
	public void setTipoProcesso( TipoProcesso tipoProcesso ) {
		this.tipoProcesso = tipoProcesso;
	}

	/**
	 * Retorna o valor do objeto tipoProcesso.
	 * 
	 * @return TipoProcesso
	 */
	public TipoProcesso getTipoProcesso() {
		return this.tipoProcesso;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkTipoProcessoDocumento = [" + this.pkTipoProcessoDocumento + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoProcessoDocumento> findAll() {
		String order[] = { "" };
		return QueryUtil.<TipoProcessoDocumento> findAll( TipoProcessoDocumento.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<TipoProcessoDocumento> findAll( Filter filter ) {
		return new PageIterator<TipoProcessoDocumento>( TipoProcessoDocumento.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoProcessoDocumento
	 */
	public static TipoProcessoDocumento findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( TipoProcessoDocumento.class, pk );
	}

	/**
	 * Método para receuprar a lista pelo tipo de processo
	 * 
	 * @param pkTipoProcesso
	 * @return
	 */
	public static List<TipoProcessoDocumento> findByTipoProcesso( Integer pkTipoProcesso ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkTipoProcesso", pkTipoProcesso );
		return QueryUtil.getResultListFromNamedQuery( "TipoProcessoDocumento.findByTipoProcesso", map );
	}

	/**
	 * Método para receuprar a lista pelo tipo de processo para pessoas fisicas
	 * 
	 * @param pkTipoProcesso
	 * @return
	 */
	public static List<TipoProcessoDocumento> findByTipoProcessoPessoFisica( Integer pkTipoProcesso ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkTipoProcesso", pkTipoProcesso );
		return QueryUtil.getResultListFromNamedQuery( "TipoProcessoDocumento.findByTipoProcessoPessoaFisica", map );
	}

	public static List<Documento> findByTipoProcessoPessoaFisicaGRF( Integer pkTipoProcesso ) {
		return QueryUtil.getResultListFromNamedQuery( "TipoProcessoDocumento.findByTipoProcessoPessoaFisicaGRF", new HashMap<String, Object>() );
	}

	/**
	 * Método para receuprar a lista pelo tipo de processo para pessoas fisicas
	 * 
	 * @param pkTipoProcesso
	 * @return
	 */
	public static List<TipoProcessoDocumento> findByTipoProcessoPessoJuridica( Integer pkTipoProcesso ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkTipoProcesso", pkTipoProcesso );
		return QueryUtil.getResultListFromNamedQuery( "TipoProcessoDocumento.findByTipoProcessoPessoaJuridica", map );
	}

	public static List<Documento> findByTipoProcessoPessoJuridicaGRF( Integer pkTipoProcesso ) {
		return QueryUtil.getResultListFromNamedQuery( "TipoProcessoDocumento.findByTipoProcessoPessoaJuridicaGRF", new HashMap<String, Object>() );
	}

	public boolean isDocObrigatorio() {
		return docObrigatorio;
	}

	public void setDocObrigatorio( boolean docObrigatorio ) {
		this.docObrigatorio = docObrigatorio;
	}

	/**
	 * Retorna um objeto desta classe pelo TipoProcesso e Documento.
	 *
	 * @param fkTipoProcesso, pkDocumento
	 *            Integer Identificador do objeto.
	 * @return TipoProcessoTipoEmpreendimentoDocumento
	 */
	public static TipoProcessoDocumento findTipoProcessoDocumentoByTipoProcessoAndDocumento(Integer fkTipoProcesso, Integer fkDocumento ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkTipoProcesso", fkTipoProcesso);
		map.put("fkDocumento", fkDocumento);
		return QueryUtil.<TipoProcessoDocumento>getSingleResultFromNamedQuery("TipoProcessoDocumentoByTipoProcessoAndDocumento", map);
	}

}
