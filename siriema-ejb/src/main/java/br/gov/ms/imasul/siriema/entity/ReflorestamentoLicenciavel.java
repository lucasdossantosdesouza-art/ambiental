package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;



/**
 * Classe de ReflorestamentoLicenciavel (Para ReflorestamentoLicenciavel - Obtenção de Licença de
 * Instalação/Operação (LIO)
 * 
 * @author Marcelo C. Souza
 * @since 02/07/2015
 */
@Entity
@Table( name = "f_reflorestamentoLicenciavel" )
@AttributeOverride(name = "id", column = @Column(name = "pkReflorestamentoLicenciavel"))
public class ReflorestamentoLicenciavel extends BaseEntity implements IBlocoDetalhamento {

	private static final long serialVersionUID = 1L;


	/**
	 * Área do projeto de reflorestamento (ha)
	 */
	private Double areaProjetoReflorestamento;

	/**
	 * Volume Previsto (m3).
	 */
	private Double volumetriaPrevista;

	/**
	 * Número de Mudas do Projeto
	 */
	private Integer numeroMudaProjeto;

	/**
	 * Data de início do plantio
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataInicioPlantio;

	/**
	 * Data de término do plantio
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataFimPlantio;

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
	 * Descreva os Objetivos do Reflorestamento.
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String objetivo;

	/**
	 * Descreva as Principais Técnicas a serem Utilizadas.
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String tecnicaUtilizada;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */
	private Integer distanciaImasul;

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

	public Double getVolumetriaPrevista() {
		return volumetriaPrevista;
	}

	public void setVolumetriaPrevista(Double volumetriaPrevista) {
		this.volumetriaPrevista = volumetriaPrevista;
	}
	/**
	 * Licença
	 */

	@JoinColumn(name = "fklicenca")
	@ManyToOne(targetEntity = Licenca.class)
	private Licenca licenca;

	/**
	 * Processo
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkProcesso" )
	private Processo processo;


	/**
	 * @return the areaProjetoReflorestamento
	 */
	public Double getAreaProjetoReflorestamento() {
		return areaProjetoReflorestamento;
	}

	/**
	 * @param areaProjetoReflorestamento
	 *            the areaProjetoReflorestamento to set
	 */
	public void setAreaProjetoReflorestamento( Double areaProjetoReflorestamento ) {
		this.areaProjetoReflorestamento = areaProjetoReflorestamento;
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
	 * @return the dataInicioPlantio
	 */
	public Date getDataInicioPlantio() {
		return dataInicioPlantio;
	}

	/**
	 * @param dataInicioPlantio
	 *            the dataInicioPlantio to set
	 */
	public void setDataInicioPlantio( Date dataInicioPlantio ) {
		this.dataInicioPlantio = dataInicioPlantio;
	}

	/**
	 * @return the dataFimPlantio
	 */
	public Date getDataFimPlantio() {
		return dataFimPlantio;
	}

	/**
	 * @param dataFimPlantio
	 *            the dataFim Plantio to set
	 */
	public void setDataFimPlantio( Date dataFimPlantio ) {
		this.dataFimPlantio = dataFimPlantio;
	}

	public Integer getNumeroMudaProjeto() {
		return numeroMudaProjeto;
	}

	public void setNumeroMudaProjeto( Integer numeroMudaProjeto ) {
		this.numeroMudaProjeto = numeroMudaProjeto;
	}

	public String getObjetivo() {
		return objetivo;
	}

	public void setObjetivo( String objetivo ) {
		this.objetivo = objetivo;
	}

	public String getTecnicaUtilizada() {
		return tecnicaUtilizada;
	}

	public void setTecnicaUtilizada( String tecnicaUtilizada ) {
		this.tecnicaUtilizada = tecnicaUtilizada;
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


	@OneToMany(mappedBy = "reflorestamentoLicenciavel", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<ReflorestamentoLicenciavelPlantio> reflorestamentoLicenciavelPlantios = new ArrayList<ReflorestamentoLicenciavelPlantio>();
	
	/**
	 * 
	 */
	public List<ReflorestamentoLicenciavelPlantio> getReflorestamentoLicenciavelPlantios() {
		return reflorestamentoLicenciavelPlantios;
	}

	public void setReflorestamentoLicenciavelPlantios(
			List<ReflorestamentoLicenciavelPlantio> reflorestamentoLicenciavelPlantios) {
		this.reflorestamentoLicenciavelPlantios = reflorestamentoLicenciavelPlantios;
	}

}