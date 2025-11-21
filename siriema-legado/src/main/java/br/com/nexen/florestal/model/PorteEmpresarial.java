package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Entity implementation class for Entity: PorteEmpresarial
 *
 */
@Entity
@Table(name = "f_porteempresarial")
@NamedQuery(name="findPorteEmprasialByCodigo",query="Select pe From PorteEmpresarial pe Where pe.codigo = :codigo ")
public class PorteEmpresarial implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPorteEmpresarial;
	private String nome;
	
	@Lob
	@Basic(fetch=FetchType.EAGER)
	private String descricao;
	
	private String codigo;

	public Integer getPkPorteEmpresarial() {
		return this.pkPorteEmpresarial;
	}

	public void setPkPorteEmpresarial(Integer pkPorteEmpresarial) {
		this.pkPorteEmpresarial = pkPorteEmpresarial;
	}   
	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}   
	public String getDescricao() {
		return this.descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getCodigo() {
		return codigo;
	}
	
	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PorteEmpresarial> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<PorteEmpresarial> findAll(PorteEmpresarial.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<PorteEmpresarial> findAll(Filter filter) {
		return new PageIterator<PorteEmpresarial>(PorteEmpresarial.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Porte
	 */
	public static PorteEmpresarial findByPrimaryKey(Integer pk) {
		return (PorteEmpresarial) QueryUtil.find(PorteEmpresarial.class, pk);
	}

	
	public static PorteEmpresarial findByCodigo(String codigo){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("codigo",codigo);
		return QueryUtil.getSingleResultFromNamedQuery("findPorteEmpresarialByCodigo", map);
	}
	
	
	
}
