package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name = "f_CTEDocumento")
@NamedQuery(name="findAllCTEDocumentoByCteAndStatus", query="Select cd From CTEDocumento cd Where cd.cte.pkCte = :fkCte " +
		" And cd.status = :status")
public class CTEDocumento implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6117296326332210008L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCTEDocumento;

	/**
	 * Define o objeto referência.
	 */
	@ManyToOne(targetEntity = Documento.class)
	@JoinColumn(name = "fkDocumento")
	private Documento documento;

	/**
	 * .
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRecebimento;

	/**
	 * Define o objeto referência.
	 */
	@ManyToOne(targetEntity = Cte.class)
	@JoinColumn(name = "fkCte")
	private Cte cte;

	/**
	 * Representa o caminho para o documento digitalizado recebido
	 */
	private String arquivo;

	/**
	 * Define o status
	 */
	private Integer status;

	/**
	 * Representa o status Pendente
	 */
	public static final int PENDENTE = 0;

	/**
	 * Representa o status Aprovado
	 */
	public static final int APROVADO = 1;

	/**
	 * Retorna o valor do pkCTEDocumento.
	 * 
	 * @return Integer
	 */
	public Integer getPkCTEDocumento() {
		return this.pkCTEDocumento;
	}

	/**
	 * Define o valor do atributo pkCTEDocumento.
	 * 
	 * @param pkCTEDocumento
	 *            Integer
	 */
	public void setPkCTEDocumento(Integer pkCTEDocumento) {
		this.pkCTEDocumento = pkCTEDocumento;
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

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Cte getCte() {
		return cte;
	}

	public void setCte(Cte cte) {
		this.cte = cte;
	}

	public Date getDataRecebimento() {
		return dataRecebimento;
	}

	public void setDataRecebimento(Date dataRecebimento) {
		this.dataRecebimento = dataRecebimento;
	}

	/**
	 * 
	 * @return TODO: RETIRAR CODIGO DE APRESENTACAO DESSE METODO
	 */
	public String getAprovado() {
		if (this.status == CTEDocumento.APROVADO) {
			return "<img src=\"../../core/theme/Default/Icons/button_yes.gif\" height=\"20\" width=\"16\">";
		}
		return "";
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkCTEDocumento = [" + this.pkCTEDocumento + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CTEDocumento> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(CTEDocumento.class, order).listIterator();
	}

	public static PageIterator<CTEDocumento> findAll(Filter filter) {
		return new PageIterator<CTEDocumento>(CTEDocumento.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CTEDocumento
	 */
	public static CTEDocumento findByPrimaryKey(Integer pk) {
		return (CTEDocumento) QueryUtil.find(CTEDocumento.class, pk);
	}

	public static Iterator<CTEDocumento> findByCteAndStatus(Cte cte,
			Integer status) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkCte", cte.getPkCte());
		map.put("status", status);

		return QueryUtil.<CTEDocumento> getResultListFromNamedQuery(
				"findAllCTEDocumentoByCteAndStatus", map).listIterator();

	}

}
