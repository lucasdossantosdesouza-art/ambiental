/**
 * 
 */
package br.com.nexen.florestal.model.detalhe;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Classe de ReflorestamentoLicenciavelPlantio (Utilizado para o ReflorestamentoLicenciavel para Obtenção de
 * Licença de Instalação/Operação (LIO))
 * 
 * @author Marcelo C. Souza
 * @since 25/05/2012
 * 
 */
@Entity
@Table( name = "f_reflorestamentoLicenciavelPlantio" )
@NamedQuery( name = "findReflorestamentoLicenciavelPlantioByReflorestamentoLicenciavel", query = "Select rlp From ReflorestamentoLicenciavelPlantio rlp Where rlp.reflorestamentoLicenciavel.pkReflorestamentoLicenciavel = :pkReflorestamentoLicenciavel" )
public class ReflorestamentoLicenciavelPlantio implements Serializable {

	private static final long serialVersionUID = -1465837600232355160L;;

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkReflorestamentoLicenciavelPlantio;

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

	public Integer getPkReflorestamentoLicenciavelPlantio() {
		return pkReflorestamentoLicenciavelPlantio;
	}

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

	public void setPkReflorestamentoLicenciavelPlantio( Integer pkReflorestamentoLicenciavelPlantio ) {
		this.pkReflorestamentoLicenciavelPlantio = pkReflorestamentoLicenciavelPlantio;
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

	@Override
	public String toString() {
		String toString = "";
		toString += "[id=" + pkReflorestamentoLicenciavelPlantio + "],";
		toString += "[Área Efetivo Plantio=" + areaEfetivoPlantio + "],";
		toString +=
				"[Espécie Florestal=" + ( especieFlorestal != null ? especieFlorestal.getNome() : "NULL" )
						+ "],";
		toString += "[Sistema Silvicultural=" + sistemaSilvicultural.nome + "],";
		toString += "[Número Muda (ha)=" + numeroMudaHectare + "],";
		toString += "[clone=" + clone + "],";
		toString += "[semente=" + semente + "],";
		toString +=
				"[ReflorestamentoLicenciavel="
						+ ( reflorestamentoLicenciavel != null ? reflorestamentoLicenciavel.getPkReflorestamentoLicenciavel() : "NULL" )
						+ "]";
		return toString;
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
	 * Retorna o detalhe de ReflorestamentoLicenciavelPlantio de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static ReflorestamentoLicenciavelPlantio findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( ReflorestamentoLicenciavelPlantio.class, map, em );
	}

	public static List<ReflorestamentoLicenciavelPlantio> findAllByReflorestamentoLicenciavel( ReflorestamentoLicenciavel reflorestamentoLicenciavel ) {
		Map<String, Object> map = new Hashtable<String, Object>( 1 );
		map.put( "pkReflorestamentoLicenciavel", reflorestamentoLicenciavel.getPkReflorestamentoLicenciavel() );

		return QueryUtil.getResultListFromNamedQuery( "findReflorestamentoLicenciavelPlantioByReflorestamentoLicenciavel", map );
	}

}