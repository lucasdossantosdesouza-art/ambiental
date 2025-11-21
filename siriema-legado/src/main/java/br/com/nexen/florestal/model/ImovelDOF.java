package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;
import br.com.nordestefomento.jrimum.domkee.comum.pessoa.endereco.Endereco;

/**
 * <p>
 * Title: Model de representação da entidade Imovel.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um imóvel rural ou urbano .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcela
 * @version 1.0
 * @see Endereco
 * @see ImovelBacia
 * @see PessoaImovel
 * @see PoligonoImovel
 */

@Entity
@Table(name = "f_ImovelDOF")
public class ImovelDOF implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4920751703137509370L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkImovelDOF;

	/**
	 * Nome do imóvel rural ou urbano.
	 */
	private String nome;

	/**
	 * Área total do imóvel rural ou urbano (ha).
	 */
	private Double areaTotal;

	/**
	 * Número da Escritura do imóvel rural ou urbano.
	 */
	private String numero;

	/**
	 * Livro da Escritura do imóvel rural ou urbano.
	 */
	private String livro;

	/**
	 * Folha do livro da Escritura do imóvel rural ou urbano.
	 */
	private String folha;

	/**
	 * Cartório da Escritura do imóvel rural ou urbano.
	 */
	private String cartorio;

	/**
	 * Código do tipo de imóvel.
	 */
	private Integer tipo;

	/**
	 * Representa o tipo de imóvel Rural.
	 */
	private static int RURAL = 0;

	/**
	 * Representa o tipo de imóvel Urbano.
	 */
	private static int URBANO = 1;

	/**
	 * Retorna o valor do pkImovelDOF.
	 * 
	 * @return Integer
	 */
	public Integer getPkImovelDOF() {
		return this.pkImovelDOF;
	}

	/**
	 * Define o valor do atributo pkImovelDOF.
	 * 
	 * @param pkImovelDOF
	 *            Integer
	 */
	public void setPkImovelDOF(Integer pkImovelDOF) {
		this.pkImovelDOF = pkImovelDOF;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do areaTotal.
	 * 
	 * @return String
	 */
	public Double getAreaTotal() {
		return this.areaTotal;
	}

	/**
	 * Define o valor do atributo areaTotal.
	 * 
	 * @param areaTotal
	 *            String
	 */
	public void setAreaTotal(Double areaTotal) {
		this.areaTotal = areaTotal;
	}

	/**
	 * Retorna o valor do numero.
	 * 
	 * @return String
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 * Define o valor do atributo numero.
	 * 
	 * @param numero
	 *            String
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}

	/**
	 * Retorna o valor do livro.
	 * 
	 * @return String
	 */
	public String getLivro() {
		return this.livro;
	}

	/**
	 * Define o valor do atributo livro.
	 * 
	 * @param livro
	 *            String
	 */
	public void setLivro(String livro) {
		this.livro = livro;
	}

	/**
	 * Retorna o valor do folha.
	 * 
	 * @return String
	 */
	public String getFolha() {
		return this.folha;
	}

	/**
	 * Define o valor do atributo folha.
	 * 
	 * @param folha
	 *            String
	 */
	public void setFolha(String folha) {
		this.folha = folha;
	}

	/**
	 * Retorna o valor do cartorio.
	 * 
	 * @return String
	 */
	public String getCartorio() {
		return this.cartorio;
	}

	/**
	 * Define o valor do atributo cartorio.
	 * 
	 * @param cartorio
	 *            String
	 */
	public void setCartorio(String cartorio) {
		this.cartorio = cartorio;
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

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkImovelDOF = [" + this.pkImovelDOF + "], nome = [" + this.nome
				+ "], areaTotal = [" + this.areaTotal + "], numero = ["
				+ this.numero + "], livro = [" + this.livro + "], folha = ["
				+ this.folha + "], cartorio = [" + this.cartorio
				+ "], tipo = [" + this.tipo + "], RURAL = [" + RURAL
				+ "], URBANO = [" + URBANO + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ImovelDOF> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(ImovelDOF.class, order).listIterator();
	}

	public static PageIterator<ImovelDOF> findAll(Filter filter) {
		return new PageIterator<ImovelDOF>(ImovelDOF.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ImovelDOF
	 */
	public static ImovelDOF findByPrimaryKey(Integer pk) {
		return QueryUtil.find(ImovelDOF.class, pk);
	}

}
