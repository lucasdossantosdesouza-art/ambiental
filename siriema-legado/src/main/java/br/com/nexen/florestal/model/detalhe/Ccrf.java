/**
 * 
 */
package br.com.nexen.florestal.model.detalhe;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Column;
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
 * Classe de Ccrf (Plantio de Reflorestamento com Finalidade de Crédito de Reposição Florestal/PSS)
 * 
 * @author Marcelo C. Souza
 * @since 14/02/2012
 * 
 */
@Entity
@Table( name = "f_ccrf" )
public class Ccrf implements Serializable {

	private static final long serialVersionUID = -1465837600232355160L;;

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkCcrf;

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
	 * Número de árvores por hectare
	 */
	private Double numeroArvoreHectare;

	/**
	 * Objetivo do ccrf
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
	 * Descreva as Informações Complementares do Ccrf.
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String informacaoComplementar;

	/**
	 * Número de Árvores/Área do Projeto
	 */
	private Double numeroArvoreProjeto;

	/**
	 * Volumetria Total Aprovada do Certif. de Credito de Reposição Florestal 'CCRF' (m3)
	 */
	private Double volumetriaCCRF;

	/**
	 * área de Vegetação Remanescente do imóvel rural (ha).
	 */
	private Double areaVegetacaoRemanescente;

	/**
	 * Número do Informativo de Plantio
	 * Nº do Inform. de Plantio que foi Protocolado ao Imasul como etapa obrigatória antes da Solicitação do
	 * CCRF
	 */
	@Column( length = 10 )
	private String numeroInformativoPlantio;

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

	public Integer getPkCcrf() {
		return pkCcrf;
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

	public void setPkCcrf( Integer pkCcrf ) {
		this.pkCcrf = pkCcrf;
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
	 * Retorna o valor da volumetriaCCRF
	 * 
	 * @return Double
	 */
	public Double getVolumetriaCCRF() {
		return volumetriaCCRF;
	}

	/**
	 * Define o valor do atributo volumetriaCCRF.
	 * 
	 * @param volumetriaCCRF
	 *            Double
	 */
	public void setVolumetriaCCRF( Double volumetriaCCRF ) {
		this.volumetriaCCRF = volumetriaCCRF;
	}

	/**
	 * Retorna o valor de numeroInformativoPlantio
	 * 
	 * @return String
	 */
	public String getNumeroInformativoPlantio() {
		return numeroInformativoPlantio;
	}

	/**
	 * Define o valor do atributo numeroInformativoPlantio.
	 * 
	 * @param numeroInformativoPlantio
	 *            String
	 */
	public void setNumeroInformativoPlantio( String numeroInformativoPlantio ) {
		this.numeroInformativoPlantio = numeroInformativoPlantio;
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
		toString += "[id=" + pkCcrf + "],";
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
	public static PageIterator<Ccrf> findAll( Filter filter ) {
		return new PageIterator<Ccrf>( Ccrf.class, filter );
	}

	/**
	 * Método para recuperar o objeto pelo filtro
	 * 
	 * @param filter
	 * @return
	 */
	public static Ccrf findByPrimaryKey( Filter filter ) {
		return QueryUtil.<Ccrf> find( Ccrf.class, Integer.valueOf( filter.getParameters().get( "pkCcrf" ).toString() ) );
	}

	/**
	 * Método para recuperar o objeto pela chave primária
	 * 
	 * @param pkCcrf
	 * @return
	 */
	public static Ccrf findByPrimaryKey( Integer pkCcrf ) {
		return QueryUtil.<Ccrf> find( Ccrf.class, pkCcrf );
	}

	/**
	 * Retorna o detalhe de Ccrf de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static Ccrf findByProcesso( Processo processo ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( Ccrf.class, map );
	}

	/**
	 * Retorna o detalhe de Ccrf de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static Ccrf findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( Ccrf.class, map, em );
	}
}