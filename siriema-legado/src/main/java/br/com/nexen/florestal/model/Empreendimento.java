package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.apache.log4j.Logger;
import org.jfree.util.Log;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Empreendimento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa classe representa um empreendimento .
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
 * @see Pessoa
 * @see EmpreendimentoImovel
 * @see Processo
 * @see TipoEmpreendimento
 * @see Municipio
 * @see EmpreendimentoBacia
 * @see EmpreendimentoUnidadeConservacao
 * @see SituacaoEmpreendimento
 */

@Entity
@Table(name = "f_Empreendimento")
@NamedQueries( {
		@NamedQuery(name = "Empreendimento.getImoveis", query = "Select i From Imovel i, EmpreendimentoImovel ei, Empreendimento e" + " Where ei.imovel.pkImovel = i.pkImovel"
				+ " And ei.empreendimento.pkEmpreendimento = :fkEmpreendimento And ei.empreendimento.pkEmpreendimento = e.pkEmpreendimento "),
		@NamedQuery(name = "Empreendimento.findAllByImovel", query = "Select e From EmpreendimentoImovel ei, Empreendimento e " + " Where ei.empreendimento.pkEmpreendimento = e.pkEmpreendimento and ei.imovel.pkImovel = :pkImovel "),
		@NamedQuery(name = "Empreendimento.getEmpreendimentoImoveis", query = "Select ei From EmpreendimentoImovel ei " + " Where ei.empreendimento.pkEmpreendimento = :fkEmpreendimento"),
		@NamedQuery(name = "Empreendimento.getBacias", query = "Select i From Bacia i, EmpreendimentoBacia ei, Empreendimento e" + " Where ei.bacia.pkBacia = i.pkBacia"
				+ " And ei.empreendimento.pkEmpreendimento = :fkEmpreendimento"),
		@NamedQuery(name = "Empreendimento.getMunicipios", query = "Select i From Municipio i, EmpreendimentoMunicipio ei, Empreendimento e" + " Where ei.municipio.pkMunicipio = i.pkMunicipio"
				+ " And ei.empreendimento.pkEmpreendimento = :fkEmpreendimento"),
		@NamedQuery(name = "findByPessoaTipoEmpreendimento", query = "select pe.empreendimento from PessoaEmpreendimento pe, Empreendimento e"
				+ " where pe.empreendimento.pkEmpreendimento = e.pkEmpreendimento and pe.pessoa.pkPessoa = :pkPessoa and pe.empreendimento.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento " +
				" and (" +
				"	e.car_id is not null OR " +
				"	exists (select imovel.pkImovel from EmpreendimentoImovel empreendimentoimovel, Imovel imovel" +
				"			where empreendimentoimovel.empreendimento = e" +
				"			and empreendimentoimovel.imovel = imovel" +
				"			and imovel.versao = 1" +
				"			and imovel.tipo IN (br.com.nexen.florestal.model.TipoImovel.URBANO,br.com.nexen.florestal.model.TipoImovel.OBRAS_LINEARES_AREA_DE_SERVIDAO_ADMINISTRATIVA))" +
				")") })
public class Empreendimento implements Serializable {

	private static final Logger logger = Logger.getLogger(Empreendimento.class);
	/**
	 * 
	 */
	private static final long serialVersionUID = -5063274370158253161L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEmpreendimento;

	/**
	 * Nome do empreendimento..
	 */
	private String nome;

	/**
	 * Valor do investimento..
	 */
	private Double investimento;

	/**
	 * ShapeFile SHP da Unidade de Converção..
	 */
	private String shapeFileSHP;

	/**
	 * ShapeFile DBF da Unidade de Converção..
	 */
	private String shapeFileDBF;

	private String shapeFileSHX;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoEmpreendimento.class)
	@JoinColumn(name = "fkTipoEmpreendimento")
	private TipoEmpreendimento tipoEmpreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = SituacaoEmpreendimento.class)
	@JoinColumn(name = "fkSituacaoEmpreendimento")
	private SituacaoEmpreendimento situacaoEmpreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Projecao.class)
	@JoinColumn(name = "fkProjecao")
	private Projecao projecao;

	private Integer car_id;

	/**
	 * Define se o objeto está ativo ou inativo. A exclusão deste objeto é
	 * lógica.
	 */
	private Integer active;
	
	public static final Integer INATIVO = 0;
	public static final Integer ATIVO= 1;

	/**
	 * Área do imóvel informada no formulário.
	 */
	private Double areaInformada;

	public Empreendimento() {

	}

	public Empreendimento(Integer pkEmpreendimento, String nome) {
		this.setPkEmpreendimento(pkEmpreendimento);
		this.setNome(nome);
	}

	/**
	 * Retorna o valor do pkEmpreendimento.
	 * 
	 * @return Integer
	 */
	public Integer getPkEmpreendimento() {
		return this.pkEmpreendimento;
	}

	/**
	 * Define o valor do atributo pkEmpreendimento.
	 * 
	 * @param pkEmpreendimento
	 *            Integer
	 */
	public void setPkEmpreendimento(Integer pkEmpreendimento) {
		this.pkEmpreendimento = pkEmpreendimento;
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
	 * Retorna o valor do investimento.
	 * 
	 * @return String
	 */
	public Double getInvestimento() {
		return this.investimento;
	}

	/**
	 * Define o valor do atributo investimento.
	 * 
	 * @param investimento
	 *            String
	 */
	public void setInvestimento(Double investimento) {
		this.investimento = investimento;
	}

	/**
	 * Retorna o valor atributo/objeto shapeFileDBF
	 * 
	 * @return String
	 */
	public String getShapeFileDBF() {
		return shapeFileDBF;
	}

	/**
	 * Define o valor atributo/objeto shapeFileDBF
	 * 
	 * @param shapeFileDBF
	 */
	public void setShapeFileDBF(String shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	/**
	 * Retorna o valor atributo/objeto shapeFileSHP
	 * 
	 * @return String
	 */
	public String getShapeFileSHP() {
		return shapeFileSHP;
	}

	/**
	 * Define o valor atributo/objeto shapeFileSHP
	 * 
	 * @param shapeFileSHP
	 */
	public void setShapeFileSHP(String shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	/**
	 * Retorna o valor atributo/objeto active
	 * 
	 * @return Integer
	 */
	public Integer getActive() {
		return active;
	}

	/**
	 * Define o valor atributo/objeto active
	 * 
	 * @param active
	 */
	public void setActive(Integer active) {
		this.active = active;
	}

	/**
	 * Define o valor do atributo/objeto tipoEmpreendimento.
	 * 
	 * @param tipoEmpreendimento
	 *            TipoEmpreendimento
	 */
	public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	/**
	 * Retorna o valor do objeto tipoEmpreendimento.
	 * 
	 * @return TipoEmpreendimento
	 */
	public TipoEmpreendimento getTipoEmpreendimento() {
		return this.tipoEmpreendimento;
	}

	/**
	 * Define o valor do atributo/objeto situacaoEmpreendimento.
	 * 
	 * @param situacaoEmpreendimento
	 *            SituacaoEmpreendimento
	 */
	public void setSituacaoEmpreendimento(SituacaoEmpreendimento situacaoEmpreendimento) {
		this.situacaoEmpreendimento = situacaoEmpreendimento;
	}

	/**
	 * Retorna o valor do objeto situacaoEmpreendimento.
	 * 
	 * @return SituacaoEmpreendimento
	 */
	public SituacaoEmpreendimento getSituacaoEmpreendimento() {
		return this.situacaoEmpreendimento;
	}

	/**
	 * Retorna o valor do atributo/objeto areaInformada
	 * 
	 * @return String
	 */
	public Double getAreaInformada() {
		return areaInformada;
	}

	/**
	 * Define o valor do atributo/objeto areaInformada
	 * 
	 * @param areaInformada
	 */
	public void setAreaInformada(Double areaInformada) {
		this.areaInformada = areaInformada;
	}


	/**
	 * Retorna o nome do tipo de empreendimento
	 * 
	 * @return String
	 */
	public String getNomeTipoEmpreendimento() {
		String nome = "";
		if (this.tipoEmpreendimento != null) {
			nome = tipoEmpreendimento.getNome();
		}
		return nome;
	}

	/**
	 * Retorna o nome da situação do empreendimento
	 * 
	 * @return String
	 */
	public String getNomeSituacaoEmpreendimento() {
		String nome = "";
		if (this.situacaoEmpreendimento != null) {
			nome = situacaoEmpreendimento.getNome();
		}
		return nome;
	}

	/**
	 * Retorna o valor atributo/objeto projecao
	 * 
	 * @return
	 */
	public Projecao getProjecao() {
		return projecao;
	}

	/**
	 * Define o valor atributo/objeto projecao
	 * 
	 * @param projecao
	 */
	public void setProjecao(Projecao projecao) {
		this.projecao = projecao;
	}

	/**
	 * Retorna uma lista com todos os municipios do empreendimento
	 * 
	 * @return List<Municipio>
	 */
	public List<Municipio> getListMunicipios() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEmpreendimento", this.pkEmpreendimento);

		return QueryUtil.getResultListFromNamedQuery("Empreendimento.getMunicipios", map);
	}

	/**
	 * Retorna uma lista com todos as bacias do empreendimento
	 * 
	 * @return List<Bacia>
	 */
	public List<Bacia> getListBacias() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEmpreendimento", this.pkEmpreendimento);

		return QueryUtil.getResultListFromNamedQuery("Empreendimento.getBacias", map);
	}

	/**
	 * Retorna uma lista com todos os imoveis do empreendimento
	 * 
	 * @return List<Imovel>.
	 */
	public List<Imovel> getListImoveis() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEmpreendimento", this.pkEmpreendimento);

		return QueryUtil.getResultListFromNamedQuery("Empreendimento.getImoveis", map);
	}

	/**
	 * Retorna uma lista com todos os imoveis do empreendimento
	 * 
	 * @return List<EmpreendimentoImovel>.
	 */
	public List<EmpreendimentoImovel> getEmpreendimentoImoveis() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEmpreendimento", this.pkEmpreendimento);

		return QueryUtil.getResultListFromNamedQuery("Empreendimento.getEmpreendimentoImoveis", map);
	}

	/**
	 * Retorna todos os municípios do empreendimento em formato de string
	 * (separados por vírgula)
	 * 
	 * @return String
	 */
	public String getStringMunicipios() {
		String municipios = "";
		Iterator<Municipio> iMunicipios = this.getListMunicipios().listIterator();
		if (iMunicipios.hasNext()) {
			Municipio m = iMunicipios.next();
			municipios = municipios + m.getNome();
			while (iMunicipios.hasNext()) {
				m = iMunicipios.next();
				municipios = municipios + "," + m.getNome();
			}
		}
		return municipios;
	}

	/**
	 * Retorna todos as bacias do empreendimento em formato de string (separados
	 * por vírgula)
	 * 
	 * @return String
	 */
	public String getStringBacias() {
		String bacias = "";
		Iterator<Bacia> iBacias = this.getListBacias().listIterator();
		if (iBacias.hasNext()) {
			Bacia b = iBacias.next();
			bacias = bacias + b.getNome();
			while (iBacias.hasNext()) {
				b = iBacias.next();
				bacias = bacias + "," + b.getNome();
			}
		}
		return bacias;
	}

	/**
	 * Retorna todos os imoveis do empreendimento em formato de string
	 * (separados por vírgula)
	 * 
	 * @return String
	 */
	public String getStringImoveis() {
		String imoveis = "";
		Iterator<Imovel> iImoveis = this.getListImoveis().listIterator();
		if (iImoveis.hasNext()) {
			Imovel i = iImoveis.next();
			imoveis = imoveis + i.getNome();
			while (iImoveis.hasNext()) {
				i = iImoveis.next();
				imoveis = imoveis + "," + i.getNome();
			}
		}
		return imoveis;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkEmpreendimento = [" + this.pkEmpreendimento + "], nome = [" + this.nome + "], investimento = [" + this.investimento + "], municipios = ["
				+ this.getStringMunicipios() + "], tipoEmpreendimento = [" + this.getNomeTipoEmpreendimento() + "], situacaoEmpreendimento = [" + this.getNomeSituacaoEmpreendimento()
				+ "], bacias = [" + this.getStringBacias() + "], imóveis = [" + this.getStringImoveis() + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Empreendimento> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<Empreendimento> findAll(Empreendimento.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Empreendimento
	 */
	public static Empreendimento findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Empreendimento.class, pk);
	}

	/**
	 * Retorna o objeto que contém o campo the_geom informado.
	 * 
	 * @param the_geom
	 * @return Empreendimento
	 */
	public static Empreendimento findByTheGeom(Integer the_geom) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("the_geom", the_geom);
		return QueryUtil.getSingleResultFromNamedQuery("findEmpreendimentoByTheGeom", criteria);
	}

	/**
	 * Retorna todos os objetos de acordo com os filtros informados
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<Empreendimento> findAll(Filter filter) {
		Map<String, FilterCriteria> map = filter.getParameters();
		String sql = "", where = "";

		// Se houve algum filtro
		if (map.size() > 0) {
			if (map.get("id") != null && !map.get("id").equals("")) {
				where += " and e.pkEmpreendimento = :id ";
			}
			if (map.get("nome") != null && !map.get("nome").equals("")) {
				where += " and UPPER(e.nome) like UPPER(CONCAT(CONCAT(\'%\',:nome),\'%\'))";
			}
			if (map.get("active") != null && !map.get("active").equals("")) {
				where += " and e.active = :active ";
			}
			if (map.get("tipoEmpreendimento.pkTipoEmpreendimento") != null && !map.get("tipoEmpreendimento.pkTipoEmpreendimento").equals("")) {
				where += " and e.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento ";
			}
			if (map.get("situacaoEmpreendimento.pkSituacaoEmpreendimento") != null && !map.get("situacaoEmpreendimento.pkSituacaoEmpreendimento").equals("")) {
				where += " and e.situacaoEmpreendimento.pkSituacaoEmpreendimento = :pkSituacaoEmpreendimento ";
			}

			// Se houver pessoa no filtro, não será necessário consultar a
			// entidade PessoaEmpreendimento
			if (map.get("pkPessoa") != null && !map.get("pkPessoa").equals("")) {
				sql = "Select e From Empreendimento e, PessoaEmpreendimento pe Where e.pkEmpreendimento = pe.empreendimento.pkEmpreendimento and pe.pessoa.pkPessoa = :pkPessoa " + where;
			} else {
				sql = "Select e From Empreendimento e Where ";
				sql += where.substring(4);
			}

			// Para consulta sem filtro
		} else {
			sql = "Select e from Empreendimento e ";
		}

		logger.info(sql);

		return new PageIterator<Empreendimento>(Empreendimento.class, filter, sql, "e");
	}

	/**
	 * Retorna o nome do arquivo informado
	 * 
	 * @param file
	 * @return String
	 */
	public static String getFileName(String file) {
		StringTokenizer tk1 = new StringTokenizer(file, "{");
		tk1.nextToken();
		StringTokenizer nome = new StringTokenizer(tk1.nextToken(), "}");
		return nome.nextToken();
	}

	/**
	 * 
	 * @param pkPessoa
	 * @param pkTipoEmpreendimento
	 * @return
	 */
	public static List<Empreendimento> findByPessoaTipoEmpreendimento(Integer pkPessoa, Integer pkTipoEmpreendimento) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkPessoa", pkPessoa);
		criteria.put("pkTipoEmpreendimento", pkTipoEmpreendimento);
		return QueryUtil.getResultListFromNamedQuery("findByPessoaTipoEmpreendimento", criteria);
	}

	/**
	 * 
	 * @param pkPessoa
	 * @param pkTipoEmpreendimento
	 * @return
	 */
	public static List<Empreendimento> findAllByImovel(Imovel imovel) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkImovel", imovel.getPkImovel());
		return QueryUtil.getResultListFromNamedQuery("Empreendimento.findAllByImovel", criteria);
	}

	public String getShapeFileSHX() {
		return shapeFileSHX;
	}

	public void setShapeFileSHX(String shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param filter
	 *            Filter Identificador do objeto.
	 * @return Empreendimento
	 */
	public static Empreendimento findByPrimaryKey(Filter filter) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		if (parametros != null && parametros.get("pkEmpreendimento") != null) {
			Integer pk = (Integer) parametros.get("pkEmpreendimento").getValue();
			return QueryUtil.find(Empreendimento.class, pk);
		} else {
			Log.error("[EMPREENDIMENTO] Chave primária do Empreendimento esperado.");
			return null;
		}
	}

	public Integer getCar_id() {
		return car_id;
	}

	public void setCar_id(Integer car_id) {
		this.car_id = car_id;
	}
}
