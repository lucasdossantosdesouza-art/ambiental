package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.florestal.model.detalhe.TipoQueimaControlada;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Tabela de associação entre TipoEmpreendimento e TipoQueimaControlada.
 */
@Entity
@Table(name = "f_TipoEmpreendimentoTipoQueimaControlada")
@NamedQueries({
	@NamedQuery(name = "TipoEmpreendimentoTipoQueimaControlada.findAllByTipoEmpreendimento", query = "Select a1 From TipoEmpreendimentoTipoQueimaControlada a1 Where a1.tipoEmpreendimento = :tipoEmpreendimento")
})
public class TipoEmpreendimentoTipoQueimaControlada implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer id;
	
	/**
	 * Entidade que representa os tipos de empreendimento e atividades sujeitas ao licenciamento ambiental.
	 */
	@JoinColumn(name = "tipoEmpreendimento_id")
	@ManyToOne(targetEntity = TipoEmpreendimento.class)
	private TipoEmpreendimento tipoEmpreendimento;
				
	/**
	 * 
	 */
	@JoinColumn(name = "tipoQueimaControlada_id")
	@ManyToOne(targetEntity = TipoQueimaControlada.class)
	private TipoQueimaControlada tipoQueimaControlada;
				
	/**
	 * 
	 */
	public TipoEmpreendimentoTipoQueimaControlada() {
	}
	
	/**
	 * 
	 */
	public TipoEmpreendimentoTipoQueimaControlada(TipoEmpreendimento tipoEmpreendimento, TipoQueimaControlada tipoQueimaControlada) {
		this.tipoEmpreendimento = tipoEmpreendimento;
		this.tipoQueimaControlada = tipoQueimaControlada;
	}
	
	/**
	 * 
	 */
	public TipoEmpreendimento getTipoEmpreendimento() {
		return this.tipoEmpreendimento;
	}

	/**
	 * 
	 */
	public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}
					
	/**
	 * 
	 */
	public TipoQueimaControlada getTipoQueimaControlada() {
		return this.tipoQueimaControlada;
	}

	/**
	 * 
	 */
	public void setTipoQueimaControlada(TipoQueimaControlada tipoQueimaControlada) {
		this.tipoQueimaControlada = tipoQueimaControlada;
	}
		
   /**
   	* Retorna todos os objetos desta classe como um PageIterator.
   	* @return PageIterator
   	*/
    public static PageIterator<TipoEmpreendimentoTipoQueimaControlada> findTiposQueimaControladaByTipoEmpreendimento(Filter filter)   {
       return new PageIterator<TipoEmpreendimentoTipoQueimaControlada>(TipoEmpreendimentoTipoQueimaControlada.class, filter);
    }   
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private TipoEmpreendimento owner;
		private List<TipoQueimaControlada> members;
		
		public CollectionBuilder owner(TipoEmpreendimento owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<TipoQueimaControlada> members) {
			this.members = members;
			return this;
		}
		
		public List<TipoEmpreendimentoTipoQueimaControlada> build() {
			List<TipoEmpreendimentoTipoQueimaControlada> list = new ArrayList<TipoEmpreendimentoTipoQueimaControlada>();
			for (TipoQueimaControlada member : this.members) {
				list.add(new TipoEmpreendimentoTipoQueimaControlada(owner, member));
			}
			return list;
		}

	}
	
}
		