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

/**
 * <p>
 * Title: Model de representação da entidade RelacaoPessoa.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Esta classe representa a relação entre uma pessoa física ou
 * jurídica e seus representantes. Uma pessoa física pode possuir até um
 * procurador. Uma pessoa jurídica pode possuir até um procurador e dois
 * representantes legais.&#xD;&#xA;&#xD;&#xA;
 * classe: &#xD;&#xA;fkRepresentado = deve ser a chave para a entidade mais
 * forte, pessoa que é reprsentada por outra.&#xD;&#xA;fkRepresentante = deve
 * ser a chave para a entidade mais fraca, pessoa que está representando outra. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Gabriela
 * @version 1.0
 * @see Pessoa
 * @see Pessoa
 */



@NamedQueries({
	@NamedQuery (name="findRelacaoPessoaByRepresentadoTipoRelacao ",
	        query=" SELECT rp FROM RelacaoPessoa rp WHERE rp.representado.pkPessoa =:fkRepresentado and rp.tipoRelacao = :tipoRelacao")
})

@Entity
@Table(name = "f_RelacaoPessoa")
public class RelacaoPessoa implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -9180012358861279673L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkRelacaoPessoa;

	/**
	 * Representa o tipo de relação entre a pessoa representada e a pessoa
	 * representante.
	 */
	private Integer tipoRelacao;

	/**
	 * O papel da pessoa referenciada pela chave fkRepresentante é Procurador.
	 */
	/**
	 * @todo Este código foi gerado pelo xFWebBuilder, este atributo deve ter o
	 *       valor inicializado [RelacaoPessoa.PROCURADOR]
	 */
	 public static final int PROCURADOR = 0;
	/**
	 * O papel da pessoa referenciada pela chave fkRepresentante é Representante
	 * Legal.
	 */
	/**
	 * @todo Este código foi gerado pelo xFWebBuilder, este atributo deve ter o
	 *       valor inicializado [RelacaoPessoa.REPRESENTANTE_LEGAL]
	 */
	 public static final int REPRESENTANTE_LEGAL = 1;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne
	@JoinColumn(name = "fkRepresentado")
	private Pessoa representado;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne
	@JoinColumn(name = "fkRepresentante")
	private Pessoa representante;

	/**
	 * Retorna o valor do pkRelacaoPessoa.
	 * 
	 * @return Integer
	 */
	public Integer getPkRelacaoPessoa() {
		return this.pkRelacaoPessoa;
	}

	/**
	 * Define o valor do atributo pkRelacaoPessoa.
	 * 
	 * @param pkRelacaoPessoa
	 *            Integer
	 */
	public void setPkRelacaoPessoa(Integer pkRelacaoPessoa) {
		this.pkRelacaoPessoa = pkRelacaoPessoa;
	}

	/**
	 * Retorna o valor do tipoRelacao.
	 * 
	 * @return Integer
	 */
	public Integer getTipoRelacao() {
		return this.tipoRelacao;
	}

	/**
	 * Define o valor do atributo tipoRelacao.
	 * 
	 * @param tipoRelacao
	 *            Integer
	 */
	public void setTipoRelacao(Integer tipoRelacao) {
		this.tipoRelacao = tipoRelacao;
	}





	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkRelacaoPessoa = [" + this.pkRelacaoPessoa
				+ "], tipoRelacao = [" + this.tipoRelacao + "]";
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return RelacaoPessoa
	 */
	public static RelacaoPessoa findByPrimaryKey(Integer pk) {
		return (RelacaoPessoa) QueryUtil.find(
				RelacaoPessoa.class, pk);
	}

	public static Iterator<RelacaoPessoa> findByRepresentado(Integer fkRepresentado){
		String order[] = { "" };
		return QueryUtil.findAll(RelacaoPessoa.class, order).listIterator();
	}

	public static Iterator<RelacaoPessoa> findByRepresentante(Integer fkRepresentante){
		String order[] = { "" };
		return QueryUtil.findAll(RelacaoPessoa.class, order).listIterator();
	}
	
	public static RelacaoPessoa findByRepresentadoTipoRelacao(Integer fkRepresentado, int tipoRelacao){
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("fkRepresentado", fkRepresentado);
		map.put("tipoRelacao", tipoRelacao);

		return QueryUtil.<RelacaoPessoa>getSingleResultFromNamedQuery("findRelacaoPessoaByRepresentadoTipoRelacao", map);
	}
	
	public static PageIterator<RelacaoPessoa> findAll(Filter filter) {
		return new PageIterator<RelacaoPessoa>(RelacaoPessoa.class, filter);
	}

	public Pessoa getRepresentado() {
		return representado;
	}

	public void setRepresentado(Pessoa representado) {
		this.representado = representado;
	}

	public Pessoa getRepresentante() {
		return representante;
	}

	public void setRepresentante(Pessoa representante) {
		this.representante = representante;
	}
}
