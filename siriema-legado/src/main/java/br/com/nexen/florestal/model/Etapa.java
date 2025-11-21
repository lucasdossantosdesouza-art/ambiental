package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.nio.channels.SelectableChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Etapa.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma etapa de um fluxo .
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
 * @see Transicao
 * @see EtapaCentroInformacao
 * @see Transicao
 * @see Fluxo
 * @see EtapaEvento
 * @see Caminho
 */
@Entity
@Table(name = "f_Etapa")
@NamedQueries({
		@NamedQuery(name = "Etapa.getParametroEvento", query = "Select e From EtapaEvento e " + " Where e.etapa.pkEtapa = :fkEtapa"),

		@NamedQuery(name = "Etapa.getEtapaCentroInformacao", query = "Select eci From EtapaCentroInformacao eci " + " Where eci.etapa.pkEtapa = :fkEtapa"
				+ " Order By eci.centroInformacao.nome"),

		@NamedQuery(name = "findEtapaByNomeAndFluxoAndAtivo", query = "Select e From Etapa e " + " Where e.nome = :nome " + " and e.fluxo.pkFluxo = :fkFluxo "
				+ " and e.ativo =:ativo "),

		@NamedQuery(name = "findEtapaByNomeAndFluxoAndAtivoTipo", query = "Select e From Etapa e " + " Where e.nome = :nome " + " and e.fluxo.pkFluxo = :fkFluxo "
				+ " and e.ativo = :ativo " + " and e.tipo = :tipo "),

		@NamedQuery(name = "findEtapaByFluxoAndAtivo", query = "Select e From Etapa e " + " Where e.fluxo.pkFluxo = :fkFluxo " + "and e.ativo = :ativo"),

		@NamedQuery(name = "findEtapaByFluxo", query = "Select e From Etapa e " + " Where e.fluxo.pkFluxo = :fkFluxo "),

		@NamedQuery(name = "findEtapaByFkFluxoAndTipoAndAtivo", query = "Select e From Etapa e " + " Where e.fluxo.pkFluxo = :fkFluxo " + " and e.tipo = :tipo "
				+ " and e.ativo = :ativo "),

		@NamedQuery(name = "findEtapaByFkFluxoAndDeferidoOrIndeferidoAndAtivo", query = "Select e From Etapa e " + " Where e.fluxo.pkFluxo = :fkFluxo "
				+ " and e.tipo = :deferido " + " or e.tipo = :indeferido " + " and e.ativo = :ativo "),

		@NamedQuery(name = "findEtapaByFkFluxoAndPosxAndPosy", query = "Select e From Etapa e " + " Where e.fluxo.pkFluxo = :fkFluxo " + " and e.posx = :posX "
				+ " and e.posy = :posY "),

		@NamedQuery(name = "findEtapaByFluxoLicenciamentoAmbiental", query = "Select e From Etapa e Where e.fluxo.pkFluxo in (1,2) order by e.nome "),

		@NamedQuery(name = "Etapa.findProximaEtapaByProcesso", query = "Select t.proximaEtapa from Transicao t Where t.etapaAnterior.pkEtapa = :pkEtapa Order By t.etapaAnterior.nome"),

})
public class Etapa implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3467897644067036666L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEtapa;

	/**
	 * Nome da etapa..
	 */
	private String nome;

	/**
	 * Tipo da etapa..
	 */
	private Integer tipo;

	/**
	 * Prazo máximo em que o processo pode permanecer em uma etapa (em dias)..
	 */
	private Integer prazo;

	/**
	 * Ativo..
	 */
	private Integer ativo;

	/**
	 * Posição de X..
	 */
	private Integer posx;

	/**
	 * Posição de Y..
	 */
	private Integer posy;

	/**
	 * Público..
	 */
	private Integer publico;

	/**
	 * Pessoal..
	 */
	private Integer pessoal;

	/**
	 * Descrição da versão..
	 */
	private Integer versao;

	/**
	 * Descrição da etapa..
	 */
	private String descricao;

	/**
	 * tipo
	 */
	public static final int PRE_PROCESSO = 0;

	/**
	 * tipo
	 */
	public static final int UNIDADE_CONSERVACAO = 1;

	/**
	 * tipo
	 */
	public static final int VISTORIA = 2;

	/**
	 * tipo
	 */
	public static final int ARQUIVO_DEFERIDO = 3;

	/**
	 * tipo
	 */
	public static final int TRANSICAO = 4;

	/**
	 * tipo
	 */
	public static final int ARQUIVO_INDEFERIDO = 5;

	/**
	 * tipo
	 */
	public static final int UNICA = 7;

	/**
	 * tipo
	 */
	public static final int CONCLUIDO = 6;

	public static final int NAO = 0;

	public static final int SIM = 1;

	public static final int ENCAMINHAMENTO_CENTROINFORMACAO = 0;

	public static final int ENCAMINHAMENTO_OBRIGATORIO = 1;

	public static final int ENCAMINHAMENTO_OPCIONAL = 2;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Fluxo.class)
	@JoinColumn(name = "fkFluxo")
	private Fluxo fluxo;

	/**
	 * Retorna o valor do pkEtapa.
	 * 
	 * @return Integer
	 */
	public Integer getPkEtapa() {
		return this.pkEtapa;
	}

	/**
	 * Define o valor do atributo pkEtapa.
	 * 
	 * @param pkEtapa
	 *            Integer
	 */
	public void setPkEtapa(Integer pkEtapa) {
		this.pkEtapa = pkEtapa;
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
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do tipo.
	 * 
	 * @return Integer
	 */
	public Integer getTipo() {
		return this.tipo;
	}

	/**
	 * Define o valor do atributo tipo.
	 * 
	 * @param tipo
	 *            Integer
	 */
	public void setTipo(Integer tipo) {
		this.tipo = tipo;
	}

	/**
	 * Retorna o valor do prazo.
	 * 
	 * @return Integer
	 */
	public Integer getPrazo() {
		return this.prazo;
	}

	/**
	 * Define o valor do atributo prazo.
	 * 
	 * @param prazo
	 *            Integer
	 */
	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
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
	public void setAtivo(Integer ativo) {
		this.ativo = ativo;
	}

	/**
	 * Retorna o valor do posx.
	 * 
	 * @return Integer
	 */
	public Integer getPosx() {
		return this.posx;
	}

	/**
	 * Define o valor do atributo posx.
	 * 
	 * @param posx
	 *            Integer
	 */
	public void setPosx(Integer posx) {
		this.posx = posx;
	}

	/**
	 * Retorna o valor do posy.
	 * 
	 * @return Integer
	 */
	public Integer getPosy() {
		return this.posy;
	}

	/**
	 * Define o valor do atributo posy.
	 * 
	 * @param posy
	 *            Integer
	 */
	public void setPosy(Integer posy) {
		this.posy = posy;
	}

	/**
	 * Retorna o valor do publico.
	 * 
	 * @return Integer
	 */
	public Integer getPublico() {
		return this.publico;
	}

	/**
	 * Define o valor do atributo publico.
	 * 
	 * @param publico
	 *            Integer
	 */
	public void setPublico(Integer publico) {
		this.publico = publico;
	}

	/**
	 * Retorna o valor do pessoal.
	 * 
	 * @return Integer
	 */
	public Integer getPessoal() {
		return this.pessoal;
	}

	/**
	 * Define o valor do atributo pessoal.
	 * 
	 * @param pessoal
	 *            Integer
	 */
	public void setPessoal(Integer pessoal) {
		this.pessoal = pessoal;
	}

	/**
	 * Retorna o valor do versao.
	 * 
	 * @return Integer
	 */
	public Integer getVersao() {
		return this.versao;
	}

	/**
	 * Define o valor do atributo versao.
	 * 
	 * @param versao
	 *            Integer
	 */
	public void setVersao(Integer versao) {
		this.versao = versao;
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
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * Define o valor do atributo/objeto fluxo.
	 * 
	 * @param fluxo
	 *            Fluxo
	 */
	public void setFluxo(Fluxo fluxo) {
		this.fluxo = fluxo;
	}

	/**
	 * Retorna o valor do objeto fluxo.
	 * 
	 * @return Fluxo
	 */
	public Fluxo getFluxo() {
		return this.fluxo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkEtapa = [" + this.pkEtapa + "], nome = [" + this.nome + "], tipo = [" + this.tipo + "], prazo = [" + this.prazo + "], ativo = [" + this.ativo
				+ "], posx = [" + this.posx + "], posy = [" + this.posy + "], publico = [" + this.publico + "], pessoal = [" + this.pessoal + "], versao = [" + this.versao
				+ "], descricao = [" + this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Etapa> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Etapa.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Etapa
	 */
	public static Etapa findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Etapa.class, pk);
	}

	public String getPosXPosY() {
		if (posx == null)
			return "vazio";
		else
			return posx + "," + posy;
	}

	/**
	 * 
	 * Retorna o resultado da coleção de Parametro.
	 * 
	 * @return Integer
	 */
	public Iterator<EtapaEvento> getParametroEvento() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEtapa", this.pkEtapa);
		return QueryUtil.<EtapaEvento> getResultListFromNamedQuery("Etapa.getParametroEvento", map).listIterator();
	}

	/**
	 * Retorna o resultado da coleção de EtapaCentroInformacao.
	 * 
	 * @return Integer
	 */
	public Iterator<EtapaCentroInformacao> getEtapaCentroInformacao() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEtapa", this.pkEtapa);
		return QueryUtil.<EtapaCentroInformacao> getResultListFromNamedQuery("Etapa.getEtapaCentroInformacao", map).listIterator();
	}

	public static PageIterator<EtapaCentroInformacao> findAll(Filter filter) {
		return new PageIterator<EtapaCentroInformacao>(EtapaCentroInformacao.class, filter);
	}

	public static Etapa findByNomeFluxoAtivo(String nome, Integer fkFluxo, Integer ativo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		map.put("fkFluxo", fkFluxo);
		map.put("ativo", ativo);

		return QueryUtil.<Etapa> getSingleResultFromNamedQuery("findEtapaByNomeAndFluxoAndAtivo", map);
	}

	public static Etapa findByNomeFluxoAtivoTipo(String nome, Integer fkFluxo, Integer ativo, Integer tipo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		map.put("fkFluxo", fkFluxo);
		map.put("ativo", ativo);
		map.put("tipo", tipo);

		return QueryUtil.<Etapa> getSingleResultFromNamedQuery("findEtapaByNomeAndFluxoAndAtivoTipo", map);
	}

	// public static Iterator<Etapa> findFluxoByFkFluxoAndTipoAndAtivo(Integer
	// fkFluxo, Integer tipo, Integer ativo){
	public static List<Etapa> findEtapaByFkFluxoAndTipoAndAtivo(Integer fkFluxo, Integer tipo, Integer ativo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkFluxo", fkFluxo);
		map.put("ativo", ativo);
		map.put("tipo", tipo);

		// return
		// QueryUtil.<Etapa>getResultListFromNamedQuery("findFluxoByFkFluxoAndTipoAndAtivo",
		// map).listIterator();
		return QueryUtil.<Etapa> getResultListFromNamedQuery("findEtapaByFkFluxoAndTipoAndAtivo", map);
	}

	public static Iterator<Etapa> findEtapaByFkFluxoAndDeferidoOrIndeferidoAndAtivo(Integer fkFluxo, Integer deferido, Integer indeferido, Integer ativo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkFluxo", fkFluxo);
		map.put("ativo", ativo);
		map.put("deferido", deferido);
		map.put("indeferido", indeferido);

		// return
		// QueryUtil.<Etapa>getResultListFromNamedQuery("findFluxoByFkFluxoAndTipoAndAtivo",
		// map).listIterator();
		return QueryUtil.<Etapa> getResultListFromNamedQuery("findEtapaByFkFluxoAndDeferidoOrIndeferidoAndAtivo", map).listIterator();
	}

	public static List<Etapa> findEtapaByFkFluxoAndTipoAndAtivo(Integer fkFluxo, Integer tipo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkFluxo", fkFluxo);
		map.put("ativo", Etapa.SIM);
		map.put("tipo", tipo);

		// return
		// QueryUtil.<Etapa>getResultListFromNamedQuery("findFluxoByFkFluxoAndTipoAndAtivo",
		// map).listIterator();
		return QueryUtil.<Etapa> getResultListFromNamedQuery("findEtapaByFkFluxoAndTipoAndAtivo", map);
	}
	
	public static Etapa findByPosx(Integer posX) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("posX", posX);

		return QueryUtil.<Etapa> getSingleResultFromNamedQuery("findEtapaByPosx", map);
	}

	public static Etapa findByPosy(Integer posY) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("posY", posY);

		return QueryUtil.<Etapa> getSingleResultFromNamedQuery("findEtapaByFluxoAndPosxAndPosy", map);
	}

	public static List<Etapa> findByFluxo(Integer fkFluxo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkFluxo", fkFluxo);

		return QueryUtil.<Etapa> getResultListFromNamedQuery("findEtapaByFluxo", map);
	}

	public static List<Etapa> findByFluxoAndAtivo(Integer fkFluxo, Integer ativo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkFluxo", fkFluxo);
		map.put("ativo", ativo);

		return QueryUtil.<Etapa> getResultListFromNamedQuery("findEtapaByFluxoAndAtivo", map);
	}

	public static Iterator<Etapa> findEtapaByFkFluxoAndPosxAndPosy(Integer fkFluxo, Integer posX, Integer posY) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkFluxo", fkFluxo);
		map.put("posX", posX);
		map.put("posY", posY);

		return QueryUtil.<Etapa> getResultListFromNamedQuery("findEtapaByFkFluxoAndPosxAndPosy", map).listIterator();
	}

	/**
	 * Retorna a próxima etapa do processo
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<Transicao> findProximaEtapaByProcesso(Filter filter) {
		FilterCriteria pkProcesso = filter.getParameters().get("pkProcesso");
		Processo processo = Processo.findByPrimaryKey((Integer) pkProcesso.getValue());
		String qry = "Select t.proximaEtapa From Transicao t Where t.etapaAnterior.pkEtapa = :pkEtapa ";
		filter.getParameters().remove("pkProcesso");
		FilterCriteria pkEtapa = new FilterCriteria();
		pkEtapa.setValue(processo.getCaminho().getEtapa().getPkEtapa());
		pkEtapa.setField("pkEtapa");
		filter.getParameters().put("pkEtapa", pkEtapa);
		return new PageIterator<Transicao>(Transicao.class, filter, qry, "t");
	}

	/**
	 * Método para recuperar a lista de etapas pelo processo
	 * 
	 * @param pkProcesso
	 * @return
	 */
	public static List<Etapa> findProximaEtapaByProcesso(Integer pkProcesso) {
		Map<String, Object> map = new HashMap<String, Object>();

		// recuperar o processo
		Processo processo = Processo.findByPrimaryKey(pkProcesso);

		// recuperar a etapa do processo
		Etapa etapa = processo.getCaminho().getEtapa();
		if (etapa != null) {
			map.put("pkEtapa", etapa.getPkEtapa());
		} else {
			return null;
		}

		// recuperar a transicao da etapa
		return QueryUtil.<Etapa> getResultListFromNamedQuery("Etapa.findProximaEtapaByProcesso", map);
	}
	
	public static List<Etapa> findEtapaByFluxoLicenciamentoAmbiental() {
		return QueryUtil.<Etapa> getResultListFromNamedQuery("findEtapaByFluxoLicenciamentoAmbiental");
	}
}
