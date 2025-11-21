/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
 * 
 * @author dpiva
 */
@Entity
@Table(name = "f_Gaveta")
@NamedQueries({
@NamedQuery(name = "findAllGavetasFromCodigoAndArmario", query = "Select g From Gaveta g "
			+ " Where g.codigo = :codigo" + " And g.armario.pkArmario = :fkArmario"),
@NamedQuery(name = "findGavetaByCodigoAndArmarioUpdate", query = "Select g From Gaveta g "
			+ " Where g.codigo = :codigo" + " And g.armario.pkArmario = :fkArmario And g.codigo <> :codigo and g.armario.pkArmario <> :fkArmario"),
@NamedQuery(name = "findGavetaByNome", query = "Select g From Gaveta g Where g.nome = :nome ")
})				
public class Gaveta implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6672106162151859280L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkGaveta;

	private String nome;

	private String codigo;

	@ManyToOne(targetEntity = Armario.class)
	@JoinColumn(name = "fkArmario")
	private Armario armario;

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getPkGaveta() {
		return pkGaveta;
	}

	public void setPkGaveta(Integer pkGaveta) {
		this.pkGaveta = pkGaveta;
	}

	public void setArmario(Armario armario) {
		this.armario = armario;
	}

	public Armario getArmario() {
		return armario;
	}

	public String toString() {

		return "pkGaveta = [" + this.pkGaveta + "], nome = [" + this.nome
				+ "], codigo = [" + this.codigo + "]";
	}

	public static Iterator<Gaveta> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Gaveta.class, order).listIterator();
	}

	public static PageIterator<Gaveta> findAll(Filter filter) {
		return new PageIterator<Gaveta>(Gaveta.class, filter);
	}


	/**
	* Retorna o objeto desta classa pelo nome
	*
	* @param nome
	*			 String
	* @return Gaveta
	*/
	public static Gaveta findByName(String nome) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		return QueryUtil.<Gaveta> getSingleResultFromNamedQuery("findGavetaByNome", map);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Gaveta
	 */
	public static Gaveta findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Gaveta.class, pk);
	}

	public static Iterator<Gaveta> findByCodigoAndArmario(String codigo, Integer fkArmario) {
		Map<String, Object> criteria = new HashMap<String, Object>();
    	criteria.put("codigo", codigo);
    	criteria.put("fkArmario", fkArmario);
        return QueryUtil.<Gaveta>getResultListFromNamedQuery("findAllGavetasFromCodigoAndArmario", criteria).listIterator();
    }
	
	/**
	 * Retorna o objeto desta classe pelo codigo gaveta e fkArmario
	 * 
	 * @param codigo, fkArmario 
	 * 
	 * @return Iterator<Gaveta>
	 * 
	 * */
	public static Iterator<Gaveta> findByCodigoAndArmarioUpdate(String codigo, Integer fkArmario) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("codigo", codigo);
		map.put("fkArmario", fkArmario);
		return QueryUtil.<Gaveta> getResultListFromNamedQuery("findGavetaByCodigoAndArmarioUpdate", map).listIterator();
	}
	
}
