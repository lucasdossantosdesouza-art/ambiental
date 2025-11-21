package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name = "f_RelacaoPosse")
public class RelacaoPosse implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 6652567148587527862L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkRelacaoPosse;

	/**
	 * Nome da Relação de Posse.
	 */
	private String nome;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getPkRelacaoPosse() {
		return pkRelacaoPosse;
	}

	public void setPkRelacaoPosse(Integer pkRelacaoPosse) {
		this.pkRelacaoPosse = pkRelacaoPosse;
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<RelacaoPosse> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<RelacaoPosse> findAll(RelacaoPosse.class, order)
				.listIterator();
	}

	public static PageIterator<RelacaoPosse> findAll(Filter filter) {
		return new PageIterator<RelacaoPosse>(RelacaoPosse.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return RelacaoPosse
	 */
	public static RelacaoPosse findByPrimaryKey(Integer pk) {
		return (RelacaoPosse) QueryUtil.find(RelacaoPosse.class, pk);
	}
}
