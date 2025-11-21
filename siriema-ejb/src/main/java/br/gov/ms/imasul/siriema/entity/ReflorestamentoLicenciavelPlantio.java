/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Classe de ReflorestamentoLicenciavelPlantio (Utilizado para o ReflorestamentoLicenciavel para Obtenção de
 * Licença de Instalação/Operação (LIO))
 * 
 * @author Marcelo C. Souza
 * @since 02/07/2015
 * 
 */
@Entity
@Table( name = "f_reflorestamentoLicenciavelPlantio" )
@AttributeOverride(name = "id", column = @Column(name = "pkReflorestamentoLicenciavelPlantio"))
@NamedQuery( name = "findReflorestamentoLicenciavelPlantioByReflorestamentoLicenciavel", query = "Select rlp From ReflorestamentoLicenciavelPlantio rlp Where rlp.reflorestamentoLicenciavel = :reflorestamentoLicenciavel" )
																					 	 
public class ReflorestamentoLicenciavelPlantio extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = ReflorestamentoLicenciavel.class )
	@JoinColumn( name = "fkReflorestamentoLicenciavel" )
	private ReflorestamentoLicenciavel reflorestamentoLicenciavel;

	/**
	 * Espécie Florestal
	 */
	@ManyToOne( targetEntity = Essencia.class )
	@JoinColumn( name = "fkEssencia" )
	private Essencia especieFlorestal;

	
	/**
	 * 
	 */
	public ReflorestamentoLicenciavelPlantio() {
	}
	
	/**
	 * 
	 */
	public ReflorestamentoLicenciavelPlantio(ReflorestamentoLicenciavel reflorestamentoLicenciavel, Essencia essencia) {
		this.reflorestamentoLicenciavel = reflorestamentoLicenciavel;
		this.especieFlorestal = essencia;
	}

	
	
	
	
	/**
	 * Área do efetivo plantio do reflorestamento (ha)
	 */
	private Double areaEfetivoPlantio;

	/**
	 * Número de mudas por hectare
	 */
	private Double numeroMudaHectare;

	/**
	 * Ciclo de Corte (em anos)
	 */
	private Integer cicloCorte;

	/**
	 * Enum com os tipos de floresta plantada
	 * 
	 * @author Marcelo C. Souza
	 * 
	 */
	public enum SistemaSilvicultural {
		MONOCULTURA( "Monocultura" ), SILVIPASTORIL( "Silvipastoril" ), AGROSILVIPASTORIL(
				"Agrosilvipastoril" );

		private final String nome;

		private SistemaSilvicultural( String nome ) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	}

	/**
	 * Tipos de floresta plantada
	 */
	@Enumerated( EnumType.ORDINAL )
	private SistemaSilvicultural sistemaSilvicultural;

	/**
	 * Clone
	 */
	private String clone;

	/**
	 * Semente
	 */
	private Integer semente;


	public Double getAreaProjetoReflorestamento() {
		return areaEfetivoPlantio;
	}

	public String getClone() {
		return clone;
	}

	public Essencia getEspecieFlorestal() {
		return especieFlorestal;
	}

	public Double getNumeroMudaHectare() {
		return numeroMudaHectare;
	}

	public Integer getSemente() {
		return semente;
	}

	public SistemaSilvicultural getSistemaSilvicultural() {
		return sistemaSilvicultural;
	}

	public void setAreaEfetivoPlantio( Double areaEfetivoPlantio ) {
		this.areaEfetivoPlantio = areaEfetivoPlantio;
	}

	public void setClone( String clone ) {
		this.clone = clone;
	}

	public void setEspecieFlorestal( Essencia especieFlorestal ) {
		this.especieFlorestal = especieFlorestal;
	}

	public void setNumeroMudaHectare( Double numeroMudaHectare ) {
		this.numeroMudaHectare = numeroMudaHectare;
	}

	public void setSemente( Integer semente ) {
		this.semente = semente;
	}

	public void setSistemaSilvicultural( SistemaSilvicultural sistemaSilvicultural ) {
		this.sistemaSilvicultural = sistemaSilvicultural;
	}

	public ReflorestamentoLicenciavel getReflorestamentoLicenciavel() {
		return reflorestamentoLicenciavel;
	}

	public void setReflorestamentoLicenciavel( ReflorestamentoLicenciavel reflorestamentoLicenciavel ) {
		this.reflorestamentoLicenciavel = reflorestamentoLicenciavel;
	}

	public Integer getCicloCorte() {
		return cicloCorte;
	}

	public void setCicloCorte( Integer cicloCorte ) {
		this.cicloCorte = cicloCorte;
	}

	public Double getAreaEfetivoPlantio() {
		return areaEfetivoPlantio;
	}


	/**
	 * Método para recuperar todos os registros
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<ReflorestamentoLicenciavelPlantio> findAll( Filter filter ) {
		return new PageIterator<ReflorestamentoLicenciavelPlantio>( ReflorestamentoLicenciavelPlantio.class, filter );
	}

	/**
	 * Método para recuperar o objeto pelo filtro
	 * 
	 * @param filter
	 * @return
	 */
	public static ReflorestamentoLicenciavelPlantio findByPrimaryKey( Filter filter ) {
		return QueryUtil.<ReflorestamentoLicenciavelPlantio> find( ReflorestamentoLicenciavelPlantio.class, Integer.valueOf( filter.getParameters().get( "pkReflorestamentoLicenciavelPlantio" ).toString() ) );
	}

	/**
	 * Método para recuperar o objeto pela chave primária
	 * 
	 * @param pkReflorestamentoLicenciavelPlantio
	 * @return
	 */
	public static ReflorestamentoLicenciavelPlantio findByPrimaryKey( Integer pkReflorestamentoLicenciavel ) {
		return QueryUtil.<ReflorestamentoLicenciavelPlantio> find( ReflorestamentoLicenciavelPlantio.class, pkReflorestamentoLicenciavel );
	}

	/**
	 * Retorna o detalhe de ReflorestamentoLicenciavelPlantio de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static ReflorestamentoLicenciavelPlantio findByProcesso( Processo processo ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( ReflorestamentoLicenciavelPlantio.class, map );
	}


	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private ReflorestamentoLicenciavel owner;
		private List<Essencia> members;
		
		public CollectionBuilder owner(ReflorestamentoLicenciavel owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Essencia> members) {
			this.members = members;
			return this;
		}
		
		public List<ReflorestamentoLicenciavelPlantio> build() {
			List<ReflorestamentoLicenciavelPlantio> list = new ArrayList<ReflorestamentoLicenciavelPlantio>();
			for (Essencia member : this.members) {
				list.add(new ReflorestamentoLicenciavelPlantio(owner, member));
			}
			return list;
		}

	}

}