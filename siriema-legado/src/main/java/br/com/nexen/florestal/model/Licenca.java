package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.persistence.*;

import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Licenca.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa uma licença ambiental. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Ronaldo Florence
 * @version 1.0
 * @see SituacaoLicenca
 * @see CondicionanteEspecifica
 * @see Processo
 * @see LicencaCondicionanteGeral
 */

@Entity
@Table( name = "f_licenca" )
@NamedQueries( {
		@NamedQuery( name = "findLicencaByfkProcesso", query = "Select l From Licenca l where l.processo.pkProcesso = :fkProcesso" ),
		@NamedQuery( name = "findLicencaByNumeroProcesso", query = "Select l From Licenca l where l.numero = :numeroLicenca and l.processo.pkProcesso = :fkProcesso and l.pkLicenca != :pkLicenca" ),
		@NamedQuery( name = "findMaxNumeroLicencaByAno", query = "Select max(l.numero) From Licenca l where FUNC('YEAR', l.dataRegistro) = :anoAtual" ),
		@NamedQuery( name = "findLicencaByNumeroTipoProcesso", query = "Select l From Licenca l where l.numero = :numero and l.processo.tipoProcesso.pkTipoProcesso = :pkTipoProcesso" ),
		@NamedQuery( name = "Licenca.findAllByProcesso", query = "Select l From Licenca l where l.processo.pkProcesso= :pkprocesso and l.situacao= :situacao" ),
		@NamedQuery( name = "Licenca.findAllByProcessoByPK", query = "Select l From Licenca l where l.processo.pkProcesso= :pkprocesso Order By l.pkLicenca desc" ),
		@NamedQuery( name = "findLicencaByCodigoSeguranca", query = "Select l From Licenca l Where l.codigoSeguranca = :codigoSeguranca " ) } )
public class Licenca {

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkLicenca;

	/**
	 * Número da licença..
	 */
	private Integer numero;

	/**
	 * Data de expedição da licença..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataExpedicao;

	/**
	 * Data de registro da licença.
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataRegistro;

	/**
	 * Relatório modelo da liceça
	 */
	@ManyToOne( targetEntity = Report.class )
	@JoinColumn( name = "fkrelatorio" )
	private Report relatorio;

	@OneToMany(mappedBy = "licenca", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<AssinaturaDigitalLicenca> assinaturaDigitalLicencas = new ArrayList<AssinaturaDigitalLicenca>();

	/**
	 * Situação da licença.
	 */
	private Situacao situacao;

	public static enum Situacao {
		Emitida, Suspensa, Cancelada, Gerada, Rascunho
	};

	/**
	 * Data de validade da licença.
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataValidade;

	/**
	 * Quantidade de anos válidos da licença.
	 */
	private Integer anoValidade;

	/**
	 * Se o processo possui Unidade de Conservação Estadua.
	 */
	private Integer unidadeEstadual;

	/**
	 * Número do processo no SPI.
	 */
	@Column( length = 80 )
	private String spi;

	/**
	 * .
	 */
	@Lob
	private String observacoes;
	
	/**
	 * .
	 */
	@Lob
	private String motivoCancelamento;


	@Lob
	private String motivoSuspensao;

	/**
	 * Número do processo..
	 */
	@Column( length = 80 )
	private String numeroProcesso;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class)
	@JoinColumn( name = "fkprocesso" )
	private Processo processo;
	
	@Column(insertable = false, updatable = false)
	private String numeracaoAnual;

	public Licenca() {

	}

	/**
	 * Código de Segurança de Impressão da Licença.
	 */
	private String codigoSeguranca;

	/**
	 * Retorna o valor do pkLicenca.
	 * 
	 * @return Integer
	 */
	public Integer getPkLicenca() {
		return this.pkLicenca;
	}

	/**
	 * Define o valor do atributo pkLicenca.
	 * 
	 * @param pkLicenca
	 *            Integer
	 */
	public void setPkLicenca( Integer pkLicenca ) {
		this.pkLicenca = pkLicenca;
	}

	/**
	 * Retorna o valor do numero.
	 * 
	 * @return Integer
	 */
	public Integer getNumero() {
		return this.numero;
	}

	/**
	 * Define o valor do atributo numero.
	 * 
	 * @param numero
	 *            Integer
	 */
	public void setNumero( Integer numero ) {
		this.numero = numero;
	}

	/**
	 * Retorna o valor do dataExpedicao.
	 * 
	 * @return Date
	 */
	public Date getDataExpedicao() {
		return this.dataExpedicao;
	}

	/**
	 * Define o valor do atributo dataExpedicao.
	 * 
	 * @param dataExpedicao
	 *            Date
	 */
	public void setDataExpedicao( Date dataExpedicao ) {
		this.dataExpedicao = dataExpedicao;
	}

	/**
	 * Retorna o valor do dataRegistro.
	 * 
	 * @return Date
	 */
	public Date getDataRegistro() {
		return this.dataRegistro;
	}

	/**
	 * Define o valor do atributo dataRegistro.
	 * 
	 * @param dataRegistro
	 *            Date
	 */
	public void setDataRegistro( Date dataRegistro ) {
		this.dataRegistro = dataRegistro;
	}

	/**
	 * Retorna o valor do situacao.
	 * 
	 * @return SituacaoLicenca
	 */
	public Situacao getSituacao() {
		return this.situacao;
	}

	/**
	 * Define o valor do atributo situacao.
	 * 
	 * @param situacao
	 *            SituacaoLicenca
	 */
	public void setSituacao( Situacao situacao ) {
		this.situacao = situacao;
	}

	/**
	 * Retorna o valor do dataValidade.
	 * 
	 * @return Date
	 */
	public Date getDataValidade() {
		return this.dataValidade;
	}

	/**
	 * Define o valor do atributo dataValidade.
	 * 
	 * @param dataValidade
	 *            Date
	 */
	public void setDataValidade( Date dataValidade ) {
		this.dataValidade = dataValidade;
	}

	/**
	 * Retorna o valor do anoValidade.
	 * 
	 * @return Integer
	 */
	public Integer getAnoValidade() {
		return this.anoValidade;
	}

	/**
	 * Define o valor do atributo anoValidade.
	 * 
	 * @param anoValidade
	 *            Integer
	 */
	public void setAnoValidade( Integer anoValidade ) {
		this.anoValidade = anoValidade;
	}

	/**
	 * Retorna o valor do unidadeEstadual.
	 * 
	 * @return Integer
	 */
	public Integer getUnidadeEstadual() {
		return this.unidadeEstadual;
	}

	/**
	 * Define o valor do atributo unidadeEstadual.
	 * 
	 * @param unidadeEstadual
	 *            Integer
	 */
	public void setUnidadeEstadual( Integer unidadeEstadual ) {
		this.unidadeEstadual = unidadeEstadual;
	}

	/**
	 * Retorna o valor do spi.
	 * 
	 * @return String
	 */
	public String getSpi() {
		return this.spi;
	}

	/**
	 * Define o valor do atributo spi.
	 * 
	 * @param spi
	 *            String
	 */
	public void setSpi( String spi ) {
		this.spi = spi;
	}

	/**
	 * Retorna o valor do observacoes.
	 * 
	 * @return String
	 */
	public String getObservacoes() {
		return this.observacoes;
	}

	/**
	 * Define o valor do atributo observacoes.
	 * 
	 * @param observacoes
	 *            String
	 */
	public void setObservacoes( String observacoes ) {
		this.observacoes = observacoes;
	}

	/**
	 * Retorna o valor do numeroProcesso.
	 * 
	 * @return String
	 */
	public String getNumeroProcesso() {
		return this.numeroProcesso;
	}

	/**
	 * Define o valor do atributo numeroProcesso.
	 * 
	 * @param numeroProcesso
	 *            String
	 */
	public void setNumeroProcesso( String numeroProcesso ) {
		this.numeroProcesso = numeroProcesso;
	}

	/**
	 * Define o valor do atributo/objeto processo.
	 * 
	 * @param processo
	 *            Processo
	 */
	public void setProcesso( Processo processo ) {
		this.processo = processo;
	}

	/**
	 * Retorna o valor do objeto processo.
	 * 
	 * @return Processo
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	public String getNumeracaoAnual() {
		return numeracaoAnual;
	}

	public void setRelatorio( Report relatorio ) {
		this.relatorio = relatorio;
	}

	public Report getRelatorio() {
		return relatorio;
	}

	/**
	 * Retorna o valor do codigoSeguranca.
	 * 
	 * @return String
	 */
	public String getCodigoSeguranca() {
		return this.codigoSeguranca;
	}

	/**
	 * Define o valor do atributo codigoSeguranca.
	 * 
	 * @param codigoSeguranca
	 *            String
	 */
	public void setCodigoSeguranca( String codigoSeguranca ) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public String getMotivoCancelamento() {
		return motivoCancelamento;
	}

	public void setMotivoCancelamento(String motivoCancelamento) {
		this.motivoCancelamento = motivoCancelamento;
	}

	public String getMotivoSuspensao() {
		return motivoSuspensao;
	}

	public void setMotivoSuspensao(String motivoSuspensao) {
		this.motivoSuspensao = motivoSuspensao;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkLicenca = [" + this.pkLicenca + "], numero = [" + this.numero + "], dataExpedicao = ["
				+ this.dataExpedicao + "], dataRegistro = [" + this.dataRegistro + "], situacao = ["
				+ this.situacao + "], dataValidade = [" + this.dataValidade + "], anoValidade = ["
				+ this.anoValidade + "], unidadeEstadual = [" + this.unidadeEstadual + "], spi = ["
				+ this.spi + "], observacoes = [" + this.observacoes + "], numeroProcesso = ["
				+ this.numeroProcesso + "], codigoSeguranca = [" + this.codigoSeguranca + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Licenca> findAll() {
		String order[] = { "numero" };
		return QueryUtil.findAll( Licenca.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<Licenca> findAll( Filter filter ) {
		return new PageIterator<Licenca>( Licenca.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Licenca
	 */
	public static Licenca findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Licenca.class, pk );
	}

	public static Licenca findByPrimaryKey( Integer pk, EntityManager em ) {
		return QueryUtil.find( Licenca.class, pk, em );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Licenca
	 */
	public static Licenca findLicencaByNumeroProcesso( Integer pkProcesso, Integer numero, Integer pkLicenca ) {

		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put( "numeroLicenca", numero );
		parametros.put( "fkProcesso", pkProcesso );
		parametros.put( "pkLicenca", pkLicenca );

		return QueryUtil.<Licenca> getSingleResultFromNamedQuery( "findLicencaByNumeroProcesso", parametros );
	}

	/**
	 * Retorna o último número da licenca para o ano atual
	 * 
	 * @return Integer com o último número da licença
	 */
	public static Integer findMaxNumeroLicencaByAno() {

		Map<String, Object> parametros = new HashMap<String, Object>();
		Calendar calendar = Calendar.getInstance();
		calendar.setTime( new Date() );
		parametros.put( "anoAtual", calendar.get( Calendar.YEAR ) );
		return QueryUtil.<Integer> getSingleResultFromNamedQuery( "findMaxNumeroLicencaByAno", parametros );
	}

	/**
	 * Método para recuperar Licenca pelo numero da licença
	 * 
	 * @param numero
	 * @return Licenca
	 */
	public static Licenca findLicencaByNumero( Integer numero, Integer pkTipoProcesso ) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put( "numero", numero );
		parametros.put( "pkTipoProcesso", pkTipoProcesso );
		return QueryUtil.<Licenca> getSingleResultFromNamedQuery( "findLicencaByNumeroTipoProcesso", parametros );
	}

	public static Licenca findLicencaByCodigoSeguranca( String codigoSeguranca ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "codigoSeguranca", codigoSeguranca );

		return QueryUtil.getSingleResultFromNamedQuery( "findLicencaByCodigoSeguranca", map );
	}

	public static List<Licenca> findAllByProcesso( Processo processo ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkprocesso", processo.getPkProcesso() );
		map.put("situacao", Situacao.Emitida);
		return QueryUtil.getResultListFromNamedQuery( "Licenca.findAllByProcesso", map );
	}
	
	public static List<Licenca> findAllByProcessoByPK( Processo processo ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkprocesso", processo.getPkProcesso() );
		return QueryUtil.getResultListFromNamedQuery( "Licenca.findAllByProcessoByPK", map );
	}

	public String getDataExpedicaoFormatado() {
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		return this.dataExpedicao != null ? df.format(this.dataExpedicao) : null;
	}

	public String getDataValidadeFormatado() {
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		return this.dataValidade != null ? df.format(this.dataValidade) : null;
	}

	public List<AssinaturaDigitalLicenca> getAssinaturaDigitalLicencas() {
		return assinaturaDigitalLicencas;
	}

	public void setAssinaturaDigitalLicencas(List<AssinaturaDigitalLicenca> assinaturaDigitalLicencas) {
		this.assinaturaDigitalLicencas = assinaturaDigitalLicencas;
	}
}