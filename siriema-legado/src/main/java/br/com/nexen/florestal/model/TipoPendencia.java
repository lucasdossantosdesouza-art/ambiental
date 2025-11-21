package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name = "f_TipoPendencia")
@NamedQueries({
	@NamedQuery(name = "findTipoPendenciaByNome", query = "Select t From TipoPendencia t Where t.nome = :nome"),
	@NamedQuery(name = "findTipoPendenciaByNomeUpdate", query = "Select t From TipoPendencia t Where t.nome = :nome and t.pkTipoPendencia <> :pkTipoPendencia")
})
public class TipoPendencia implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 9089828842360519973L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkTipoPendencia;

    private String nome;
 
    private String descricao;
	
	public Integer getPkTipoPendencia() {
		return pkTipoPendencia;
	}

	public void setPkTipoPendencia(Integer pkTipoPendencia) {
		this.pkTipoPendencia = pkTipoPendencia;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
    
	@Override
	public String toString() {		
		return "pkTipoPendencia = [" + this.pkTipoPendencia + "], nome = [" + this.nome + "], descricao = [" + this.descricao + "]";
	}

	/**
     * Retorna todos os objetos desta classe.
     * @return Iterator
     */
    public static Iterator<TipoPendencia> findAll() {
        String order[] = {"nome"};
        return QueryUtil.findAll(TipoPendencia.class, order).listIterator();
    }

    /**
     * Retorna todos os objetos desta classe como um PageIterator.
     * @return PageIterator
     */
    public static PageIterator<TipoPendencia> findAll(Filter filter) {
        return new PageIterator<TipoPendencia>(TipoPendencia.class, filter);
    }

    /**
     * Retorna o objeto desta classe pela Primary Key.
     * @param pk Integer Identificador do objeto.
     * @return TipoPendencia
     */
    public static TipoPendencia findByPrimaryKey(Integer pk) {
        return QueryUtil.find(TipoPendencia.class, pk);
    }
    
    /**
     * Retorna o objeto desta classe pelo nome
     * @param nome 
     * @return TipoPendencia
     * */
    public static TipoPendencia findByNome(String nome) {
    	Map<String, Object> map = new HashMap<String, Object>();
    	map.put("nome", nome);
    	return QueryUtil.<TipoPendencia> getSingleResultFromNamedQuery("findTipoPendenciaByNome", map);
    }
    
    /**
     * Retorna o objeto desta classe pelo nome mas diferente do nome anterior
     * @param nome, nomeAnterior
     * @return TipoPendencia 
     */
    public static TipoPendencia findByNomeUpdate(String nome, Integer pkTipoPendencia) {
    	Map<String, Object> map = new HashMap<String, Object>();
    	map.put("nome", nome);
    	map.put("pkTipoPendencia", pkTipoPendencia);
    	return QueryUtil.<TipoPendencia> getSingleResultFromNamedQuery("findTipoPendenciaByNomeUpdate", map);
    }
}
