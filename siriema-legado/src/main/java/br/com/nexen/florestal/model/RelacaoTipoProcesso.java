package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade RelacaoTipoProcesso.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre um tipo de processo e
 * seus tipos de processo .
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
 * @see TipoProcesso
 * @see TipoProcesso
 */

@Entity
@Table(name = "f_RelacaoTipoProcesso")
@NamedQuery(name = "RelacaoTipoProcesso.findRelacaoInversa", query = "SELECT rt FROM RelacaoTipoProcesso rt"
		+ " WHERE rt.tipoProcesso.pkTipoProcesso =:fkTipoProcessoAssociado  AND"
		+ " rt.tipoProcessoAssociado.pkTipoProcesso =:fkTipoProcesso AND"
		+ " rt.tipo =:tipo")
public class RelacaoTipoProcesso implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3607140510901133542L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkRelacaoTipoProcesso;

	/**
	 * Tipo de relação entre um processo e outro..
	 */
	private Integer tipo;

	/**
	 * .
	 */
	public static final int DEPENDENCIA = 0;
	/**
	 * .
	 */
	public static final int EXCLUSAO = 1;

	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne(targetEntity = TipoProcesso.class)
	@JoinColumn(name = "fkTipoProcesso")
	private TipoProcesso tipoProcesso;

	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne(targetEntity = TipoProcesso.class)
	@JoinColumn(name = "fkTipoProcessoAssociado")
	private TipoProcesso tipoProcessoAssociado;

	/**
	 * Retorna o valor do pkRelacaoTipoProcesso.
	 * 
	 * @return Integer
	 */
	public Integer getPkRelacaoTipoProcesso() {
		return this.pkRelacaoTipoProcesso;
	}

	/**
	 * Define o valor do atributo pkRelacaoTipoProcesso.
	 * 
	 * @param pkRelacaoTipoProcesso
	 *            Integer
	 */
	public void setPkRelacaoTipoProcesso(Integer pkRelacaoTipoProcesso) {
		this.pkRelacaoTipoProcesso = pkRelacaoTipoProcesso;
	}

	/**
	 * Retorna o valor do tipo.
	 * 
	 * @return Integer
	 */
	public Integer getTipo() {
		return this.tipo;
	}

	/**
	 * Define o valor do atributo tipo.
	 * 
	 * @param tipo
	 *            Integer
	 */
	public void setTipo(Integer tipo) {
		this.tipo = tipo;
	}

	public TipoProcesso getTipoProcesso() {
		return tipoProcesso;
	}

	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

	public TipoProcesso getTipoProcessoAssociado() {
		return tipoProcessoAssociado;
	}

	public void setTipoProcessoAssociado(TipoProcesso tipoProcessoAssociado) {
		this.tipoProcessoAssociado = tipoProcessoAssociado;
	}

	/**
	 * getNomeTipo Retorna o nome do tipo da relação
	 * 
	 * @return String
	 */
	public String getNomeTipo() {
		String nomeTipo = null;
		switch (this.tipo.intValue()) {
		case RelacaoTipoProcesso.DEPENDENCIA: {
			nomeTipo = "DEPENDÊNCIA";
			break;
		}
		case RelacaoTipoProcesso.EXCLUSAO: {
			nomeTipo = "EXCLUSÃO";
			break;
		}
		}

		return nomeTipo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkRelacaoTipoProcesso = [" + this.pkRelacaoTipoProcesso
				+ "], tipo = [" + this.tipo + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<RelacaoTipoProcesso> findAll() {
		String order[] = { "tipo" };
		return QueryUtil.<RelacaoTipoProcesso> findAll(
				RelacaoTipoProcesso.class, order).listIterator();
	}

	public static PageIterator<RelacaoTipoProcesso> findAll(Filter filter) {
		return new PageIterator<RelacaoTipoProcesso>(RelacaoTipoProcesso.class,
				filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return RelacaoTipoProcesso
	 */
	public static RelacaoTipoProcesso findByPrimaryKey(Integer pk) {
		return (RelacaoTipoProcesso) QueryUtil.find(RelacaoTipoProcesso.class,
				pk);
	}

	/**
	 * Retorna o objeto inverso.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return RelacaoTipoProcesso
	 */
	public RelacaoTipoProcesso findRelacaoInversa() {
		if (this.tipo.equals(RelacaoTipoProcesso.EXCLUSAO)) {

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("fkTipoProcesso", tipoProcesso.getPkTipoProcesso());
			map.put("fkTipoProcessoAssociado", tipoProcessoAssociado.getPkTipoProcesso());
			map.put("tipo", tipo);

			return QueryUtil
					.<RelacaoTipoProcesso> getSingleResultFromNamedQuery(
							"RelacaoTipoProcesso.findRelacaoInversa", map);
		}

		return null;
	}
}
