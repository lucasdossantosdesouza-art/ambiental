/**
 * 
 */
package br.com.nexen.florestal.model.detalhe;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Classe de Plantio (Informativo de Plantio de Reflorestamento)
 * 
 * @author Daniel Pires Martins
 * @since 07/06/2011
 * 
 */
@Entity
@Table( name = "f_plantio" )
public class Plantio implements Serializable {

	private static final long serialVersionUID = -1465837600232355160L;;

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkPlantio;

	/**
	 * Área do projeto de reflorestamento (ha)
	 */
	private Double areaProjetoReflorestamento;

	/**
	 * Espécie Florestal
	 */
	@ManyToOne( targetEntity = Essencia.class )
	@JoinColumn( name = "fkEssencia" )
	private Essencia especieFlorestal;

	/**
	 * Enum com os tipos de floresta plantada
	 * 
	 * @author Daniel Pires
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
	
	public enum UnidadeMedida {
		/*0*/	METROS_CUBICOS("m³"),
		/*1*/	ESTIRPE("Estirpe"),
		/*2*/	QUILOGRAMA("Kg"),
		/*3*/	LITRO("l");
		
		
			private final String nome;

			private UnidadeMedida(String nome) {
				this.nome = nome;
			}

			/**
			 * 
			 */
			public String getNome() {
				return this.nome;
			}

	}
	
	/**
	 * Unidade de Medida
	 */
	@Enumerated( EnumType.ORDINAL )
	private UnidadeMedida unidadeMedida;

	/**
	 * Número de árvores por hectare
	 */
	private Double numeroArvoreHectare;

	/**
	 * Objetivo do plantio
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String objetivo;

	/**
	 * Data de início do Plantio de reflorestamento
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataInicioPlantio;

	/**
	 * Data de término do Plantio de reflorestamento
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataFimPlantio;

	/**
	 * Procedência das mudas
	 */
	private Integer clone;

	/**
	 * Procedência
	 */
	private String procedenciaClone;

	/**
	 * Procedência das mudas
	 */
	private Integer semente;

	/**
	 * Procendência
	 */
	private String procedenciaMelhoramento;

	/**
	 * Houve desbaste?
	 */
	private Integer desbaste;

	/**
	 * Número de árvores ao final da rotação
	 */
	private Double numeroArvoreDesbaste;

	/**
	 * Tempo de rotação
	 */
	private Double tempoRotacao;

	/**
	 * Descreva as Informações Complementares do Plantio.
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String informacaoComplementar;

	/**
	 * Número de Árvores/Área do Projeto
	 */
	private Double numeroArvoreProjeto;

	/**
	 * Volumetria Total Prevista (m3)
	 */
	private Double volumetriaPrevista;

	/**
	 * área de Vegetação Remanescente do imóvel rural (ha).
	 */
	private Double areaVegetacaoRemanescente;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

	/**
	 * Licença
	 */
	@ManyToOne( targetEntity = Licenca.class )
	@JoinColumn( name = "fkLicenca" )
	private Licenca licenca;

	/**
	 * Processo
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkProcesso" )
	private Processo processo;

	public Double getAreaProjetoReflorestamento() {
		return areaProjetoReflorestamento;
	}

	public Integer getClone() {
		return clone;
	}

	public Date getDataFimPlantio() {
		return dataFimPlantio;
	}

	public Date getDataInicioPlantio() {
		return dataInicioPlantio;
	}

	public Integer getDesbaste() {
		return desbaste;
	}

	public Essencia getEspecieFlorestal() {
		return especieFlorestal;
	}

	public Licenca getLicenca() {
		return licenca;
	}

	public Double getNumeroArvoreDesbaste() {
		return numeroArvoreDesbaste;
	}

	public Double getNumeroArvoreHectare() {
		return numeroArvoreHectare;
	}

	public String getObjetivo() {
		return objetivo;
	}

	public Integer getPkPlantio() {
		return pkPlantio;
	}

	public String getProcedenciaClone() {
		return procedenciaClone;
	}

	public String getProcedenciaMelhoramento() {
		return procedenciaMelhoramento;
	}

	public Processo getProcesso() {
		return processo;
	}

	public Integer getSemente() {
		return semente;
	}

	public SistemaSilvicultural getSistemaSilvicultural() {
		return sistemaSilvicultural;
	}

	public Double getTempoRotacao() {
		return tempoRotacao;
	}

	public void setAreaProjetoReflorestamento( Double areaProjetoReflorestamento ) {
		this.areaProjetoReflorestamento = areaProjetoReflorestamento;
	}

	public void setClone( Integer clone ) {
		this.clone = clone;
	}

	public void setDataFimPlantio( Date dataFimPlantio ) {
		this.dataFimPlantio = dataFimPlantio;
	}

	public void setDataInicioPlantio( Date dataInicioPlantio ) {
		this.dataInicioPlantio = dataInicioPlantio;
	}

	public void setDesbaste( Integer desbaste ) {
		this.desbaste = desbaste;
	}

	public void setEspecieFlorestal( Essencia especieFlorestal ) {
		this.especieFlorestal = especieFlorestal;
	}

	public void setLicenca( Licenca licenca ) {
		this.licenca = licenca;
	}

	public void setNumeroArvoreDesbaste( Double numeroArvoreDesbaste ) {
		this.numeroArvoreDesbaste = numeroArvoreDesbaste;
	}

	public void setNumeroArvoreHectare( Double numeroArvoreHectare ) {
		this.numeroArvoreHectare = numeroArvoreHectare;
	}

	public void setObjetivo( String objetivo ) {
		this.objetivo = objetivo;
	}

	public void setPkPlantio( Integer pkPlantio ) {
		this.pkPlantio = pkPlantio;
	}

	public void setProcedenciaClone( String procedenciaClone ) {
		this.procedenciaClone = procedenciaClone;
	}

	public void setProcedenciaMelhoramento( String procedenciaMelhoramento ) {
		this.procedenciaMelhoramento = procedenciaMelhoramento;
	}

	/**
	 * Retorna o valor da informacaoComplementar.
	 * 
	 * @return String
	 */
	public String getInformacaoComplementar() {
		return this.informacaoComplementar;
	}

	/**
	 * Define o valor do atributo informacaoComplementar.
	 * 
	 * @param informacaoComplementar
	 *            String
	 */
	public void setInformacaoComplementar( String informacaoComplementar ) {
		this.informacaoComplementar = informacaoComplementar;
	}

	/**
	 * Retorna o valor do numeroArvoreProjeto
	 * 
	 * @return Integer
	 */
	public Double getNumeroArvoreProjeto() {
		return this.numeroArvoreProjeto;
	}

	/**
	 * Define o valor do atributo numeroArvoreProjeto.
	 * 
	 * @param numeroArvoreProjeto
	 *            Integer
	 */
	public void setNumeroArvoreProjeto( Double numeroArvoreProjeto ) {
		this.numeroArvoreProjeto = numeroArvoreProjeto;
	}

	/**
	 * Retorna o valor da volumetriaPrevista
	 * 
	 * @return Double
	 */
	public Double getVolumetriaPrevista() {
		return volumetriaPrevista;
	}

	/**
	 * Define o valor do atributo volumetriaPrevista.
	 * 
	 * @param volumetriaPrevista
	 *            Double
	 */
	public void setVolumetriaPrevista( Double volumetriaPrevista ) {
		this.volumetriaPrevista = volumetriaPrevista;
	}

	public void setProcesso( Processo processo ) {
		this.processo = processo;
	}

	public void setSemente( Integer semente ) {
		this.semente = semente;
	}

	public void setSistemaSilvicultural( SistemaSilvicultural sistemaSilvicultural ) {
		this.sistemaSilvicultural = sistemaSilvicultural;
	}

	public void setTempoRotacao( Double tempoRotacao ) {
		this.tempoRotacao = tempoRotacao;
	}
	
	public UnidadeMedida getUnidadeMedida() {
		return unidadeMedida;
	}

	public void setUnidadeMedida(UnidadeMedida unidadeMedida) {
		this.unidadeMedida = unidadeMedida;
	}

	/**
	 * Retorna o valor da areaVegetacaoRemanescente.
	 * 
	 * @return Double
	 */
	public Double getAreaVegetacaoRemanescente() {
		return this.areaVegetacaoRemanescente;
	}

	/**
	 * Define o valor do atributo areaVegetacaoRemanescente.
	 * 
	 * @param areaVegetacaoRemanescente
	 *            Double
	 */
	public void setAreaVegetacaoRemanescente( Double areaVegetacaoRemanescente ) {
		this.areaVegetacaoRemanescente = areaVegetacaoRemanescente;
	}

	public Integer getDistanciaImasul() {
		return distanciaImasul;
	}

	public void setDistanciaImasul( Integer distanciaImasul ) {
		this.distanciaImasul = distanciaImasul;
	}

	@Override
	public String toString() {
		String toString = "";
		toString += "[id=" + pkPlantio + "],";
		toString += "[Área Projeto Reflorestamento=" + areaProjetoReflorestamento + "],";
		toString +=
				"[Espécie Florestal=" + ( especieFlorestal != null ? especieFlorestal.getNome() : "NULL" )
						+ "],";
		toString += "[Sistema Silvicultural=" + sistemaSilvicultural.nome + "],";
		toString += "[Número Árvore (ha)=" + numeroArvoreHectare + "],";
		toString += "[Objetivo=" + objetivo + "],";
		toString += "[Data Início Plantio=" + dataInicioPlantio + "],";
		toString += "[Data Fim Plantio=" + dataFimPlantio + "],";
		toString += "[Clone=" + clone + "],";
		toString += "[Procedência Clone=" + procedenciaClone + "],";
		toString += "[Semente=" + semente + "],";
		toString += "[Procedência Melhoramento=" + procedenciaMelhoramento + "],";
		toString += "[Desbaste=" + desbaste + "],";
		toString += "[Número Árvore Desbaste=" + numeroArvoreDesbaste + "],";
		toString += "[Tempo Rotação=" + tempoRotacao + "],";
		toString += "[Volumetria Prevista=" + volumetriaPrevista + "],";
		toString += "[Processo=" + ( processo != null ? processo.getPkProcesso() : "NULL" ) + "],";
		toString += "[Licença=" + ( licenca != null ? licenca.getPkLicenca() : "NULL" ) + "]";
		return toString;
	}

	/**
	 * Método para recuperar todos os registros
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<Plantio> findAll( Filter filter ) {
		return new PageIterator<Plantio>( Plantio.class, filter );
	}

	/**
	 * Método para recuperar o objeto pelo filtro
	 * 
	 * @param filter
	 * @return
	 */
	public static Plantio findByPrimaryKey( Filter filter ) {
		return QueryUtil.<Plantio> find( Plantio.class, Integer.valueOf( filter.getParameters().get( "pkPlantio" ).toString() ) );
	}

	/**
	 * Método para recuperar o objeto pela chave primária
	 * 
	 * @param pkPlantio
	 * @return
	 */
	public static Plantio findByPrimaryKey( Integer pkPlantio ) {
		return QueryUtil.<Plantio> find( Plantio.class, pkPlantio );
	}

	/**
	 * Retorna o detalhe de Plantio de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static Plantio findByProcesso( Processo processo ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( Plantio.class, map );
	}

	/**
	 * Retorna o detalhe de Plantio de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static Plantio findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( Plantio.class, map, em );
	}
}