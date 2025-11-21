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
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Esta classe representa as chamadas que aparecem na página inicial do usuário
 * externo (pessoa física e jurídica)
 * 
 * @author gmota
 * 
 */
@Entity
@Table(name = "f_Chamada")
@NamedQuery(name = "findAllChamadaByPublicada", query = "Select c From Chamada c Where c.publicada = :publicada order by c.dataPublicacao desc")
public class Chamada implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -2974790028850478268L;

	/**
	 * Chave primária da entidade
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkChamada;

	/**
	 * Título da Chamada
	 */
	private String titulo;

	/**
	 * Texto da Chamada
	 */
	private String texto;

	/**
	 * Imagem da Chamada
	 */
	private String imagem;

	/**
	 * Informa se a chamada deve ser exibida na página ou não
	 */
	private Integer publicada;

	/**
	 * Representa a chamada que não é exibida na página
	 */
	public static int NAO_PUBLICADA = 0;

	/**
	 * Representa a chamada que é exibida na página
	 */
	public static int PUBLICADA = 1;

	/**
	 * Página para a qual a chamada deve linkar
	 */
	private String link;

	/**
	 * Data em que a chamada foi publicada. Campo preenchido automaticamente
	 * pelo sistema.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPublicacao;

	public Integer getPkChamada() {
		return pkChamada;
	}

	public void setPkChamada(Integer pkChamada) {
		this.pkChamada = pkChamada;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getImagem() {
		return imagem;
	}

	public void setImagem(String imagem) {
		this.imagem = imagem;
	}

	public Integer getPublicada() {
		return publicada;
	}

	public String getNomePublicada() {
		if (this.getPublicada().intValue() == Chamada.PUBLICADA) {
			return "SIM";
		} else {
			return "NÃO";
		}
	}

	public void setPublicada(Integer publicada) {
		this.publicada = publicada;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkChamada = [" + this.pkChamada + "], nome = [" + this.titulo + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Chamada> findAll() {
		return QueryUtil.findAll(Chamada.class, "dataPublicacao").listIterator();
	}

	public static PageIterator<Chamada> findAll(Filter filter) {
		return new PageIterator<Chamada>(Chamada.class, filter);
	}

	public static PageIterator<Chamada> findForHome(Filter filter) {
		String qry = "Select c From Chamada c " + " Where c.publicada = :publicada"
				+ " Order By dataPublicacao desc";
		FilterCriteria criteria = new FilterCriteria();
		criteria.setField("publicada");
		criteria.setValue(Chamada.PUBLICADA);
		criteria.setCriteria("=");
		filter.getParameters().put("publicada", criteria);
		return new PageIterator<Chamada>(Chamada.class, filter, qry, "c");
	}

	public static Iterator<Chamada> findHome() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("publicada", Chamada.PUBLICADA);
		return QueryUtil.<Chamada> getResultListFromNamedQuery("findAllChamadaByPublicada", map)
				.listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Chamada
	 */
	public static Chamada findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Chamada.class, pk);
	}

	public Date getDataPublicacao() {
		return dataPublicacao;
	}

	public void setDataPublicacao(Date dataPublicacao) {
		this.dataPublicacao = dataPublicacao;
	}

}
