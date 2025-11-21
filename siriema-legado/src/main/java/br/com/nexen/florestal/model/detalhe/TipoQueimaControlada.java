
	package br.com.nexen.florestal.model.detalhe;
		
	import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>Title: Model de representação da entidade TipoQueimaControlada. </p>
 * <p>Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.</p>
 * <p>Description: Essa entidade representa um tipo de queima controlada .</p>
 * <p>Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004</p>
 * <p>Company: Nexen Tecnologia </p>
 * @author Ronaldo Florence
 * @version 1.0
 * @see ComunicadoQueima
 */

	@Entity
	@Table(name="f_tipoqueimacontrolada")
	@NamedQueries( {
		@NamedQuery( name = "TipoQueimaControlada.findTipoQueimaByCodigo", query = " Select t From TipoQueimaControlada t Where t.codigo = :codigo" )})
	
	public class TipoQueimaControlada implements Serializable {
	
		private static final long serialVersionUID = 1L;
		
		
		/**
		 * Chave primária da entidade (artificial – seqüência).
		 */
		
		@Id
		@GeneratedValue(strategy = IDENTITY)
		private Integer pkTipoQueimaControlada;
		
		/**
		 * Descrição do tipo de queima controlada.
		 */
		@Column(length = 250)
		private String descricao;
		
		/**
		 * Codigo do tipo de queima controlada. //Utilizado para separar os tipos de Queima que pertence a Queima de Peq/Med/Gran Extensão da Queima de Restos de Agropastoris
		 */
		@Column(name = "codigo")
		private Integer codigo;

		/**
	   * Retorna o valor do pkTipoQueimaControlada.
	   * @return int
	   */		
	    public Integer getPkTipoQueimaControlada() {
			return this.pkTipoQueimaControlada;
		}
		
		
	  /**
	   * Define o valor do atributo pkTipoQueimaControlada.
	   * @param pkTipoQueimaControlada int
	   */
	    public void setPkTipoQueimaControlada(Integer pkTipoQueimaControlada) {
			this.pkTipoQueimaControlada =  pkTipoQueimaControlada;
		}
	    
	  /**
	   * Retorna o valor do descricao.
	   * @return java.lang.String
	   */		
	    public String getDescricao() {
			return this.descricao;
		}
		
		
	  /**
	   * Define o valor do atributo descricao.
	   * @param descricao java.lang.String
	   */
	    public void setDescricao(String descricao) {
			this.descricao =  descricao;
		}
	    
	  /**
	   * Retorna o valor do codigo.
	   * @return java.lang.Integer
	   */		
	    public Integer getCodigo() {
			return this.codigo;
		}
		
		
	  /**
	   * Define o valor do atributo codigo.
	   * @param descricao java.lang.Integer
	   */
	    public void setCodigo(Integer codigo) {
			this.codigo =  codigo;
		}
	   

	  /**
	  * Retorna o objeto como um texto (campos e valores).
	  * @return String
	  */
	  public String toString() {
	    return "pkTipoQueimaControlada = ["+this.pkTipoQueimaControlada+"], descricao = ["+this.descricao+"]";
	  }
	   
	  /**
	   * Retorna todos os objetos desta classe.
	   * @return Iterator
	   */
	    public static Iterator<TipoQueimaControlada> findAll()   {
	        String order[] = {"descricao"};
	        return QueryUtil.findAll(TipoQueimaControlada.class,order).listIterator();
	    }    

	 /**
	   * Retorna todos os objetos desta classe como um PageIterator.
	   * @return PageIterator
	   */
	    public static PageIterator<TipoQueimaControlada> findAll(Filter filter)   {
	       return new PageIterator<TipoQueimaControlada>(TipoQueimaControlada.class, filter);
	    }    

	  /**
	   * Retorna o objeto desta classe pela Primary Key.
	   * @param pk Integer Identificador do objeto.
	   * @return TipoQueimaControlada
	   */
	    public static TipoQueimaControlada findByPrimaryKey(Integer pk)   {
	        return QueryUtil.find(TipoQueimaControlada.class, pk);
	    }    


	    
	  /**
	   * Retorna uma lista pelo Codigo do Tipo de Queima (Codigo 0 = Queima de Peq/Med/Gran Extensão; Codigo=1 = Queima de restos agropastoris)
	   * @param codigo Integer Identificador do objeto.
	   * @return TipoQueimaControlada
	   */
		public static PageIterator<TipoQueimaControlada> findTipoQueimaByCodigo(Filter filter){
			return new PageIterator<TipoQueimaControlada>(TipoQueimaControlada.class, filter);
		}

	}

	