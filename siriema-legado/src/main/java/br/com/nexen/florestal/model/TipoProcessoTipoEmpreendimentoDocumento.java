package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.*;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Classe TipoProcesso TipoEmpreendimento Documento
 * 
 * @author Helton M. Leite
 * @since 27/04/2011
 * @version 1.0
 * @see Documento
 * @see TipoProcesso
 * @see TipoEmpreendimento
 */
@Entity
@Table(name = "f_TipoProcessoTipoEmpreendimentoDocumento")
@NamedQueries( { @NamedQuery(name = "findAllTipoProcessoTipoEmpreendimentoDocumentoByTipoProcesso", query = "Select tp From TipoProcessoTipoEmpreendimentoDocumento tp "
		+ " Where tp.tipoProcesso.pkTipoProcesso = :fkTipoProcesso "),
				 @NamedQuery(name = "TipoProcessoTipoEmpreendimentoDocumento.getDocumentos", query = "Select tp From TipoProcessoTipoEmpreendimentoDocumento tp "
			+ " Where tp.tipoProcesso.pkTipoProcesso = :fkTipoProcesso and tp.tipoEmpreendimento.pkTipoEmpreendimento = :fkTipoEmpreendimento"),
			@NamedQuery(name = "TipoProcessoTipoEmpreendimentoDocumento.getDocumentosPessoaFisica", query = "Select tp From TipoProcessoTipoEmpreendimentoDocumento tp "
					+ " Where tp.tipoProcesso.pkTipoProcesso = :fkTipoProcesso and tp.tipoEmpreendimento.pkTipoEmpreendimento = :fkTipoEmpreendimento" +
					" and tp.documento.requeridoPF = 1"),
					@NamedQuery(name = "TipoProcessoTipoEmpreendimentoDocumento.getDocumentosPessoaJuridica", query = "Select tp From TipoProcessoTipoEmpreendimentoDocumento tp "
							+ " Where tp.tipoProcesso.pkTipoProcesso = :fkTipoProcesso and tp.tipoEmpreendimento.pkTipoEmpreendimento = :fkTipoEmpreendimento" +
							" and tp.documento.requeridoPJ = 1"),
						 @NamedQuery(name = "TipoProcessoTipoEmpreendimentobyDocumento", query = "Select tp From TipoProcessoTipoEmpreendimentoDocumento tp "
									+ " Where tp.tipoProcesso.pkTipoProcesso = :fkTipoProcesso and tp.tipoEmpreendimento.pkTipoEmpreendimento = :fkTipoEmpreendimento " +
									"and tp.documento.pkDocumento = :fkDocumento")})
			
public class TipoProcessoTipoEmpreendimentoDocumento implements Serializable {

	private static final long serialVersionUID = -638165391905697894L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkTipoProcessoTipoEmpreendimentoDocumento;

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

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoEmpreendimento.class )
	@JoinColumn( name = "fkTipoEmpreendimento" )
	private TipoEmpreendimento tipoEmpreendimento;


	/**
	 * Documento Obrigatório ou Opcional..
	 * (0 = Opcional, 1 = Obrigatório)
	 */
	private boolean docObrigatorio;

	@Transient
	private String keyDocumentoParticipante;


	/**
	 * Retorna o valor do pkTipoProcessoTipoEmpreendimentoDocumento.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoProcessoTipoEmpreendimentoDocumento() {
		return this.pkTipoProcessoTipoEmpreendimentoDocumento;
	}

	/**
	 * Define o valor do atributo pkTipoProcessoTipoEmpreendimentoDocumento.
	 * 
	 * @param pkTipoProcessoTipoEmpreendimentoDocumento
	 *            Integer
	 */
	public void setPkTipoProcessoTipoEmpreendimentoDocumento( Integer pkTipoProcessoTipoEmpreendimentoDocumento ) {
		this.pkTipoProcessoTipoEmpreendimentoDocumento = pkTipoProcessoTipoEmpreendimentoDocumento;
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
	 * @return the tipoEmpreendimento
	 */
	public TipoEmpreendimento getTipoEmpreendimento() {
		return tipoEmpreendimento;
	}

	/**
	 * @param tipoEmpreendimento
	 *            the tipoEmpreendimento to set
	 */
	public void setTipoEmpreendimento( TipoEmpreendimento tipoEmpreendimento ) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	public boolean isDocObrigatorio() {
		return docObrigatorio;
	}

	public void setDocObrigatorio( boolean docObrigatorio ) {
		this.docObrigatorio = docObrigatorio;
	}
	
	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkTipoProcessoTipoEmpreendimentoDocumento = ["
				+ this.pkTipoProcessoTipoEmpreendimentoDocumento + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoProcessoTipoEmpreendimentoDocumento> findAll() {
		String order[] = { "" };
		return QueryUtil.<TipoProcessoTipoEmpreendimentoDocumento> findAll( TipoProcessoTipoEmpreendimentoDocumento.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<TipoProcessoTipoEmpreendimentoDocumento> findAll( Filter filter ) {
		return new PageIterator<TipoProcessoTipoEmpreendimentoDocumento>( TipoProcessoTipoEmpreendimentoDocumento.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoProcessoDocumento
	 */
	public static TipoProcessoTipoEmpreendimentoDocumento findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( TipoProcessoTipoEmpreendimentoDocumento.class, pk );
	}

	/**
	 * Retorna uma lista com todos os documento e tipo de empreendimentos por
	 * tipo de processo
	 */
	public static List<TipoProcessoTipoEmpreendimentoDocumento> findAllTipoProcessoTipoEmpreendimentoDocumentoByTipoProcesso( Integer pkTipoProcesso ) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "fkTipoProcesso", pkTipoProcesso );
		return QueryUtil.<TipoProcessoTipoEmpreendimentoDocumento> getResultListFromNamedQuery( "findAllTipoProcessoTipoEmpreendimentoDocumentoByTipoProcesso", criteria );
	}

	public static List<TipoProcessoTipoEmpreendimentoDocumento> findAllTipoProcessoTipoEmpreendimentoDocumentoByTipoProcesso( Integer pkTipoProcesso, EntityManager em ) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "fkTipoProcesso", pkTipoProcesso );
		return QueryUtil.<TipoProcessoTipoEmpreendimentoDocumento> getResultListFromNamedQuery( "findAllTipoProcessoTipoEmpreendimentoDocumentoByTipoProcesso", criteria, em );
	}

	/**
	 * Retorna uma lista com todos os documentos de TipoProcessoTipoEmpreendimentoDocumento
	 * por TipoProcesso e TipoEmpreendimento
	 */
	public static List<TipoProcessoTipoEmpreendimentoDocumento> findAllByTipoProcessoTipoEmpreendimento( TipoProcesso tipoProcesso, TipoEmpreendimento tipoEmpreendimento ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "fkTipoProcesso", tipoProcesso.getPkTipoProcesso() );
		map.put( "fkTipoEmpreendimento", tipoEmpreendimento.getPkTipoEmpreendimento() );
		return QueryUtil.<TipoProcessoTipoEmpreendimentoDocumento> getResultListFromNamedQuery( "TipoProcessoTipoEmpreendimentoDocumento.getDocumentos", map );
	}

	/**
	 * Retorna uma lista com todos os documentos de TipoProcessoTipoEmpreendimentoDocumento
	 * por TipoProcesso e TipoEmpreendimento
	 */
	public static List<TipoProcessoTipoEmpreendimentoDocumento> findAllByTipoProcessoTipoEmpreendimentoPessoaFisica(Integer pkTipoProcesso, Integer pkTipoEmpreendimento) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkTipoProcesso", pkTipoProcesso);
		map.put("fkTipoEmpreendimento", pkTipoEmpreendimento);
		return QueryUtil.<TipoProcessoTipoEmpreendimentoDocumento> getResultListFromNamedQuery(
				"TipoProcessoTipoEmpreendimentoDocumento.getDocumentosPessoaFisica", map);
	}

	/**
	 * Retorna uma lista com todos os documentos de TipoProcessoTipoEmpreendimentoDocumento
	 * por TipoProcesso e TipoEmpreendimento
	 */
	public static List<TipoProcessoTipoEmpreendimentoDocumento> findAllByTipoProcessoTipoEmpreendimentoPessoaJuridica(Integer pkTipoProcesso, Integer pkTipoEmpreendimento) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkTipoProcesso", pkTipoProcesso);
		map.put("fkTipoEmpreendimento", pkTipoEmpreendimento);
		return QueryUtil.<TipoProcessoTipoEmpreendimentoDocumento> getResultListFromNamedQuery(
				"TipoProcessoTipoEmpreendimentoDocumento.getDocumentosPessoaJuridica", map);
	}
	
	/**
	 * Retorna um objeto desta classe pelo TipoProcesso, Tipo Empreendimento e Documento.
	 * 
	 * @param fkTipoProcesso, pkTipoEmpreendimento, pkDocumento
	 *            Integer Identificador do objeto.
	 * @return TipoProcessoTipoEmpreendimentoDocumento
	 */
	public static TipoProcessoTipoEmpreendimentoDocumento findByTipoProcessoTipoEmpreendimentobyDocumento(Integer fkTipoProcesso, Integer fkTipoEmpreendimento, Integer fkDocumento ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkTipoProcesso", fkTipoProcesso);
		map.put("fkTipoEmpreendimento", fkTipoEmpreendimento);
		map.put("fkDocumento", fkDocumento);
		return QueryUtil.<TipoProcessoTipoEmpreendimentoDocumento>getSingleResultFromNamedQuery("TipoProcessoTipoEmpreendimentobyDocumento", map);
	}

	public String getKeyDocumentoParticipante() {
		return keyDocumentoParticipante;
	}

	public void setKeyDocumentoParticipante(String keyDocumentoParticipante) {
		this.keyDocumentoParticipante = keyDocumentoParticipante;
	}
}
