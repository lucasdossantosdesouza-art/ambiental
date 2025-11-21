package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlTransient;

import br.com.nexen.florestal.util.Pendencia;
import org.jfree.util.Log;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Processo.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um processo. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia
 * @version 1.0
 * @see ProcessoDocumento
 * @see PendenciaProcesso
 * @see PessoaProcesso
 * @see Empreendimento
 * @see TipoProcesso
 * @see Caminho
 * @see ParecerProcesso
 */
@Entity
@Table( name = "f_Processo" )
@NamedQueries( {
		@NamedQuery( name = "Processo.findByNumero",
				query = "Select p From Processo p Where p.numero = :numero " ),
		@NamedQuery( name = "Processo.findByEmpreendimento",
				query = "Select p From Processo p Where p.empreendimento.pkEmpreendimento = :pkEmpreendimento " ),
		@NamedQuery(
				name = "Processo.findByNumeroSpiDataNomeEmpreendimentoTipoProcessoOr",
				query = "Select p From Processo p Where "
						+ "( p.numero = :numero or p.spi = :spi or p.empreendimento.nome like :nomeEmpreendimento or "
						+ "p.dataFormacao between :dataInicial and :dataFinal or p.caminho.dataEntrada between :dataInicial and :dataFinal or "
						+ "p.tipoProcesso.nome like :nomeTipoProcesso ) and p.statusProcesso = :statusProcesso Order By p.dataFormacao" ),
		@NamedQuery(name = "findNomeBlocoDetalhamentoByIdProcesso", query = "SELECT processoEmpreendimentoDetalhamento.blocoDetalhamento " +
				" FROM Processo p, TipoProcesso tp, Empreendimento e, "+
				"	TipoEmpreendimento te, "+
				"	TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimentos, "+
				"	ProcessoEmpreendimentoDetalhamento processoEmpreendimentoDetalhamento, "+
				"	BlocoDetalhamento blocoDetalhamento"+
				"		WHERE " +
				"	p.tipoProcesso.pkTipoProcesso = tp.pkTipoProcesso " +
				"	AND p.empreendimento.pkEmpreendimento = e.pkEmpreendimento" +
				"	AND e.tipoEmpreendimento.pkTipoEmpreendimento = te.pkTipoEmpreendimento" +

				"	AND tp.pkTipoProcesso = tipoProcessoTipoEmpreendimentos.tipoProcesso.pkTipoProcesso" +
                "	AND te.pkTipoEmpreendimento = tipoProcessoTipoEmpreendimentos.tipoEmpreendimento.pkTipoEmpreendimento" +

                "	AND tipoProcessoTipoEmpreendimentos.pkTipoProcessoTipoEmpreendimento = processoEmpreendimentoDetalhamento.tipoProcessoTipoEmpreendimento.pkTipoProcessoTipoEmpreendimento" +
                "	AND processoEmpreendimentoDetalhamento.blocoDetalhamento.pkBlocoDetalhamento = blocoDetalhamento.pkBlocoDetalhamento" +

				"	AND blocoDetalhamento.pkBlocoDetalhamento IN " +
				"(SELECT bdAux.pkBlocoDetalhamento"+
				"				FROM BlocoDetalhamento bdAux"+
				"				WHERE bdAux.model IN ('ExploracaoVegetal', 'SupressaoVegetal',  'AproveitamentoLenhoso', 'AproveitamentoLenhosoAAVencida','SupressaoVegetalFaixaServidao')" +
				"			 )"+
				"		AND p.pkProcesso LIKE :pkProcesso")
        } )
public class Processo implements Serializable {

	private static final long serialVersionUID = 1814615165055824120L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkProcesso;

	/**
	 * Número do processo..
	 */
	private String numero;

	@Transient
	private boolean respondida;

	@Transient
	private boolean aberta;

	/**
	 * Numero spi (Sistema de Protocolo Integrado do Estado)
	 */
	private String spi;

	/**
	 * Data de Formação do Processo
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataFormacao;

	/**
	 * Status do Processo
	 */
	@Enumerated( EnumType.ORDINAL )
	private StatusProcesso statusProcesso = StatusProcesso.Ativo;

	/**
	 * ENUM do Status do Processo (Para permitir Exclusão de Um PRÉ-PROCESSO) 0
	 * = Inativo 1 = Ativo
	 */
	public enum StatusProcesso {
		Inativo, Ativo
	};

	@Enumerated(EnumType.ORDINAL)
	private StatusPagamento statusPagamento;
	
	/**
	 * 
	 */
	private Boolean cienciaAlteracaoNome;
	
	/**
	 * 
	 */
	public Boolean getCienciaAlteracaoNome() {
		return this.cienciaAlteracaoNome;
	}

	/**
	 * 
	 */
	public void setCienciaAlteracaoNome(Boolean cienciaAlteracaoNome) {
		this.cienciaAlteracaoNome = cienciaAlteracaoNome;
	}
	
	public enum StatusPagamento{
		Em_Aberto("Em Aberto"), Pago ("Pago"), Isento("Isento");
		private String nome;
		
		private StatusPagamento(String nome){
			this.setNome(nome);
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}
	};
	
	
	/**
	 * Define o objeto de referencia.
	 */
	
	@ManyToOne( targetEntity = Empreendimento.class )
	@JoinColumn( name = "fkEmpreendimento" )
	private Empreendimento empreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	
	@ManyToOne( targetEntity = TipoProcesso.class )
	@JoinColumn( name = "fkTipoProcesso" )
	private TipoProcesso tipoProcesso;

	/**
	 * Define o objeto de referencia.
	 */
	
	@ManyToOne( targetEntity = Caminho.class )
	@JoinColumn( name = "fkCaminho" )
	private Caminho caminho;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Pessoa.class )
	@JoinColumn( name = "fkPessoa" )
	private Pessoa pessoa;

	@Transient
	private PendenciaProcesso pendenciaProcesso;

	@Transient
	private boolean temLicencaAssinada;

	@Transient
	private boolean temLicencaAssinadaVisaoExterna;

	@Transient
	private String temOficioPendencia;

	@Transient
	private String temCarInscritoEtapas;

	/**
	 * Retorna o valor do pkProcesso.
	 * 
	 * @return Integer
	 */
	public Integer getPkProcesso() {
		return this.pkProcesso;
	}

	/**
	 * Define o valor do atributo pkProcesso.
	 * 
	 * @param pkProcesso
	 *            Integer
	 */
	public void setPkProcesso( Integer pkProcesso ) {
		this.pkProcesso = pkProcesso;
	}

	/**
	 * Retorna o valor do numero.
	 * 
	 * @return String
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 * Define o valor do atributo numero.
	 * 
	 * @param numero
	 *            String
	 */
	public void setNumero( String numero ) {
		this.numero = numero;
	}

	/**
	 * Define o valor do atributo/objeto empreendimento.
	 * 
	 * @param empreendimento
	 *            Empreendimento
	 */
	public void setEmpreendimento( Empreendimento empreendimento ) {
		this.empreendimento = empreendimento;
	}

	/**
	 * Retorna o valor do objeto empreendimento.
	 * 
	 * @return Empreendimento
	 */
	@XmlTransient
	public Empreendimento getEmpreendimento() {
		return this.empreendimento;
	}

	/**
	 * Define o valor do atributo/objeto caminho.
	 * 
	 * @param caminho
	 *            Caminho
	 */
	public void setCaminho( Caminho caminho ) {
		this.caminho = caminho;
	}

	/**
	 * Retorna o valor do objeto caminho.
	 * 
	 * @return Caminho
	 */
	@XmlTransient
	public Caminho getCaminho() {
		return this.caminho;
	}

	/**
	 * Define o valor do atributo/objeto tipoProcesso.
	 * 
	 * @param tipoProcesso
	 *            TipoProcesso
	 */
	public void setTipoProcesso( TipoProcesso tipoProcesso ) {
		this.tipoProcesso = tipoProcesso;
	}

	/**
	 * Retorna o valor do objeto tipoProcesso.
	 * 
	 * @return TipoProcesso
	 */
	public TipoProcesso getTipoProcesso() {
		return this.tipoProcesso;
	}

	/**
	 * Define o valor do atributo/objeto pessoa.
	 * 
	 * @param pessoa
	 *            Pessoa
	 */
	public void setPessoa( Pessoa pessoa ) {
		this.pessoa = pessoa;
	}

	/**
	 * Retorna o valor do objeto pessoa.
	 * 
	 * @return Pessoa
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}

	/**
	 * Retorna o valor do spi
	 * 
	 * @return String
	 */
	public String getSpi() {
		return spi;
	}

	/**
	 * Define o valor do spi
	 * 
	 * @param spi
	 *            String
	 */
	public void setSpi( String spi ) {
		this.spi = spi;
	}

	/**
	 * Retorna o valor da dataFormacao
	 * 
	 * @return Date
	 */
	public Date getDataFormacao() {
		return dataFormacao;
	}

	public PendenciaProcesso getPendenciaProcesso() {
		return pendenciaProcesso;
	}

	public void setPendenciaProcesso(PendenciaProcesso pendenciaProcesso) {
		this.pendenciaProcesso = pendenciaProcesso;
	}

	/**
	 * Define o valor da dataFormacao
	 * 
	 * @param dataFormacao
	 *            Date
	 */
	public void setDataFormacao( Date dataFormacao ) {
		this.dataFormacao = dataFormacao;
	}

	public void setStatusProcesso( StatusProcesso statusProcesso ) {
		this.statusProcesso = statusProcesso;
	}

	public StatusProcesso getStatusProcesso() {
		return statusProcesso;
	}

	public StatusPagamento getStatusPagamento() {
		return statusPagamento;
	}

	public void setStatusPagamento(StatusPagamento statusPagamento) {
		this.statusPagamento = statusPagamento;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkProcesso = [" + this.pkProcesso + "], numero = [" + this.numero + "], spi = [" + this.spi
				+ "], dataFormacao = [" + this.dataFormacao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Processo> findAll() {
		String order[] = { "numero" };
		return QueryUtil.<Processo> findAll( Processo.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<Processo> findAll( Filter filter ) {
		return new PageIterator<Processo>( Processo.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Processo
	 */
	public static Processo findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Processo.class, pk );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param filter
	 *            Filter Identificador do objeto.
	 * @return Processo
	 */
	public static Processo findByPrimaryKey( Filter filter ) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		if ( parametros != null && parametros.get( "pkProcesso" ) != null ) {
			Integer pk = (Integer) parametros.get( "pkProcesso" ).getValue();
			return QueryUtil.find( Processo.class, pk );
		} else {
			Log.error( "[PROCESSO] Chave primária do Processo esperado." );
			return null;
		}
	}

	/**
	 * Método para recuperar o processo pelo número do processo
	 * 
	 * @param numero
	 * @return
	 */
	public static Processo findByNumero( String numero ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "numero", numero );
		return QueryUtil.getSingleResultFromNamedQuery( "Processo.findByNumero", map );
	}

	/**
	 * Método para recuperar uma lista de processos ATIVOS, pelo número do processo, spi, data de formação e
	 * emissão,
	 * empreendimento e tipo de processo. Ordenado pela data de formação
	 * 
	 * @param numero
	 * @return
	 */
	public static List<Processo> findByNumeroSpiDataNomeEmpreendimentoTipoProcessoOr( String txtSearch ) {
		Map<String, Object> map = new HashMap<String, Object>();
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat( "dd/MM/yyyy HH:mm:ss" );
		map.put( "numero", txtSearch );
		map.put( "spi", txtSearch );
		map.put( "nomeEmpreendimento", txtSearch + "%" );
		try {
			Date dataInicial = simpleDateFormat.parse( txtSearch + " 00:00:00" );
			Date dataFinal = simpleDateFormat.parse( txtSearch + " 23:59:59" );
			map.put( "dataInicial", dataInicial );
			map.put( "dataFinal", dataFinal );
		} catch ( Exception e ) {
			map.put( "dataInicial", null );
			map.put( "dataFinal", null );
		}
		map.put( "nomeTipoProcesso", txtSearch + "%" );
		map.put( "statusProcesso", Processo.StatusProcesso.Ativo );
		return QueryUtil.getResultListFromNamedQuery( "Processo.findByNumeroSpiDataNomeEmpreendimentoTipoProcessoOr", map );
	}
	
	public static List<Processo> findByEmpreendimento(Empreendimento empreendimento){
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put("pkEmpreendimento", empreendimento.getPkEmpreendimento());
		
		return QueryUtil.getResultListFromNamedQuery("Processo.findByEmpreendimento", map);
	}

	public static List<Processo> findAllPreProcessos(Etapa etapa){
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put("pkEtapa",1);

		return QueryUtil.getResultListFromNamedQuery("Processo.findAllPreProcessos", map);
	}

	public boolean isRespondida() {
		return PendenciaProcesso.temPendencia(getPkProcesso(), SituacaoOficioPendencia.RESPONDIDO);
	}

	public void setRespondida(boolean respondida) {
		this.respondida = respondida;
	}

	public boolean isAberta() {
		return PendenciaProcesso.temPendencia(getPkProcesso(), 0);
	}

	public void setAberta(boolean aberta) {
		this.aberta = aberta;
	}

	public static BlocoDetalhamento findNomeBlocoDetalhamentoByIdProcesso(Integer pkProcesso){
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put("pkProcesso", pkProcesso);
		return QueryUtil.getSingleResultFromNamedQuery("findNomeBlocoDetalhamentoByIdProcesso",map);

	}

	public boolean getTemLicencaAssinada() {
		return temLicencaAssinada = AssinaturaDigitalLicenca.temLicencaAssinada(this.pkProcesso);
	}

	public void setTemLicencaAssinada(boolean temLicencaAssinada) {
		this.temLicencaAssinada = temLicencaAssinada;
	}

	public boolean getTemLicencaAssinadaVisaoExterna() {
		return temLicencaAssinadaVisaoExterna = AssinaturaDigitalLicenca.temLicencaAssinadaVisaoExterna(this.pkProcesso);
	}

	public void setTemLicencaAssinadaVisaoExterna(boolean temLicencaAssinadaVisaoExterna) {
		this.temLicencaAssinadaVisaoExterna = temLicencaAssinadaVisaoExterna;
	}

	public String getTemOficioPendencia() {
		return temOficioPendencia = PendenciaProcesso.temOficioPendenciaAberto(this.pkProcesso);
	}

	public void setTemOficioPendencia(String temOficioPendencia) {
		this.temOficioPendencia = temOficioPendencia;
	}

	public String getTemCarInscritoEtapas() {
		return temCarInscritoEtapas = PendenciaProcesso.temCarInscritoEtapas(this.pkProcesso);
	}

	public void setTemCarInscritoEtapas(String temCarInscritoEtapas) {
		this.temCarInscritoEtapas = temCarInscritoEtapas;
	}
}