package br.com.nexen.florestal.model;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

import static javax.persistence.GenerationType.IDENTITY;

/**
 * <p>Title: Model de representação da entidade Documento. </p>
 * <p>Project: Controle Florestal. Sistema de Controle Florestal.</p>
 * <p>Description: Essa entidade representa um documento a ser apresentado na entrada de um processo .</p>
 * <p>Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004</p>
 * <p>Company: Nexen Tecnologia </p>
 * @author Letícia
 * @version 1.0
 * @see TipoProcessoDocumento
 * @see ProcessoDocumento
 */

@Entity
@Table(name = "f_Documento")
@NamedQueries({
		@NamedQuery(name = "Documento.findDocumentoByNome", query = "Select doc From Documento doc Where doc.nome like :nome")
})
public class Documento implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1858646650625128476L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkDocumento;

	/**
	 * Nome do documento..
	 */
	private String nome;

	/**
	 * Descrição do documento..
	 */
	@Lob
	@Basic(fetch = FetchType.EAGER)
	private String descricao;
	
	private Integer requeridoPF;
	
	private Integer requeridoPJ;

	/**
	 * Entidade que representa os formatos possiveis de cada documento
	 */
	@Transient
	private List<DocumentoTipoArquivo> documentoTipoArquivos = new ArrayList<DocumentoTipoArquivo>();

	private Integer prioridadeOrdenacao;

	/**
	 * .
	 */
	public static final int SIM = 1;
	
	/**
	 * .
	 */
	public static final int NAO = 0;

	public static final String COMPROVANTE_DE_RESIDENCIA = "COMPROVANTE DE RESIDÊNCIA";

	public static final String COPIA_CPF = "CPF (cópia)";

	/**
	 * Retorna o valor do pkDocumento.
	 * @return Integer
	 */
	public Integer getPkDocumento() {
		return this.pkDocumento;
	}

	/**
	 * Define o valor do atributo pkDocumento.
	 * @param pkDocumento Integer
	 */
	public void setPkDocumento(Integer pkDocumento) {
		this.pkDocumento = pkDocumento;
	}

	/**
	 * Retorna o valor do nome.
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * @param nome String
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do descricao.
	 * @return String
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * Define o valor do atributo descricao.
	 * @param descricao String
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * @return String
	 */
	public String toString() {
		return "pkDocumento = [" + this.pkDocumento + "], nome = [" + this.nome
				+ "], descricao = [" + this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * @return Iterator
	 */
	public static Iterator<Documento> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Documento.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * @param filter
	 * @return
	 */
	public static PageIterator<Documento>  findAll(Filter filter) {
		return new PageIterator<Documento> (Documento.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * @param pk Integer Identificador do objeto.
	 * @return Documento
	 */
	public static Documento findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Documento.class, pk);
	}

	public Integer getRequeridoPF() {
		return requeridoPF;
	}

	public void setRequeridoPF(Integer requeridoPF) {
		this.requeridoPF = requeridoPF;
	}

	public Integer getRequeridoPJ() {
		return requeridoPJ;
	}

	public void setRequeridoPJ(Integer requeridoPJ) {
		this.requeridoPJ = requeridoPJ;
	}

	public void setDocumentoTipoArquivos(List<DocumentoTipoArquivo> documentoTipoArquivos) {
		this.documentoTipoArquivos = documentoTipoArquivos;
	}

	public List<DocumentoTipoArquivo> getDocumentoTipoArquivos() {
		if(documentoTipoArquivos==null || documentoTipoArquivos.isEmpty()){
			Map<String, Object> criteria = new HashMap<String, Object>();
			criteria.put("documento", this.getPkDocumento());
			return QueryUtil.<DocumentoTipoArquivo> getResultListFromNamedQuery(
					"DocumentoTipoArquivo.findAllByDocumento", criteria);
		} else {
			return documentoTipoArquivos;
		}


	}

	public static Documento findDocumentoByNome(String nome) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("nome", nome);
		return QueryUtil.getSingleResult("Documento.findDocumentoByNome", criteria);
	}

	public Integer getPrioridadeOrdenacao() {
		return prioridadeOrdenacao;
	}

	public void setPrioridadeOrdenacao(Integer prioridadeOrdenacao) {
		this.prioridadeOrdenacao = prioridadeOrdenacao;
	}
}
