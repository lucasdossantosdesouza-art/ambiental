package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name = "f_CTEDocumentoRequisitado")
@NamedQueries( { @NamedQuery(name = "findCTEDocumentoRequisitadoByDocumento", query = "Select cdr From CTEDocumentoRequisitado cdr"
		+ " Where cdr.documento.pkDocumento =:fkDocumento") })
public class CTEDocumentoRequisitado implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4450809573162184337L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCTEDocumentoRequisitado;

	/**
	 * Define o atributo de referencia para o objeto Documento
	 */
	@ManyToOne(targetEntity = Documento.class)
	@JoinColumn(name = "fkDocumento")
	private Documento documento;

	/**
	 * Retorna o valor do pkCTEDocumentoRequisitado.
	 * 
	 * @return Integer
	 */
	public Integer getPkCTEDocumentoRequisitado() {
		return this.pkCTEDocumentoRequisitado;
	}

	/**
	 * Define o valor do atributo pkCTEDocumentoRequisitado.
	 * 
	 * @param pkCTEDocumentoRequisitado
	 *            Integer
	 */
	public void setPkCTEDocumentoRequisitado(Integer pkCTEDocumentoRequisitado) {
		this.pkCTEDocumentoRequisitado = pkCTEDocumentoRequisitado;
	}

	/**
	 * Define o valor do atributo/objeto documento.
	 * 
	 * @param documento
	 *            Documento
	 */
	public void setDocumento(Documento documento) {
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
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkCTEDocumentoRequisitado = [" + this.pkCTEDocumentoRequisitado + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CTEDocumentoRequisitado> findAll() {
		return QueryUtil.findAll(CTEDocumentoRequisitado.class).listIterator();
	}

	public static PageIterator<CTEDocumentoRequisitado> findAll(Filter filter) {
		return new PageIterator<CTEDocumentoRequisitado>(CTEDocumentoRequisitado.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CTEDocumentoRequisitado
	 */
	public static CTEDocumentoRequisitado findByPrimaryKey(Integer pk) {
		return QueryUtil.find(CTEDocumentoRequisitado.class, pk);
	}

	/**
	 * Retorna os documentos que ainda não foram inseridos
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<Documento> findDocumentosRestantes(Filter filter) {
		String qry = "Select d From Documento d Where d.pkDocumento not in ("
				+ " Select cdr.documento.pkDocumento From CTEDocumentoRequisitado cdr " + ")";

		return new PageIterator<Documento>(Documento.class, filter, qry, "d");
	}

	public static CTEDocumentoRequisitado findByDocumento(Integer fkDocumento) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkDocumento", fkDocumento);
		return QueryUtil.getSingleResultFromNamedQuery("findCTEDocumentoRequisitadoByDocumento",
				criteria);
	}
}
