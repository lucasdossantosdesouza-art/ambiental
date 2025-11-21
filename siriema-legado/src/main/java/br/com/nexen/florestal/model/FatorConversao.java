package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;


/**
 * Essa entidade representa um fator de conversao entre um produto e uma unidade
 * e outro produto com outra unidade, sendo de uma essencia florestal.
 * @author Ronaldo
 *
 */
@Entity
@Table(name="f_FatorConversao")
public class FatorConversao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3347294779344495516L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkFatorConversao;
	
	@ManyToOne(targetEntity = Produto.class)
	@JoinColumn(name = "fkProdutoOrigem")
	private Produto produtoOrigem;
	
	@ManyToOne(targetEntity = Produto.class)
	@JoinColumn(name = "fkProdutoDestino")
	private Produto produtoDestino;
	
	@ManyToOne(targetEntity = Unidade.class)
	@JoinColumn(name = "fkUnidadeOrigem")
	private Unidade unidadeOrigem;
	
	@ManyToOne(targetEntity = Unidade.class)
	@JoinColumn(name = "fkUnidadeDestino")
	private Unidade unidadeDestino;
	
	@ManyToOne(targetEntity = Essencia.class)
	@JoinColumn(name = "fkEssencia")
	private Essencia essencia;
	
	private Double fator;
	
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;
	
	@Enumerated(EnumType.ORDINAL)
	private Status status;
	
	public enum Status{Ativo, Pendente, Cancelado}

	public Integer getPkFatorConversao() {
		return pkFatorConversao;
	}

	public void setPkFatorConversao(Integer pkFatorConversao) {
		this.pkFatorConversao = pkFatorConversao;
	}

	public Produto getProdutoOrigem() {
		return produtoOrigem;
	}

	public void setProdutoOrigem(Produto produtoOrigem) {
		this.produtoOrigem = produtoOrigem;
	}

	public Produto getProdutoDestino() {
		return produtoDestino;
	}

	public void setProdutoDestino(Produto produtoDestino) {
		this.produtoDestino = produtoDestino;
	}

	public Unidade getUnidadeOrigem() {
		return unidadeOrigem;
	}

	public void setUnidadeOrigem(Unidade unidadeOrigem) {
		this.unidadeOrigem = unidadeOrigem;
	}

	public Unidade getUnidadeDestino() {
		return unidadeDestino;
	}

	public void setUnidadeDestino(Unidade unidadeDestino) {
		this.unidadeDestino = unidadeDestino;
	}

	public Essencia getEssencia() {
		return essencia;
	}

	public void setEssencia(Essencia essencia) {
		this.essencia = essencia;
	}

	public Double getFator() {
		return fator;
	}

	public void setFator(Double fator) {
		this.fator = fator;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public static List<FatorConversao> findAll(){
		return QueryUtil.findAll(FatorConversao.class, "produtoOrigem.nome", "produtoDestino.nome");
	}
	
	public static PageIterator<FatorConversao> findAll(Filter filter){
		return new PageIterator<FatorConversao>(FatorConversao.class, filter);
	}
	
	public static FatorConversao findByPrimaryKey(Integer pkFatorConversao){
		return QueryUtil.find(FatorConversao.class, pkFatorConversao);
	}
}
