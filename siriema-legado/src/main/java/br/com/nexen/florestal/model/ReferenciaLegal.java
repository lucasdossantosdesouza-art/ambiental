
	package br.com.nexen.florestal.model;
	
	import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>Title: Model de representação da entidade ReferenciaLegal. </p>
 * <p>Project: Controle Florestal. Sistema de Controle Florestal.</p>
 * <p>Description: Essa entidade representa as referencias legais .</p>
 * <p>Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004</p>
 * <p>Company: Nexen Tecnologia </p>
 * @author Letícia
 * @version 1.0
 * @see TipoProcessoReferenciaLegal
 */

@Entity
@Table(name = "f_ReferenciaLegal")
public class ReferenciaLegal implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -134295737521432582L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkReferenciaLegal;
	
	/**
	 * Nome da referência legal..
	 */
	private String nome;
	
	/**
	 * Texto da referência legal..
	 */
	@Lob 
	@Basic (fetch = FetchType.EAGER)
	private String texto;
	
							
	
	/**
	 * Define a Coleção de objetos de referencia.
	 */
	@Transient
	private Collection<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegaeis;
			
  /**
   * Retorna o valor do pkTipoProcessoReferenciaLegal.
   * @return Integer
   */		
    public Integer getPkReferenciaLegal() {
		return this.pkReferenciaLegal;
	}
	
	
  /**
   * Define o valor do atributo pkTipoProcessoReferenciaLegal.
   * @param pkTipoProcessoReferenciaLegal Integer
   */
    public void setPkReferenciaLegal(Integer pkTipoProcessoReferenciaLegal) {
		this.pkReferenciaLegal =  pkTipoProcessoReferenciaLegal;
	}
    
  /**
   * Retorna o valor do nome.
   * @return String
   */		
    public String getNome() {
		return this.nome;
	}
	
	
  /**
   * Define o valor do atributo nome.
   * @param nome String
   */
    public void setNome(String nome) {
		this.nome =  nome;
	}
    
  /**
   * Retorna o valor do texto.
   * @return String
   */		
    public String getTexto() {
		return this.texto;
	}
	
	
  /**
   * Define o valor do atributo texto.
   * @param texto String
   */
    public void setTexto(String texto) {
		this.texto =  texto;
	}
    				
  /**
   * Retorna o resultado da coleção de  TipoProcessoReferenciaLegal.
   * @return Integer
   */		
    public Iterator<TipoProcessoReferenciaLegal> getTipoProcessoReferenciaLegaeis() {
		return this.tipoProcessoReferenciaLegaeis.iterator();
	}
						
  /**
   * Define o valor da coleção tipoProcessoReferenciaLegaeis.
   * @param tipoProcessoReferenciaLegaeis Collection
   */
    public void setTipoProcessoReferenciaLegaeis(Collection<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegaeis) {
		this.tipoProcessoReferenciaLegaeis =  tipoProcessoReferenciaLegaeis;
	}
			
   

  /**
  * Retorna o objeto como um texto (campos e valores).
  * @return String
  */
  public String toString() {
    return "pkTipoProcessoReferenciaLegal = ["+this.pkReferenciaLegal+"], nome = ["+this.nome+"], texto = ["+this.texto+"]";
  }
   
  /**
   * Retorna todos os objetos desta classe.
   * @return Iterator
   */
    public static Iterator<ReferenciaLegal> findAll()   {
        String order[] = {"nome"};
        return QueryUtil.findAll(ReferenciaLegal.class,order).listIterator();
    }    
    
    public static PageIterator<ReferenciaLegal> findAll(Filter filter) {
    	return new PageIterator<ReferenciaLegal>(ReferenciaLegal.class, filter);
	}

  /**
   * Retorna o objeto desta classe pela Primary Key.
   * @param pk Integer Identificador do objeto.
   * @return ReferenciaLegal
   */
    public static ReferenciaLegal findByPrimaryKey(Integer pk)   {
        return (ReferenciaLegal) QueryUtil.find(ReferenciaLegal.class, pk);
    }    
    

   
  }
