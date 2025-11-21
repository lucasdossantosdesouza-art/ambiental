package br.com.nexen.florestal.model.detalhe;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;

/**
 * Classe de ReflorestamentoLicenciavel (Para ReflorestamentoLicenciavel - Obtenção de Licença de
 * Instalação/Operação (LIO)
 * 
 * @author Marcelo C. Souza
 * @since 25/05/2012
 */
@Entity
@Table( name = "f_reflorestamentoLicenciavel" )
public class ReflorestamentoLicenciavel implements Serializable {


	private static final long serialVersionUID = 7880101486293370349L;

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkReflorestamentoLicenciavel;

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
		toString += "[id=" + pkReflorestamentoLicenciavel + "],";
		toString += "[Área projeto reflorestamento=" + areaProjetoReflorestamento + "],";
		toString += "[volumetria Prevista=" + volumetriaPrevista + "],";
		toString += "[NumeroMudaProjeto=" + numeroMudaProjeto + "],";
		toString += "[Tipo exploração=" + tipoExploracao.nome + "],";
		toString += "[Porcentagem Corte=" + porcentagemCorte + "],";
		toString += "[Data início Plantio=" + dataInicioPlantio + "],";
		toString += "[Data fim Plantio=" + dataFimPlantio + "],";
		toString += "[Distancia Imasul=" + distanciaImasul + "],";
		toString += "[Objetivo=" + objetivo + "],";
		toString += "[Tecnica Utilizada=" + tecnicaUtilizada + "],";
		toString += "[Processo=" + ( processo != null ? processo.getPkProcesso() : "NULL" ) + "],";
		toString += "[Licença=" + ( licenca != null ? licenca.getPkLicenca() : "NULL" ) + "],";
		return toString;
	}

	/**
	 * @return the pkReflorestamentoLicenciavel
	 */
	public Integer getPkReflorestamentoLicenciavel() {
		return pkReflorestamentoLicenciavel;
	}

	/**
	 * @param pkReflorestamentoLicenciavel
	 *            the pkReflorestamentoLicenciavel to set
	 */
	public void setPkReflorestamentoLicenciavel( Integer pkReflorestamentoLicenciavel ) {
		this.pkReflorestamentoLicenciavel = pkReflorestamentoLicenciavel;
	}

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

	public List<ReflorestamentoLicenciavelPlantio> getReflorestamentoLicenciaveisPlantios() {
		return ReflorestamentoLicenciavelPlantio.findAllByReflorestamentoLicenciavel( this );
	}


	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ReflorestamentoLicenciavel> findAll() {
		String order[] = { "" };
		return QueryUtil.<ReflorestamentoLicenciavel> findAll( ReflorestamentoLicenciavel.class, order ).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Empreendimento
	 */
	public static ReflorestamentoLicenciavel findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( ReflorestamentoLicenciavel.class, pk );
	}

	/**
	 * Retorna o detalhe de ReflorestamentoLicenciavel de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static ReflorestamentoLicenciavel findByProcesso( Processo processo ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( ReflorestamentoLicenciavel.class, map );
	}

	/**
	 * Retorna o detalhe de ReflorestamentoLicenciavel de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static ReflorestamentoLicenciavel findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( ReflorestamentoLicenciavel.class, map, em );
	}
}