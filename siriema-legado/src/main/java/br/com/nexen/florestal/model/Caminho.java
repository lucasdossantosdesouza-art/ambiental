package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Caminho.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa o caminho seguido pelo processo .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia, Daniel Pires Martins
 * @version 1.0
 * 
 * @see Pessoa
 * @see Processo
 * @see Etapa
 */

@Entity
@Table( name = "f_Caminho" )
@NamedQueries( {
		@NamedQuery( name = "Caminho.getCaminhosByProcesso", query = "Select c From Caminho c Where c.processo.pkProcesso = :fkProcesso" ),
		@NamedQuery( name = "Caminho.findByProcessoUsuario", query = "Select c from Caminho c Where c.processo.pkProcesso = :pkProcesso and c.tecnico.pkPessoa = :pkTecnico and c.dataSaida is null and c.statusEncaminhamento = :statusEncaminhamento" ),
		@NamedQuery( name = "Caminho.findByProcessoEncaminhamentoPendente", query = "Select c from Caminho c Where c.processo.pkProcesso = :pkProcesso and c.dataSaida is null and c.statusEncaminhamento = :statusEncaminhamento" ),
		@NamedQuery( name = "Caminho.findByProcessoCentroInformacao", query = "Select c from Caminho c Where c.processo.pkProcesso = :pkProcesso and c.centroInformacao.pkCentroInformacao = :pkCentroInformacao and c.tecnico is null and c.dataSaida is null and c.statusEncaminhamento = :statusEncaminhamento" ) } )
public class Caminho implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6599895652381999117L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkCaminho;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Caminho.class )
	@JoinColumn( name = "fkCaminhoAnterior" )
	private Caminho caminhoAnterior;

	/**
	 * Comentário do caminho..
	 */
	private String comentario;

	/**
	 * Host do caminho..
	 */
	private String host;

	/**
	 * Data de entrada na etapa..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataEntrada;

	/**
	 * Data de saída da etapa..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataSaida;

	/**
	 * Data de retenção..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataRetencao;

	/**
	 * Publico - Define a Visualidade do Caminho 0 - Não (Não Visualizar o
	 * Caminho) 1 - Sim (Visualizar o Caminho)
	 */
	private Integer publico;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = PessoaFisica.class )
	@JoinColumn( name = "fktecnico" )
	private PessoaFisica tecnico;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkProcesso" )
	private Processo processo;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Etapa.class )
	@JoinColumn( name = "fkEtapa" )
	private Etapa etapa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = CentroInformacao.class )
	@JoinColumn( name = "fkCentroInformacao" )
	private CentroInformacao centroInformacao;

	/**
	 * Status do Caminho (Encaminhamento de Processo)
	 */
	@Enumerated( EnumType.ORDINAL )
	private StatusEncaminhamento statusEncaminhamento = StatusEncaminhamento.PENDENTE;

	/**
	 * ENUM do Status do Caminho (Encaminhamento de Processo)
	 * Para permitir a Utilização de um 'ACEITE' para o Recebimento de um Processo Encaminhado
	 * 0 = Aceito, 1 = Pendente, 2 = Recusado e 3 = Cancelado
	 */
	public enum StatusEncaminhamento {
		ACEITO( "Aceito" ), PENDENTE( "Pendente" ), RECUSADO( "Recusado" ), CANCELADO( "Cancelado" );

		private final String nome;

		private StatusEncaminhamento( String nome ) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	};

	/**
	 * Parecer/Comentário de Recusa de um Encaminhamento que não foi Aceito.
	 */
	private String parecerRecusa;

	/**
	 * Retorna o valor do pkCaminho.
	 * 
	 * @return Integer
	 */
	public Integer getPkCaminho() {
		return this.pkCaminho;
	}

	/**
	 * Define o valor do atributo pkCaminho.
	 * 
	 * @param pkCaminho
	 *            Integer
	 */
	public void setPkCaminho( Integer pkCaminho ) {
		this.pkCaminho = pkCaminho;
	}

	/**
	 * @return the caminhoAnterior
	 */
	public Caminho getCaminhoAnterior() {
		return caminhoAnterior;
	}

	/**
	 * @param caminhoAnterior
	 *            the caminhoAnterior to set
	 */
	public void setCaminhoAnterior( Caminho caminhoAnterior ) {
		this.caminhoAnterior = caminhoAnterior;
	}

	/**
	 * Retorna o valor do comentario.
	 * 
	 * @return String
	 */
	public String getComentario() {
		return this.comentario;
	}

	/**
	 * Define o valor do atributo comentario.
	 * 
	 * @param comentario
	 *            String
	 */
	public void setComentario( String comentario ) {
		this.comentario = comentario;
	}

	/**
	 * Retorna o valor do host.
	 * 
	 * @return String
	 */
	public String getHost() {
		return this.host;
	}

	/**
	 * Define o valor do atributo host.
	 * 
	 * @param host
	 *            String
	 */
	public void setHost( String host ) {
		this.host = host;
	}

	/**
	 * Retorna o valor do dataEntrada.
	 * 
	 * @return String
	 */
	public Date getDataEntrada() {
		return this.dataEntrada;
	}

	/**
	 * Define o valor do atributo dataEntrada.
	 * 
	 * @param dataEntrada
	 *            String
	 */
	public void setDataEntrada( Date dataEntrada ) {
		this.dataEntrada = dataEntrada;
	}

	/**
	 * Retorna o valor do dataSaida.
	 * 
	 * @return String
	 */
	public Date getDataSaida() {
		return this.dataSaida;
	}

	/**
	 * Define o valor do atributo dataSaida.
	 * 
	 * @param dataSaida
	 *            String
	 */
	public void setDataSaida( Date dataSaida ) {
		this.dataSaida = dataSaida;
	}

	/**
	 * Retorna o valor do dataRetencao.
	 * 
	 * @return String
	 */
	public Date getDataRetencao() {
		return this.dataRetencao;
	}

	/**
	 * Define o valor do atributo dataRetencao.
	 * 
	 * @param dataRetencao
	 *            String
	 */
	public void setDataRetencao( Date dataRetencao ) {
		this.dataRetencao = dataRetencao;
	}

	/**
	 * Retorna o valor de Publico.
	 * 
	 * @return Integer
	 */
	public Integer getPublico() {
		return this.publico;
	}

	/**
	 * Define o valor do atributo Publico.
	 * 
	 * @param Integer
	 */
	public void setPublico( Integer publico ) {
		this.publico = publico;
	}

	/**
	 * @return the tecnico
	 */
	public PessoaFisica getTecnico() {
		return tecnico;
	}

	/**
	 * @param tecnico the tecnico to set
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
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

	/**
	 * Define o valor do atributo/objeto etapa.
	 * 
	 * @param etapa
	 *            Etapa
	 */
	public void setEtapa( Etapa etapa ) {
		this.etapa = etapa;
	}

	/**
	 * Retorna o valor do objeto etapa.
	 * 
	 * @return Etapa
	 */
	public Etapa getEtapa() {
		return this.etapa;
	}

	/**
	 * Define o valor do atributo/objeto centroInformacao.
	 * 
	 * @param centroInformacao
	 *            CentroInformacao
	 */
	public void setCentroInformacao( CentroInformacao centroInformacao ) {
		this.centroInformacao = centroInformacao;
	}

	/**
	 * Retorna o valor do objeto centroInformacao.
	 * 
	 * @return CentroInformacao
	 */
	public CentroInformacao getCentroInformacao() {
		return this.centroInformacao;
	}

	/**
	 * Define o valor do atributo/objeto StatusEncaminhamento.
	 * 
	 * @param statusEncaminhamento
	 *            StatusEncaminhamento
	 */
	public void setStatusEncaminhamento( StatusEncaminhamento statusEncaminhamento ) {
		this.statusEncaminhamento = statusEncaminhamento;
	}

	public StatusEncaminhamento getStatusEncaminhamento() {
		return statusEncaminhamento;
	}

	/**
	 * Retorna o valor do parecerRecusa.
	 * 
	 * @return String
	 */
	public String getParecerRecusa() {
		return this.parecerRecusa;
	}

	/**
	 * Define o valor do atributo parecerRecusa.
	 * 
	 * @param parecerRecusa
	 *            String
	 */
	public void setParecerRecusa( String parecerRecusa ) {
		this.parecerRecusa = parecerRecusa;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkCaminho = [" + this.pkCaminho + "], comentario = [" + this.comentario + "], host = ["
				+ this.host + "], dataEntrada = [" + this.dataEntrada + "], dataSaida = [" + this.dataSaida
				+ "], dataRetencao = [" + this.dataRetencao + "], publico = [" + this.publico
				+ "], parecerRecusa = [" + this.parecerRecusa + "], statusEncaminhamento = ["
				+ this.statusEncaminhamento + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Caminho> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll( Caminho.class, order ).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Caminho
	 */
	public static Caminho findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Caminho.class, pk );
	}

	public static PageIterator<Caminho> findAll( Filter filter ) {
		return new PageIterator<Caminho>( Caminho.class, filter );
	}

	/**
	 * Método para recuperar os caminhpos pelo processo
	 * 
	 * @param pkProcesso
	 * @return
	 */
	public static List<Caminho> getCaminhosByProcesso( Integer pkProcesso ) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "fkProcesso", pkProcesso );
		return QueryUtil.getResultListFromNamedQuery( "Caminho.getCaminhosByProcesso", criteria );
	}

	/**
	 * Método para recuperar o caminho através do processo e técnico responsável
	 * 
	 * @param pkProcesso
	 * @param pkUsuario
	 * @param statusEncaminhamento
	 * @return
	 */
	public static Caminho findByProcessoUsuario( Integer pkProcesso, Integer pkTecnico, StatusEncaminhamento statusEncaminhamento ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkProcesso", pkProcesso );
		map.put( "pkTecnico", pkTecnico );
		map.put( "statusEncaminhamento", statusEncaminhamento );
		return QueryUtil.getSingleResultFromNamedQuery( "Caminho.findByProcessoUsuario", map );
	}

	/**
	 * Método para recuperar o caminho através do processo e do centro de informacao
	 * 
	 * @param pkProcesso
	 * @param pkCentroInformacao
	 * @param statusEncaminhamento
	 * @return Caminho
	 */
	public static Caminho findByProcessoCentroInformacao( Integer pkProcesso, Integer pkCentroInformacao, StatusEncaminhamento statusEncaminhamento ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkProcesso", pkProcesso );
		map.put( "pkCentroInformacao", pkCentroInformacao );
		map.put( "statusEncaminhamento", statusEncaminhamento );
		return QueryUtil.getSingleResultFromNamedQuery( "Caminho.findByProcessoCentroInformacao", map );
	}

	/**
	 * Método para recuperar o caminho através do processo
	 * verificando se um Encaminhamento está Pendente de Aceitação (statusEncaminhamento = 1 Pendente)
	 * (statusEncaminhamento=1)
	 * 
	 * @param pkProcesso
	 * @param statusEncaminhamento
	 * @return Caminho
	 */
	public static Caminho findByProcessoEncaminhamentoPendente( Integer pkProcesso, StatusEncaminhamento statusEncaminhamento ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkProcesso", pkProcesso );
		map.put( "statusEncaminhamento", statusEncaminhamento );
		return QueryUtil.getSingleResultFromNamedQuery( "Caminho.findByProcessoEncaminhamentoPendente", map );
	}

}
