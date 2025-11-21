package br.com.nexen.florestal.model.detalhe;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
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

/**
 * Classe de Reflorestamento (Para Corte de Reflorestamento Licenciado e Informativo de Plantio p/Floresta
 * Plantada Não Vinculada a Reposição Florestal)
 * 
 * @author Daniel Pires Martins
 * @since 24/05/2011
 */
@Entity
@Table( name = "f_reflorestamento" )
public class Reflorestamento implements Serializable {

	private static final long serialVersionUID = 7880101486293370349L;

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkReflorestamento;

	/**
	 * Área do projeto de reflorestamento (ha)
	 */
	private Double areaProjetoReflorestamento;

	/**
	 * Área de corte
	 */
	private Double areaCorte;

	/**
	 * 
	 */
	@ManyToOne( targetEntity = Essencia.class )
	@JoinColumn( name = "fkEssencia" )
	private Essencia especieFlorestal;

	/**
	 * Enum com os tipos de floresta plantada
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
	};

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
	 * Tipos de floresta plantada
	 */
	@Enumerated( EnumType.ORDINAL )
	private UnidadeMedida unidadeMedida;
	/**
	 * Número de árvores por hectare
	 */
	private Double numeroArvoreHectare;

	/**
	 * Número de árvores por área de corte
	 */
	private Double numeroArvoreAreaCorte;

	/**
	 * Volume mensurado
	 */
	private Double volumeMensurado;

	/**
	 * DAP (Diâmetro à altura do peito) Médio
	 */
	private Double dapMedio;

	/**
	 * Altura média
	 */
	private Double alturaMedia;

	/**
	 * Enum com os tipos de exploração
	 */
	public enum TipoExploracao {
		DESBASTE_SELETIVO( "Desbaste Seletivo" ), DESBASTE_SISTEMATICO( "Desbaste Sistematico" ), CORTE_RASO(
				"Corte Raso" );

		private final String nome;

		private TipoExploracao( String nome ) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	};

	/**
	 * Tipos de exploração
	 */
	@Enumerated( EnumType.ORDINAL )
	private TipoExploracao tipoExploracao;

	/**
	 * Porcentagem de Corte (Quando for selecionado o Desbaste)...
	 */
	private Double porcentagemCorte;

	/**
	 * Data de início do corte
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataInicioCorte;

	/**
	 * Data de término do corte
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataFimCorte;

	/**
	 * Descreva as Informações Complementares do Reflorestamento.
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String informacaoComplementar;

	/**
	 * Área Autorizada de Corte (ha)
	 */
	private Double areaAutorizadaCorte;

	/**
	 * Volumetria Total Aprovada do Certif. de Credito de Reposição Florestal 'CCRF' (m3)
	 */
	private Double volumetriaCCRF;

	/**
	 * Volumetria Total do Corte (m3)
	 */
	private Double volumetriaCorte;

	/**
	 * área de Vegetação Remanescente do imóvel rural (ha).
	 */
	private Double areaVegetacaoRemanescente;

	/**
	 * Número do Informativo de Plantio
	 * Nº do Inform. de Plantio que foi Protocolado ao Imasul como etapa obrigatória antes do Corte de
	 * Reflorest.
	 */
	@Column( length = 10 )
	private String numeroInformativoPlantio;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */
	private Integer distanciaImasul;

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

	public Double getPorcentagemCorte() {
		return porcentagemCorte;
	}

	public void setPorcentagemCorte( Double porcentagemCorte ) {
		this.porcentagemCorte = porcentagemCorte;
	}

	public Integer getDistanciaImasul() {
		return distanciaImasul;
	}

	public void setDistanciaImasul( Integer distanciaImasul ) {
		this.distanciaImasul = distanciaImasul;
	}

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

	@Override
	public String toString() {
		String toString = "";
		toString += "[id=" + pkReflorestamento + "],";
		toString += "[Área projeto reflorestamento=" + this.processo.getEmpreendimento().getAreaInformada() + "],";
		toString += "[Áre de corte=" + areaCorte + "],";
		toString +=
				"[Espécie florestal=" + ( especieFlorestal != null ? especieFlorestal.getNome() : "NULL" )
						+ "],";
		toString += "[Sistema silvicultural=" + sistemaSilvicultural.nome + "],";
		toString += "[Número árvore (ha)=" + numeroArvoreHectare + "],";
		toString += "[Número árvore área de corte=" + numeroArvoreAreaCorte + "],";
		toString += "[Volume mensurado=" + volumeMensurado + "],";
		toString += "[DAP médio=" + dapMedio + "],";
		toString += "[Altura média=" + alturaMedia + "],";
		toString += "[Tipo exploração=" + tipoExploracao.nome + "],";
		toString += "[Porcentagem Corte=" + porcentagemCorte + "],";
		toString += "[Data início corte=" + dataInicioCorte + "],";
		toString += "[Data fim corte=" + dataFimCorte + "],";
		toString += "[NumeroInformativoPlantio=" + numeroInformativoPlantio + "],";
		toString += "[Processo=" + ( processo != null ? processo.getPkProcesso() : "NULL" ) + "],";
		toString += "[Licença=" + ( licenca != null ? licenca.getPkLicenca() : "NULL" ) + "],";
		return toString;
	}

	/**
	 * @return the pkReflorestamento
	 */
	public Integer getPkReflorestamento() {
		return pkReflorestamento;
	}

	/**
	 * @param pkReflorestamento
	 *            the pkReflorestamento to set
	 */
	public void setPkReflorestamento( Integer pkReflorestamento ) {
		this.pkReflorestamento = pkReflorestamento;
	}

	/**
	 * @return the areaProjetoReflorestamento
	 */
	public Double getAreaProjetoReflorestamento() {
		return this.areaProjetoReflorestamento;
	}

	/**
	 * @param areaProjetoReflorestamento
	 *            the areaProjetoReflorestamento to set
	 */
	public void setAreaProjetoReflorestamento( Double areaProjetoReflorestamento ) {
		this.areaProjetoReflorestamento = areaProjetoReflorestamento;
	}

	/**
	 * @return the areaCorte
	 */
	public Double getAreaCorte() {
		return areaCorte;
	}

	/**
	 * @param areaCorte
	 *            the areaCorte to set
	 */
	public void setAreaCorte( Double areaCorte ) {
		this.areaCorte = areaCorte;
	}

	/**
	 * @return the especieFlorestal
	 */
	public Essencia getEspecieFlorestal() {
		return especieFlorestal;
	}

	/**
	 * @param especieFlorestal
	 *            the especieFlorestal to set
	 */
	public void setEspecieFlorestal( Essencia especieFlorestal ) {
		this.especieFlorestal = especieFlorestal;
	}

	/**
	 * @return the sistemaSilvicultural
	 */
	public SistemaSilvicultural getSistemaSilvicultural() {
		return sistemaSilvicultural;
	}

	/**
	 * @param sistemaSilvicultural
	 *            the sistemaSilvicultural to set
	 */
	public void setSistemaSilvicultural( SistemaSilvicultural sistemaSilvicultural ) {
		this.sistemaSilvicultural = sistemaSilvicultural;
	}
	
	public UnidadeMedida getUnidadeMedida() {
		return unidadeMedida;
	}

	public void setUnidadeMedida(UnidadeMedida unidadeMedida) {
		this.unidadeMedida = unidadeMedida;
	}

	/**
	 * @return the numeroArvoreHectare
	 */
	public Double getNumeroArvoreHectare() {
		return numeroArvoreHectare;
	}

	/**
	 * @param numeroArvoreHectare
	 *            the numeroArvoreHectare to set
	 */
	public void setNumeroArvoreHectare( Double numeroArvoreHectare ) {
		this.numeroArvoreHectare = numeroArvoreHectare;
	}

	/**
	 * @return the numeroArvoreAreaCorte
	 */
	public Double getNumeroArvoreAreaCorte() {
		return numeroArvoreAreaCorte;
	}

	/**
	 * @param numeroArvoreAreaCorte
	 *            the numeroArvoreAreaCorte to set
	 */
	public void setNumeroArvoreAreaCorte( Double numeroArvoreAreaCorte ) {
		this.numeroArvoreAreaCorte = numeroArvoreAreaCorte;
	}

	/**
	 * @return the volumeMensurado
	 */
	public Double getVolumeMensurado() {
		return volumeMensurado;
	}

	/**
	 * @param volumeMensurado
	 *            the volumeMensurado to set
	 */
	public void setVolumeMensurado( Double volumeMensurado ) {
		this.volumeMensurado = volumeMensurado;
	}

	/**
	 * @return the dapMedio
	 */
	public Double getDapMedio() {
		return dapMedio;
	}

	/**
	 * @param dapMedio
	 *            the dapMedio to set
	 */
	public void setDapMedio( Double dapMedio ) {
		this.dapMedio = dapMedio;
	}

	/**
	 * @return the alturaMedia
	 */
	public Double getAlturaMedia() {
		return alturaMedia;
	}

	/**
	 * @param alturaMedia
	 *            the alturaMedia to set
	 */
	public void setAlturaMedia( Double alturaMedia ) {
		this.alturaMedia = alturaMedia;
	}

	/**
	 * @return the tipoExploracao
	 */
	public TipoExploracao getTipoExploracao() {
		return tipoExploracao;
	}

	/**
	 * @param tipoExploracao
	 *            the tipoExploracao to set
	 */
	public void setTipoExploracao( TipoExploracao tipoExploracao ) {
		this.tipoExploracao = tipoExploracao;
	}

	/**
	 * @return the dataInicioCorte
	 */
	public Date getDataInicioCorte() {
		return dataInicioCorte;
	}

	/**
	 * @param dataInicioCorte
	 *            the dataInicioCorte to set
	 */
	public void setDataInicioCorte( Date dataInicioCorte ) {
		this.dataInicioCorte = dataInicioCorte;
	}

	/**
	 * @return the dataFimCorte
	 */
	public Date getDataFimCorte() {
		return dataFimCorte;
	}

	/**
	 * @param dataFimCorte
	 *            the dataFimCorte to set
	 */
	public void setDataFimCorte( Date dataFimCorte ) {
		this.dataFimCorte = dataFimCorte;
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
	 * Retorna o valor da areaAutorizadaCorte
	 * 
	 * @return Double
	 */
	public Double getAreaAutorizadaCorte() {
		return areaAutorizadaCorte;
	}

	/**
	 * Define o valor do atributo areaAutorizadaCorte.
	 * 
	 * @param areaAutorizadaCorte
	 *            Double
	 */
	public void setAreaAutorizadaCorte( Double areaAutorizadaCorte ) {
		this.areaAutorizadaCorte = areaAutorizadaCorte;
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
	 * Retorna o valor da volumetriaCorte
	 * 
	 * @return Double
	 */
	public Double getVolumetriaCorte() {
		return volumetriaCorte;
	}

	/**
	 * Define o valor do atributo volumetriaCorte.
	 * 
	 * @param volumetriaCorte
	 *            Double
	 */
	public void setVolumetriaCorte( Double volumetriaCorte ) {
		this.volumetriaCorte = volumetriaCorte;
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

	/**
	 * @return the licenca
	 */
	public Licenca getLicenca() {
		return licenca;
	}

	/**
	 * @param licenca
	 *            the licenca to set
	 */
	public void setLicenca( Licenca licenca ) {
		this.licenca = licenca;
	}

	/**
	 * @return the processo
	 */
	public Processo getProcesso() {
		return processo;
	}

	/**
	 * @param processo
	 *            the processo to set
	 */
	public void setProcesso( Processo processo ) {
		this.processo = processo;
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Reflorestamento> findAll() {
		String order[] = { "" };
		return QueryUtil.<Reflorestamento> findAll( Reflorestamento.class, order ).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Empreendimento
	 */
	public static Reflorestamento findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Reflorestamento.class, pk );
	}

	/**
	 * Retorna o detalhe de Reflorestamento de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static Reflorestamento findByProcesso( Processo processo ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( Reflorestamento.class, map );
	}

	/**
	 * Retorna o detalhe de Reflorestamento de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static Reflorestamento findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( Reflorestamento.class, map, em );
	}
}