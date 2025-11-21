package br.gov.ms.imasul.siriema.entity;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.apache.commons.lang.builder.HashCodeBuilder;

import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Relação que representa as Unidades de Conservação de um Imovel
 */
@Entity
@Table(name = "f_ImovelUnidadeConservacao")
@NamedQueries({
	@NamedQuery(name = "ImovelUnidadeConservacao.findAllByImovel", query = "Select a1 From ImovelUnidadeConservacao a1 Where a1.imovel = :imovel"),
	@NamedQuery(name = "ImovelUnidadeConservacao.findAllByImovelAndGrupoAndDominio", query = "Select a1 From ImovelUnidadeConservacao a1 Where a1.imovel = :imovel"
																						   + " And a1.unidadeConservacao.dominioUnidadeConservacao = :dominioUnidadeConservacao"
																						   + " And a1.unidadeConservacao.grupoUnidadeConservacao = :grupoUnidadeConservacao")
})
public class ImovelUnidadeConservacao extends BaseEntity implements DiffAsValueObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double area;
		
	/**
	 * Entidade que representa um Imóvel rural ou urbano.
	 */
	@JoinColumn(name = "imovel_id")
	@ManyToOne(targetEntity = Imovel.class)
	private Imovel imovel;
				
	/**
	 * 
	 */
	@JoinColumn(name = "unidadeConservacao_id")
	@ManyToOne(targetEntity = UnidadeConservacao.class)
	private UnidadeConservacao unidadeConservacao;
				
	/**
	 * 
	 */
	public ImovelUnidadeConservacao() {
	}
	
	/**
	 * 
	 */
	public ImovelUnidadeConservacao(Imovel imovel, UnidadeConservacao unidadeConservacao) {
		this.imovel = imovel;
		this.unidadeConservacao = unidadeConservacao;
	}
	
	public String getNomeEArea() {
		if(this.getArea() != null && this.unidadeConservacao != null){
			NumberFormat nf = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
			nf.setMaximumFractionDigits(4);
			nf.setMinimumFractionDigits(4);
			return String.format("%s (%s)", this.unidadeConservacao.getNome(), nf.format(this.getArea()));
		} else {
			return String.format("%s", unidadeConservacao == null? "" :unidadeConservacao.getNome());
		}
	}
	
	/**
	 * 
	 */
	public Double getArea() {
		return this.area;
	}

	/**
	 * 
	 */
	public void setArea(Double area) {
		this.area = area;
	}
		
	/**
	 * 
	 */
	public Imovel getImovel() {
		return this.imovel;
	}

	/**
	 * 
	 */
	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}
					
	/**
	 * 
	 */
	public UnidadeConservacao getUnidadeConservacao() {
		return this.unidadeConservacao;
	}

	/**
	 * 
	 */
	public void setUnidadeConservacao(UnidadeConservacao unidadeConservacao) {
		this.unidadeConservacao = unidadeConservacao;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Imovel owner;
		private List<UnidadeConservacao> members;
		
		public CollectionBuilder owner(Imovel owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<UnidadeConservacao> members) {
			this.members = members;
			return this;
		}
		
		public List<ImovelUnidadeConservacao> build() {
			List<ImovelUnidadeConservacao> list = new ArrayList<ImovelUnidadeConservacao>();
			for (UnidadeConservacao member : this.members) {
				list.add(new ImovelUnidadeConservacao(owner, member));
			}
			return list;
		}

	}
	
	/**
	 * @see br.gov.ms.sgi.crud.diff.DiffAsValueObject#diffsum()
	 */
	@Override
	public int diffsum() {
		return new HashCodeBuilder()
			.append(unidadeConservacao)
				.toHashCode();
	}
	
}
		