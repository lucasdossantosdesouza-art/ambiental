package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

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

import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TipoProcesso.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um tipo de processo .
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
 * @see Fluxo
 * @see RelacaoTipoProcesso
 * @see ProcessoEmpreendimentoDetalhamento
 * @see TipoProcessoReferenciaLegal
 * @see RelacaoTipoProcesso
 * @see Processo
 * @see TipoProcessoDocumento
 */

@NamedQueries({
		@NamedQuery(name = "TipoProcesso.getTipoEmpreendimento", query = "Select tpe From TipoProcessoTipoEmpreendimento tpe "
				+ " Where tpe.tipoProcesso.pkTipoProcesso = :pkTipoProcesso"),

		@NamedQuery(name = "TipoProcesso.getProcessoEmpreendimentoDetalhamento", query = "Select ped From ProcessoEmpreendimentoDetalhamento ped "
				+ " Where ped.tipoProcessoTipoEmpreendimento.pkTipoProcessoTipoEmpreendimento  = :fkTipoProcessoTipoEmpreendimento  "),

		@NamedQuery(name = "TipoProcesso.getDocumentos", query = "Select tpd.documento From TipoProcessoDocumento tpd "
				+ " Where tpd.tipoProcesso.pkTipoProcesso = :fkTipoProcesso"),
		@NamedQuery(name = "findTipoProcessoByTipoEmpreendimento", query = "Select obj.tipoProcesso From TipoProcessoTipoEmpreendimento obj "
				+ " Where obj.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento"),
		@NamedQuery(name = "findTipoProcessoByFluxo", query = "Select tpd From TipoProcesso tpd "
			+ " Where tpd.fluxo.pkFluxo = :fkFluxo") })
@Entity
@Table(name = "f_TipoProcesso")
public class TipoProcesso implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6010076849340471262L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkTipoProcesso;

	/**
	 * Nome do tipo de processo..
	 */
	private String nome;

	/**
	 * Descrição do tipo de processo..
	 */
	private String descricao;

	/**
	 * Prazo para formação do processo (em dias)..
	 */
	private Integer prazoFormacao;

	/**
	 * Prazo entre a formação do processo e a sua finalização (em dias)..
	 */
	private Integer prazoFormacaoFinalizacao;

	/**
	 * Prazo de validade do certificado do processo (em dias)..
	 */
	private Integer prazoCertificado;

	/**
	 * Define se o tipo de processo tem dependência do CTE ou do CAF..
	 */
	private Integer dependencia;

	/**
	 * .
	 */
	public static final int CAF = 0;

	/**
	 * .
	 */
	public static final int CTE = 1;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Fluxo.class)
	@JoinColumn(name = "fkFluxo")
	private Fluxo fluxo;

	private String sigla;
	
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Report.class)
	@JoinColumn(name = "fkReport")
	private Report report;
	
	@Enumerated(EnumType.ORDINAL)
	private Cobranca cobranca;

	public enum Cobranca {
		Emissao_Boleto ("Emissão de Boleto"), Isento ("Isento");
		
		private String value;
		
		private Cobranca (String value){
			this.setValue(value);
		}

		public String getValue() {
			return value;
		}

		public void setValue(String value) {
			this.value = value;
		}
	}
	
	@Enumerated(EnumType.ORDINAL)
	private EmissaoLicenca emissaoLicenca;

	public enum EmissaoLicenca {
		Manual ("Manual"), Automatico ("Automático"), Especial ("Especial");
		
		private String value;
		
		private EmissaoLicenca (String value){
			this.setValue(value);
		}

		public String getValue() {
			return value;
		}

		public void setValue(String value) {
			this.value = value;
		}
	}
	
	
	/**
	 * Retorna o valor do pkTipoProcesso.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoProcesso() {
		return this.pkTipoProcesso;
	}

	/**
	 * Define o valor do atributo pkTipoProcesso.
	 * 
	 * @param pkTipoProcesso
	 *            Integer
	 */
	public void setPkTipoProcesso(Integer pkTipoProcesso) {
		this.pkTipoProcesso = pkTipoProcesso;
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
	 * Retorna o valor do prazoFormacao.
	 * 
	 * @return Integer
	 */
	public Integer getPrazoFormacao() {
		return this.prazoFormacao;
	}

	/**
	 * Define o valor do atributo prazoFormacao.
	 * 
	 * @param prazoFormacao
	 *            Integer
	 */
	public void setPrazoFormacao(Integer prazoFormacao) {
		this.prazoFormacao = prazoFormacao;
	}

	/**
	 * Retorna o valor do prazoFormacaoFinalizacao.
	 * 
	 * @return Integer
	 */
	public Integer getPrazoFormacaoFinalizacao() {
		return this.prazoFormacaoFinalizacao;
	}

	/**
	 * Define o valor do atributo prazoFormacaoFinalizacao.
	 * 
	 * @param prazoFormacaoFinalizacao
	 *            Integer
	 */
	public void setPrazoFormacaoFinalizacao(Integer prazoFormacaoFinalizacao) {
		this.prazoFormacaoFinalizacao = prazoFormacaoFinalizacao;
	}

	/**
	 * Retorna o valor do prazoCertificado.
	 * 
	 * @return Integer
	 */
	public Integer getPrazoCertificado() {
		return this.prazoCertificado;
	}

	/**
	 * Define o valor do atributo prazoCertificado.
	 * 
	 * @param prazoCertificado
	 *            Integer
	 */
	public void setPrazoCertificado(Integer prazoCertificado) {
		this.prazoCertificado = prazoCertificado;
	}

	/**
	 * Retorna o valor do dependencia.
	 * 
	 * @return Integer
	 */
	public Integer getDependencia() {
		return this.dependencia;
	}

	/**
	 * Define o valor do atributo dependencia.
	 * 
	 * @param dependencia
	 *            Integer
	 */
	public void setDependencia(Integer dependencia) {
		this.dependencia = dependencia;
	}

	public Fluxo getFluxo() {
		return fluxo;
	}

	public void setFluxo(Fluxo fluxo) {
		this.fluxo = fluxo;
	}

	public void setReport(Report report) {
		this.report = report;
	}

	public Report getReport() {
		return report;
	}

	public Cobranca getCobranca() {
		return cobranca;
	}

	public void setCobranca(Cobranca cobranca) {
		this.cobranca = cobranca;
	}

	public EmissaoLicenca getEmissaoLicenca() {
		return emissaoLicenca;
	}

	public void setEmissaoLicenca(EmissaoLicenca emissaoLicenca) {
		this.emissaoLicenca = emissaoLicenca;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkTipoProcesso = [" + this.pkTipoProcesso + "], nome = ["
				+ this.nome + "], descricao = [" + this.descricao
				+ "], prazoFormacao = [" + this.prazoFormacao
				+ "], prazoFormacaoFinalizacao = ["
				+ this.prazoFormacaoFinalizacao + "], prazoCertificado = ["
				+ this.prazoCertificado + "], dependencia = ["
				+ this.dependencia + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoProcesso> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(TipoProcesso.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<TipoProcesso> findAll(Filter filter) {
		return new PageIterator<TipoProcesso>(TipoProcesso.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoProcesso
	 */
	public static TipoProcesso findByPrimaryKey(Integer pk) {
		return QueryUtil.find(TipoProcesso.class, pk);
	}

	/**
	 * Retorna os tipos de empreendimento associados ao tipo de processo
	 * @return List
	 */
	public List<TipoProcessoTipoEmpreendimento> getTiposEmpreendimento() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkTipoProcesso", this.pkTipoProcesso);
		return QueryUtil
				.<TipoProcessoTipoEmpreendimento> getResultListFromNamedQuery(
						"TipoProcesso.getTipoEmpreendimento", map);
	}

	/**
	 * Retorna os blocos de detalhamento e tipos de empreendimento associados ao
	 * tipo de processo
	 * 
	 * @return List
	 */
	public List<ProcessoEmpreendimentoDetalhamento> getProcessosEmpreendimentoDetalhamento() {
		List<ProcessoEmpreendimentoDetalhamento> processosEmpreendimentoDetalhamento = new ArrayList<ProcessoEmpreendimentoDetalhamento>();
		Iterator<TipoProcessoTipoEmpreendimento> iTiposEmpreendimento = getTiposEmpreendimento()
				.listIterator();
		while (iTiposEmpreendimento.hasNext()) {
			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento = iTiposEmpreendimento
					.next();
			Map<String, Object> map = new HashMap<String, Object>();
			map.put("fkTipoProcessoTipoEmpreendimento",
					tipoProcessoTipoEmpreendimento
							.getPkTipoProcessoTipoEmpreendimento());

			Iterator<ProcessoEmpreendimentoDetalhamento> iProcessosEmpreendimentoDetalhamento = QueryUtil
					.<ProcessoEmpreendimentoDetalhamento> getResultListFromNamedQuery(
							"TipoProcesso.getProcessoEmpreendimentoDetalhamento",
							map).listIterator();

			while (iProcessosEmpreendimentoDetalhamento.hasNext()) {
				ProcessoEmpreendimentoDetalhamento processoEmpreendimentoDetalhamento = iProcessosEmpreendimentoDetalhamento
						.next();
				processosEmpreendimentoDetalhamento
						.add(processoEmpreendimentoDetalhamento);
			}
		}
		return processosEmpreendimentoDetalhamento;
	}

	public Iterator<Documento> getDocumentos() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkTipoProcesso", this.pkTipoProcesso);
		return QueryUtil.<Documento> getResultListFromNamedQuery(
				"TipoProcesso.getDocumentos", map).listIterator();
	}

	public static List<TipoProcesso> findByTipoEmpreendimento(
			final TipoEmpreendimento tipoEmpreendimento) {
		Map<String, Object> map = new ConcurrentHashMap<String, Object>();
		map.put("pkTipoEmpreendimento",
				tipoEmpreendimento.getPkTipoEmpreendimento());

		return QueryUtil.getResultListFromNamedQuery(
				"findTipoProcessoByTipoEmpreendimento", map);
	}
	
	/**
	 * Método para recuperar todos os tipo de processo relacionados a um fluxo.
	 * @param fkFluxo
	 * @return List<TipoProcesso>
	 */
	public static List<TipoProcesso> findTipoProcessoByFluxo(Integer fkFluxo) {
		Map<String, Object> parametro = new HashMap<String, Object>();
		parametro.put("fkFluxo", fkFluxo);
		return QueryUtil.getResultListFromNamedQuery("findTipoProcessoByFluxo", parametro);
	}
}
