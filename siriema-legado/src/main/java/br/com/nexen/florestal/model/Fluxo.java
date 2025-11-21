package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Fluxo.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um fluxo .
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
 * @see TipoProcesso
 * @see Etapa
 */

@Entity
@Table( name = "f_Fluxo" )
@NamedQueries( {
		@NamedQuery( name = "Fluxo.getTransicoes", query = "Select t From Transicao t "
				+ " Where t.proximaEtapa.pkEtapa in :fkProximaEtapa "
				+ " And t.etapaAnterior.pkEtapa in :fkEtapaAnterior " ),
		@NamedQuery( name = "Fluxo.getEtapas", query = "Select e From Etapa e "
				+ " Where e.fluxo.pkFluxo = :fkFluxo" + " And e.ativo = :ativo" + " Order By e.nome " ),
		@NamedQuery( name = "Fluxo.getEtapaInicial", query = "Select e From Etapa e"
				+ " Where e.fluxo.pkFluxo = :fkFluxo" + " And e.ativo = :ativo" + " And e.tipo = :tipo" ), } )
public class Fluxo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -9222528098404344011L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkFluxo;

	/**
	 * Nome do Class..
	 */
	private String nome;

	/**
	 * Valido..
	 */
	private Integer valido;

	/**
	 * Caminhdo do ícone..
	 */
	private String icone;

	/**
	 * Ativo..
	 */
	private Integer ativo;

	/**
	 * DEscrição do fluxo..
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricao;

	/**
	 * .
	 */
	public static final int SIM = 1;

	public static final int NAO = 0;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoProcesso.class )
	@JoinColumn( name = "fkTipoProcesso" )
	private TipoProcesso tipoProcesso;

	/**
	 * Retorna o valor do pkFluxo.
	 * 
	 * @return Integer
	 */
	public Integer getPkFluxo() {
		return this.pkFluxo;
	}

	/**
	 * Define o valor do atributo pkFluxo.
	 * 
	 * @param pkFluxo
	 *            Integer
	 */
	public void setPkFluxo( Integer pkFluxo ) {
		this.pkFluxo = pkFluxo;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setNome( String nome ) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do valido.
	 * 
	 * @return Integer
	 */
	public Integer getValido() {
		return this.valido;
	}

	/**
	 * Define o valor do atributo valido.
	 * 
	 * @param valido
	 *            Integer
	 */
	public void setValido( Integer valido ) {
		this.valido = valido;
	}

	/**
	 * Retorna o valor do icone.
	 * 
	 * @return String
	 */
	public String getIcone() {
		return this.icone;
	}

	/**
	 * Define o valor do atributo icone.
	 * 
	 * @param icone
	 *            String
	 */
	public void setIcone( String icone ) {
		this.icone = icone;
	}

	/**
	 * Retorna o valor do ativo.
	 * 
	 * @return Integer
	 */
	public Integer getAtivo() {
		return this.ativo;
	}

	/**
	 * Define o valor do atributo ativo.
	 * 
	 * @param ativo
	 *            Integer
	 */
	public void setAtivo( Integer ativo ) {
		this.ativo = ativo;
	}

	/**
	 * Retorna o valor do descricao.
	 * 
	 * @return String
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * Define o valor do atributo descricao.
	 * 
	 * @param descricao
	 *            String
	 */
	public void setDescricao( String descricao ) {
		this.descricao = descricao;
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
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkFluxo = [" + this.pkFluxo + "], nome = [" + this.nome + "], valido = [" + this.valido
				+ "], icone = [" + this.icone + "], ativo = [" + this.ativo + "], descricao = ["
				+ this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Fluxo> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll( Fluxo.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Fluxo> findAll( Filter filter ) {
		return new PageIterator<Fluxo>( Fluxo.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Fluxo
	 */
	public static Fluxo findByPrimaryKey( Integer pk ) {
		return (Fluxo) QueryUtil.find( Fluxo.class, pk );
	}

	public String getFlashString() {
		Iterator<Etapa> iEtapas = getEtapas();
		Iterator<Transicao> iTransicao = getTransicoes();
		int contador = 0;
		String strFlash = new String( "" );
		while ( iEtapas.hasNext() ) {
			Etapa etapa = iEtapas.next();
			contador = contador + 1;
			String temp = "statusNome" + contador + "=" + etapa.getNome();
			if ( etapa.getTipo().intValue() == Etapa.PRE_PROCESSO ) {
				temp = temp + " (Pré-Processo) ";
			} else if ( etapa.getTipo().intValue() == Etapa.UNIDADE_CONSERVACAO ) {
				temp = temp + " (Unidade de Conservação) ";
			} else if ( etapa.getTipo().intValue() == Etapa.VISTORIA ) {
				temp = temp + " (Vistoria) ";
			} else if ( etapa.getTipo().intValue() == Etapa.ARQUIVO_DEFERIDO ) {
				temp = temp + " (Arquivamento Deferido) ";
			} else if ( etapa.getTipo().intValue() == Etapa.ARQUIVO_INDEFERIDO ) {
				temp = temp + " (Arquivamento Indeferido) ";
			} else if ( etapa.getTipo().intValue() == Etapa.TRANSICAO ) {
				temp = temp + " (Transição) ";
			} else if ( etapa.getTipo().intValue() == Etapa.UNICA ) {
				temp = temp + " (Única) ";
			}
			temp =
					temp + "&statusId" + contador + "=" + etapa.getPkEtapa() + "&posicao" + contador + "="
							+ etapa.getPosXPosY() + "&";
			strFlash = strFlash + temp;
		}
		if ( iTransicao != null && iTransicao.hasNext() ) {
			strFlash = strFlash + "ligacoes=";
			while ( iTransicao.hasNext() ) {
				Transicao transicao = iTransicao.next();
				strFlash =
						strFlash + transicao.getEtapaAnterior().getPkEtapa() + ","
								+ transicao.getProximaEtapa().getPkEtapa() + ";";
			}
			strFlash = strFlash.substring( 0, strFlash.length() - 1 ) + "&";
		}
		strFlash = strFlash + "tipoChamadoId=" + this.pkFluxo + "&totalStatus=" + contador + "&leu=ok";
		return strFlash;
	}

	public Iterator<Etapa> getEtapas() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "fkFluxo", pkFluxo );
		criteria.put( "ativo", Etapa.SIM );
		return QueryUtil.<Etapa> getResultListFromNamedQuery( "Fluxo.getEtapas", criteria ).listIterator();

	}

	public Iterator<Transicao> getTransicoes() {

		List<Integer> pks = new ArrayList<Integer>();
		Iterator<Etapa> iEtapas = this.getEtapas();
		if ( iEtapas.hasNext() ) {
			while ( iEtapas.hasNext() ) {
				Etapa etapa = (Etapa) iEtapas.next();
				pks.add( etapa.getPkEtapa() );
			}
			Map<String, Object> map = new HashMap<String, Object>();
			map.put( "fkProximaEtapa", pks );
			map.put( "fkEtapaAnterior", pks );
			List<Transicao> result = QueryUtil.getResultListFromNamedQuery( "Fluxo.getTransicoes", map );
			return result.listIterator();
		}
		return null;
	}

	public Etapa getEtapaInicial() {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "fkFluxo", this.pkFluxo );
		criteria.put( "ativo", Etapa.SIM );
		criteria.put( "tipo", Etapa.PRE_PROCESSO );
		return QueryUtil.getSingleResultFromNamedQuery( "Fluxo.getEtapaInicial", criteria );
	}

}
