package br.com.nexen.florestal.model.detalhe;



import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * 
 */
@Entity
@Table(name = "f_SupressaoVegetalFaixaServidaoDestinoMaterial")
@NamedQueries({
	@NamedQuery(name = "findAllBySupressaoVegetalFaixaServidao", query = "Select a1 From SupressaoVegetalFaixaServidaoDestinoMaterial a1 Where a1.supressaoVegetalFaixaServidao.pkSupressaoVegetalFaixaServidao = :pkSupressaoVegetalFaixaServidao")
})
public class SupressaoVegetalFaixaServidaoDestinoMaterial implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7861892217325969522L;

	/**
	 * 
	 */
	
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkSupressaoVegetalFaixaServidaoDestinoMaterial;
	
	/**
	 * 
	 */
	private Double serraria;
		
	/**
	 * 
	 */
	private Double palanquesMouroes;
		
	/**
	 * 
	 */
	private Double postesLascas;
		
	/**
	 * 
	 */
	private Double esticadoresFirmes;
		
	/**
	 * 
	 */
	private Double lenha;
		
	/**
	 * 
	 */
	@JoinColumn(name = "essencia_id")
	@ManyToOne(targetEntity = Essencia.class)
	private Essencia essencia;
				
	/**
	 * 
	 */
	@JoinColumn(name = "supressaoVegetalFaixaServidao_id")
	@ManyToOne(targetEntity = SupressaoVegetalFaixaServidao.class)
	private SupressaoVegetalFaixaServidao supressaoVegetalFaixaServidao;
				
	/**
	 * 
	 */
	public SupressaoVegetalFaixaServidaoDestinoMaterial() {
	}
	
	/**
	 * 
	 */
	public SupressaoVegetalFaixaServidaoDestinoMaterial(SupressaoVegetalFaixaServidao supressaoVegetalFaixaServidao, Essencia essencia) {
		this.supressaoVegetalFaixaServidao = supressaoVegetalFaixaServidao;
		this.essencia = essencia;
	}
	
	/**
	 * 
	 */
	public Double getSerraria() {
		return this.serraria;
	}

	/**
	 * 
	 */
	public void setSerraria(Double serraria) {
		this.serraria = serraria;
	}
		
	/**
	 * 
	 */
	public Double getPalanquesMouroes() {
		return this.palanquesMouroes;
	}

	/**
	 * 
	 */
	public void setPalanquesMouroes(Double palanquesMouroes) {
		this.palanquesMouroes = palanquesMouroes;
	}
		
	/**
	 * 
	 */
	public Double getPostesLascas() {
		return this.postesLascas;
	}

	/**
	 * 
	 */
	public void setPostesLascas(Double postesLascas) {
		this.postesLascas = postesLascas;
	}
		
	/**
	 * 
	 */
	public Double getEsticadoresFirmes() {
		return this.esticadoresFirmes;
	}

	/**
	 * 
	 */
	public void setEsticadoresFirmes(Double esticadoresFirmes) {
		this.esticadoresFirmes = esticadoresFirmes;
	}
		
	/**
	 * 
	 */
	public Double getLenha() {
		return this.lenha;
	}

	/**
	 * 
	 */
	public void setLenha(Double lenha) {
		this.lenha = lenha;
	}
		
	/**
	 * 
	 */
	public Essencia getEssencia() {
		return this.essencia;
	}

	/**
	 * 
	 */
	public void setEssencia(Essencia essencia) {
		this.essencia = essencia;
	}
					
	/**
	 * 
	 */
	public SupressaoVegetalFaixaServidao getSupressaoVegetalFaixaServidao() {
		return this.supressaoVegetalFaixaServidao;
	}

	/**
	 * 
	 */
	public void setSupressaoVegetalFaixaServidao(SupressaoVegetalFaixaServidao supressaoVegetalFaixaServidao) {
		this.supressaoVegetalFaixaServidao = supressaoVegetalFaixaServidao;
	}
	
	public Integer getPkSupressaoVegetalFaixaServidaoDestinoMaterial() {
		return pkSupressaoVegetalFaixaServidaoDestinoMaterial;
	}
	
	public void setPkSupressaoVegetalFaixaServidaoDestinoMaterial(
			Integer pkSupressaoVegetalFaixaServidaoDestinoMaterial) {
		this.pkSupressaoVegetalFaixaServidaoDestinoMaterial = pkSupressaoVegetalFaixaServidaoDestinoMaterial;
	}
	
	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return SupressaoVegetalFaixaServidaoDestinoMaterial
	 */
	public static SupressaoVegetalFaixaServidaoDestinoMaterial findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( SupressaoVegetalFaixaServidaoDestinoMaterial.class, pk );
	}
	
	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<SupressaoVegetalFaixaServidaoDestinoMaterial> findAll( Filter filter ) {
		return new PageIterator<SupressaoVegetalFaixaServidaoDestinoMaterial>( SupressaoVegetalFaixaServidaoDestinoMaterial.class, filter );
	}
	
	public static List<SupressaoVegetalFaixaServidaoDestinoMaterial> findAllBySupressaoVegetalFaixaServidao( SupressaoVegetalFaixaServidao supressaoVegetal ) {
		Map<String, Object> map = new Hashtable<String, Object>( 1 );
		map.put( "pkSupressaoVegetalFaixaServidao", supressaoVegetal.getPkSupressaoVegetalFaixaServidao());

		return QueryUtil.getResultListFromNamedQuery( "findAllBySupressaoVegetalFaixaServidao", map );
	}
}
		