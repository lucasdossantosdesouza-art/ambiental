package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Suinocultura.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a atividade de suinocultura (criação de
 * suinos) .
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
 * @see Processo
 */

@Entity
@Table(name = "f_suinocultura")
@NamedQueries({ @NamedQuery(name = "findByProcesso", query = "Select s From Suinocultura s Where s.processo.pkProcesso = :fkProcesso ") })
public class Suinocultura implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkSuinocultura;

	/**
	 * Tipo de suinocultura @label=Sistema de Produção.
	 */

	private Integer sistemaProducao;

	/**
	 * Área destinada à implantação da atividade (ha) @label=Área de Implantação
	 * da Atividade.
	 */
	private Double areaImplantacaoAtividade;

	/**
	 * Área das terras próprias (ha) @label=Área de Terra Própria.
	 */
	private Double areaTerraPropria;

	/**
	 * Área arrendada de terceiros (ha) @label=Área Arrendada de Terceiro.
	 */
	private Double areaArrendadaTerceiro;

	/**
	 * Área de parcerias com terceiros (ha) @label=Área de Parceria com
	 * Terceiros (ha).
	 */
	private Double areaParceriaTerceiro;

	/**
	 * Área de culturas anuais/permanente (milho, feijão, soja, arroz, etc.)
	 * (ha) @label=Área de Cultura Anual Perm..
	 */
	private Double areaCulturaAnualPermanente;

	/**
	 * Área de pastagens (ha) @label=Área de Pastagens (ha).
	 */
	private Double areaPastagem;

	/**
	 * Área de reserva nativa (ha) @label=Área de Reserva Nativa (ha).
	 */
	private Double areaReservaNativa;

	/**
	 * Área de reflorestamento (ha) @label=Área de Reflorestamento (ha).
	 */
	private Double areaReflorestamento;

	/**
	 * Descrição da atividade com outros usos e ocupações em seu entorno
	 * 
	 * @label=Descrição da Compatibilidade do Entorno.
	 */

	@Column(length = 80)
	private String descricaoCompatibilidadeEntorno;

	/**
	 * Indica o sistema de produção UPL (Unidade Produtora de Leitões).
	 */
	public static final int UPL = 0;

	/**
	 * Indica o sistema de produção UT (Unidade de Terminação).
	 */
	public static final int UT = 1;

	/**
	 * Indica o sistema de produção UPLT (Unidade Produtora de Leitões e
	 * Terminação).
	 */
	public static final int UPLT = 2;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkProcesso")
	private Processo processo;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Licenca.class)
	@JoinColumn(name = "fkLicenca")
	private Licenca licenca;

	/**
	 * Retorna o valor do pkSuinocultura.
	 * 
	 * @return Integer
	 */
	public Integer getPkSuinocultura() {
		return this.pkSuinocultura;
	}

	/**
	 * Define o valor do atributo pkSuinocultura.
	 * 
	 * @param pkSuinocultura
	 *            Integer
	 */
	public void setPkSuinocultura(Integer pkSuinocultura) {
		this.pkSuinocultura = pkSuinocultura;
	}

	/**
	 * Retorna o valor do sistemaProducao.
	 * 
	 * @return Integer
	 */
	public Integer getSistemaProducao() {
		return this.sistemaProducao;
	}

	/**
	 * Define o valor do atributo sistemaProducao.
	 * 
	 * @param sistemaProducao
	 *            Integer
	 */
	public void setSistemaProducao(Integer sistemaProducao) {
		this.sistemaProducao = sistemaProducao;
	}

	/**
	 * Retorna o valor do areaImplantacaoAtividade.
	 * 
	 * @return String
	 */
	public Double getAreaImplantacaoAtividade() {
		return this.areaImplantacaoAtividade;
	}

	/**
	 * Define o valor do atributo areaImplantacaoAtividade.
	 * 
	 * @param areaImplantacaoAtividade
	 *            String
	 */
	public void setAreaImplantacaoAtividade(Double areaImplantacaoAtividade) {
		this.areaImplantacaoAtividade = areaImplantacaoAtividade;
	}

	/**
	 * Retorna o valor do areaTerraPropria.
	 * 
	 * @return String
	 */
	public Double getAreaTerraPropria() {
		return this.areaTerraPropria;
	}

	/**
	 * Define o valor do atributo areaTerraPropria.
	 * 
	 * @param areaTerraPropria
	 *            String
	 */
	public void setAreaTerraPropria(Double areaTerraPropria) {
		this.areaTerraPropria = areaTerraPropria;
	}

	/**
	 * Retorna o valor do areaArrendadaTerceiro.
	 * 
	 * @return String
	 */
	public Double getAreaArrendadaTerceiro() {
		return this.areaArrendadaTerceiro;
	}

	/**
	 * Define o valor do atributo areaArrendadaTerceiro.
	 * 
	 * @param areaArrendadaTerceiro
	 *            String
	 */
	public void setAreaArrendadaTerceiro(Double areaArrendadaTerceiro) {
		this.areaArrendadaTerceiro = areaArrendadaTerceiro;
	}

	/**
	 * Retorna o valor do areaParceriaTerceiro.
	 * 
	 * @return String
	 */
	public Double getAreaParceriaTerceiro() {
		return this.areaParceriaTerceiro;
	}

	/**
	 * Define o valor do atributo areaParceriaTerceiro.
	 * 
	 * @param areaParceriaTerceiro
	 *            String
	 */
	public void setAreaParceriaTerceiro(Double areaParceriaTerceiro) {
		this.areaParceriaTerceiro = areaParceriaTerceiro;
	}

	/**
	 * Retorna o valor do areaCulturaAnualPermanente.
	 * 
	 * @return String
	 */
	public Double getAreaCulturaAnualPermanente() {
		return this.areaCulturaAnualPermanente;
	}

	/**
	 * Define o valor do atributo areaCulturaAnualPermanente.
	 * 
	 * @param areaCulturaAnualPermanente
	 *            String
	 */
	public void setAreaCulturaAnualPermanente(Double areaCulturaAnualPermanente) {
		this.areaCulturaAnualPermanente = areaCulturaAnualPermanente;
	}

	/**
	 * Retorna o valor do areaPastagem.
	 * 
	 * @return String
	 */
	public Double getAreaPastagem() {
		return this.areaPastagem;
	}

	/**
	 * Define o valor do atributo areaPastagem.
	 * 
	 * @param areaPastagem
	 *            String
	 */
	public void setAreaPastagem(Double areaPastagem) {
		this.areaPastagem = areaPastagem;
	}

	/**
	 * Retorna o valor do areaReservaNativa.
	 * 
	 * @return String
	 */
	public Double getAreaReservaNativa() {
		return this.areaReservaNativa;
	}

	/**
	 * Define o valor do atributo areaReservaNativa.
	 * 
	 * @param areaReservaNativa
	 *            String
	 */
	public void setAreaReservaNativa(Double areaReservaNativa) {
		this.areaReservaNativa = areaReservaNativa;
	}

	/**
	 * Retorna o valor do areaReflorestamento.
	 * 
	 * @return String
	 */
	public Double getAreaReflorestamento() {
		return this.areaReflorestamento;
	}

	/**
	 * Define o valor do atributo areaReflorestamento.
	 * 
	 * @param areaReflorestamento
	 *            String
	 */
	public void setAreaReflorestamento(Double areaReflorestamento) {
		this.areaReflorestamento = areaReflorestamento;
	}

	/**
	 * Retorna o valor do descricaoCompatibilidadeEntorno.
	 * 
	 * @return String
	 */
	public String getDescricaoCompatibilidadeEntorno() {
		return this.descricaoCompatibilidadeEntorno;
	}

	/**
	 * Define o valor do atributo descricaoCompatibilidadeEntorno.
	 * 
	 * @param descricaoCompatibilidadeEntorno
	 *            String
	 */
	public void setDescricaoCompatibilidadeEntorno(String descricaoCompatibilidadeEntorno) {
		this.descricaoCompatibilidadeEntorno = descricaoCompatibilidadeEntorno;
	}

	/**
	 * Define o valor do atributo/objeto processo.
	 * 
	 * @param processo
	 *            Processo
	 */
	public void setProcesso(Processo processo) {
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

	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}

	public Licenca getLicenca() {
		return licenca;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkSuinocultura = [" + this.pkSuinocultura + "], sistemaProducao = ["
				+ this.sistemaProducao + "], areaImplantacaoAtividade = ["
				+ this.areaImplantacaoAtividade + "], areaTerraPropria = [" + this.areaTerraPropria
				+ "], areaArrendadaTerceiro = [" + this.areaArrendadaTerceiro
				+ "], areaParceriaTerceiro = [" + this.areaParceriaTerceiro
				+ "], areaCulturaAnualPermanente = [" + this.areaCulturaAnualPermanente
				+ "], areaPastagem = [" + this.areaPastagem + "], areaReservaNativa = ["
				+ this.areaReservaNativa + "], areaReflorestamento = [" + this.areaReflorestamento
				+ "], descricaoCompatibilidadeEntorno = [" + this.descricaoCompatibilidadeEntorno
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Suinocultura> findAll() {
		String order[] = { "sistemaProducao" };
		return QueryUtil.findAll(Suinocultura.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Suinocultura> findAll(Filter filter) {
		return new PageIterator<Suinocultura>(Suinocultura.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Suinocultura
	 */
	public static Suinocultura findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Suinocultura.class, pk);
	}

	/**
	 * Retorna o detalhe de Suinocultura de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static Suinocultura findByProcesso(Processo processo) {
		Map<String, Object> map = new HashMap<String, Object>(1);
		map.put("processo.pkProcesso", processo.getPkProcesso());
		return QueryUtil.find(Suinocultura.class, map);
	}

	/**
	 * Retorna o detalhe de Suinocultura de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static Suinocultura findByProcesso(Processo processo, EntityManager em) {
		Map<String, Object> map = new HashMap<String, Object>(1);
		map.put("processo.pkProcesso", processo.getPkProcesso());
		return QueryUtil.find(Suinocultura.class, map, em);
	}

	/**
	 * Retorna o detalhe de Suinocultura de uma licenca
	 * 
	 * @param processo
	 * @return
	 */
	public static Suinocultura findByLicenca(Licenca licenca) {
		Map<String, Object> map = new HashMap<String, Object>(1);
		map.put("licenca.pkLicenca", licenca.getPkLicenca());
		return QueryUtil.find(Suinocultura.class, map);
	}
}