package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.jfree.util.Log;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ImpactoAmbiental.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema Órgão Ambiental .
 * </p>
 * <p>
 * Description: Está classe represnta o formulario para o calculo de referencia
 * de Manifestação técnica de grau de impacto ambiental .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Helton Leite, Daniel Pires Martins
 * @version 1.0
 */

@Entity
@Table(name = "f_impactoambiental")
public class ImpactoAmbiental {

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private int pkImpactoAmbiental;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkRequerente")
	private Pessoa requerente;

	/**
	 * Identificador do tipo de Empreendimento informado.
	 */

	private Integer tipoEmpreendimento;

	/**
	 * Valor do Empreendimento.
	 */

	private Double valorInvestimento;

	/**
	 * Número do processo..
	 */

	@Column(length = 80)
	private String numeroProcesso;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCadastro;

	@Column(length = 100)
	private String nomeRequerente;

	@Column(length = 20)
	private String idRequerente;

	private Double questaoA1 = 0d;
	private Double questaoA2 = 0d;
	private Double questaoA3 = 0d;
	private Double questaoA4 = 0d;
	private Double questaoA5 = 0d;
	private Double questaoB1_1 = 0d;
	private Double questaoB1_2 = 0d;
	private Double questaoB2 = 0d;
	private Double questaoB3 = 0d;
	private Double questaoB3_1 = 0d;
	private Double questaoB3_2 = 0d;
	private Double questaoB3_3 = 0d;
	private Double questaoB3_4 = 0d;
	private Double questaoB3_5 = 0d;
	private Double questaoB3_6 = 0d;
	private Double questaoB4 = 0d;
	private Double questaoB4_1 = 0d;
	private Double questaoB4_2 = 0d;
	private Double questaoB4_3 = 0d;
	private Double questaoB4_4 = 0d;
	private Double questaoB4_5 = 0d;
	private Double questaoB5_1 = 0d;
	private Double questaoB5_1_1 = 0d;
	private Double questaoB5_1_2 = 0d;
	private Double questaoB5_1_3 = 0d;
	private Double questaoB5_1_4 = 0d;
	private Double questaoB5_1_5 = 0d;
	private Double questaoB5_1_6 = 0d;
	private Double questaoB5_1_7 = 0d;
	private Double questaoB5_2 = 0d;
	private Double questaoB5_2_1 = 0d;
	private Double questaoB5_2_2 = 0d;
	private Double questaoB5_2_3 = 0d;
	private Double questaoB5_2_4 = 0d;
	private Double questaoB5_2_5 = 0d;
	private Double questaoB5_2_6 = 0d;
	private Double questaoB5_3 = 0d;
	private Double questaoB6 = 0d;
	private Double questaoB6_1 = 0d;
	private Double questaoB6_2 = 0d;
	private Double questaoB6_2_1 = 0d;
	private Double questaoB6_2_2 = 0d;
	private Double questaoB6_2_3 = 0d;
	private Double questaoB6_2_4 = 0d;
	private Double questaoB6_2_5 = 0d;
	private Double questaoB6_2_6 = 0d;
	private Double questaoB6_3 = 0d;
	private Double questaoB6_3_1 = 0d;
	private Double questaoB6_3_2 = 0d;
	private Double questaoB7 = 0d;
	private Double questaoC1 = 0d;
	private Double questaoC2_1 = 0d;
	private Double questaoC2_2 = 0d;
	private Double questaoC2_3 = 0d;
	private Double questaoC2_4 = 0d;
	private Double questaoC2_5 = 0d;
	private Double questaoD1_1 = 0d;
	private Double questaoD1_2 = 0d;

	/**
	 * @return the pkImpactoAmbiental
	 */
	public int getPkImpactoAmbiental() {
		return pkImpactoAmbiental;
	}

	/**
	 * @param pkImpactoAmbiental
	 *            the pkImpactoAmbiental to set
	 */
	public void setPkImpactoAmbiental(int pkImpactoAmbiental) {
		this.pkImpactoAmbiental = pkImpactoAmbiental;
	}

	/**
	 * @return the pessoa
	 */
	public Pessoa getPessoa() {
		return pessoa;
	}

	/**
	 * @param pessoa
	 *            the pessoa to set
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public void setRequerente(Pessoa requerente) {
		this.requerente = requerente;
	}

	public Pessoa getRequerente() {
		return requerente;
	}

	/**
	 * @return the valorInvestimento
	 */
	public Double getValorInvestimento() {
		return valorInvestimento;
	}

	/**
	 * @param valorInvestimento
	 *            the valorInvestimento to set
	 */
	public void setValorInvestimento(Double valorInvestimento) {
		this.valorInvestimento = valorInvestimento;
	}

	/**
	 * @return the numeroProcesso
	 */
	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	/**
	 * @param numeroProcesso
	 *            the numeroProcesso to set
	 */
	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

	/**
	 * @return the dataCadastro
	 */
	public Date getDataCadastro() {
		return dataCadastro;
	}

	/**
	 * @param dataCadastro
	 *            the dataCadastro to set
	 */
	public void setDataCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	/**
	 * @return the questaoA1
	 */
	public Double getQuestaoA1() {
		return questaoA1;
	}

	/**
	 * @param questaoA1
	 *            the questaoA1 to set
	 */
	public void setQuestaoA1(Double questaoA1) {
		this.questaoA1 = questaoA1;
	}

	/**
	 * @return the questaoA2
	 */
	public Double getQuestaoA2() {
		return questaoA2;
	}

	/**
	 * @param questaoA2
	 *            the questaoA2 to set
	 */
	public void setQuestaoA2(Double questaoA2) {
		this.questaoA2 = questaoA2;
	}

	/**
	 * @return the questaoA3
	 */
	public Double getQuestaoA3() {
		return questaoA3;
	}

	/**
	 * @param questaoA3
	 *            the questaoA3 to set
	 */
	public void setQuestaoA3(Double questaoA3) {
		this.questaoA3 = questaoA3;
	}

	/**
	 * @return the questaoA4
	 */
	public Double getQuestaoA4() {
		return questaoA4;
	}

	/**
	 * @param questaoA4
	 *            the questaoA4 to set
	 */
	public void setQuestaoA4(Double questaoA4) {
		this.questaoA4 = questaoA4;
	}

	/**
	 * @return the questaoA5
	 */
	public Double getQuestaoA5() {
		return questaoA5;
	}

	/**
	 * @param questaoA5
	 *            the questaoA5 to set
	 */
	public void setQuestaoA5(Double questaoA5) {
		this.questaoA5 = questaoA5;
	}

	/**
	 * @return the questaoB1_1
	 */
	public Double getQuestaoB1_1() {
		return questaoB1_1;
	}

	/**
	 * @param questaoB1_1
	 *            the questaoB1_1 to set
	 */
	public void setQuestaoB1_1(Double questaoB1_1) {
		this.questaoB1_1 = questaoB1_1;
	}

	/**
	 * @return the questaoB1_2
	 */
	public Double getQuestaoB1_2() {
		return questaoB1_2;
	}

	/**
	 * @param questaoB1_2
	 *            the questaoB1_2 to set
	 */
	public void setQuestaoB1_2(Double questaoB1_2) {
		this.questaoB1_2 = questaoB1_2;
	}

	/**
	 * @return the questaoB2
	 */
	public Double getQuestaoB2() {
		return questaoB2;
	}

	/**
	 * @param questaoB2
	 *            the questaoB2 to set
	 */
	public void setQuestaoB2(Double questaoB2) {
		this.questaoB2 = questaoB2;
	}

	/**
	 * @return the questaoB3
	 */
	public Double getQuestaoB3() {
		return questaoB3;
	}

	/**
	 * @param questaoB3
	 *            the questaoB3 to set
	 */
	public void setQuestaoB3(Double questaoB3) {
		this.questaoB3 = questaoB3;
	}

	public Double getQuestaoB3_1() {
		return questaoB3_1;
	}

	public void setQuestaoB3_1(Double questaoB3_1) {
		this.questaoB3_1 = questaoB3_1;
	}

	public Double getQuestaoB3_2() {
		return questaoB3_2;
	}

	public void setQuestaoB3_2(Double questaoB3_2) {
		this.questaoB3_2 = questaoB3_2;
	}

	public Double getQuestaoB3_3() {
		return questaoB3_3;
	}

	public void setQuestaoB3_3(Double questaoB3_3) {
		this.questaoB3_3 = questaoB3_3;
	}

	public Double getQuestaoB3_4() {
		return questaoB3_4;
	}

	public void setQuestaoB3_4(Double questaoB3_4) {
		this.questaoB3_4 = questaoB3_4;
	}

	public Double getQuestaoB3_5() {
		return questaoB3_5;
	}

	public void setQuestaoB3_5(Double questaoB3_5) {
		this.questaoB3_5 = questaoB3_5;
	}

	public Double getQuestaoB3_6() {
		return questaoB3_6;
	}

	public void setQuestaoB3_6(Double questaoB3_6) {
		this.questaoB3_6 = questaoB3_6;
	}

	/**
	 * @return the questaoB4
	 */
	public Double getQuestaoB4() {
		return questaoB4;
	}

	/**
	 * @param questaoB4
	 *            the questaoB4 to set
	 */
	public void setQuestaoB4(Double questaoB4) {
		this.questaoB4 = questaoB4;
	}

	/**
	 * @return the questaoB4_1
	 */
	public Double getQuestaoB4_1() {
		return questaoB4_1;
	}

	/**
	 * @param questaoB4_1
	 *            the questaoB4_1 to set
	 */
	public void setQuestaoB4_1(Double questaoB4_1) {
		this.questaoB4_1 = questaoB4_1;
	}

	/**
	 * @return the questaoB4_2
	 */
	public Double getQuestaoB4_2() {
		return questaoB4_2;
	}

	/**
	 * @param questaoB4_2
	 *            the questaoB4_2 to set
	 */
	public void setQuestaoB4_2(Double questaoB4_2) {
		this.questaoB4_2 = questaoB4_2;
	}

	/**
	 * @return the questaoB4_3
	 */
	public Double getQuestaoB4_3() {
		return questaoB4_3;
	}

	/**
	 * @param questaoB4_3
	 *            the questaoB4_3 to set
	 */
	public void setQuestaoB4_3(Double questaoB4_3) {
		this.questaoB4_3 = questaoB4_3;
	}

	/**
	 * @return the questaoB4_4
	 */
	public Double getQuestaoB4_4() {
		return questaoB4_4;
	}

	/**
	 * @param questaoB4_4
	 *            the questaoB4_4 to set
	 */
	public void setQuestaoB4_4(Double questaoB4_4) {
		this.questaoB4_4 = questaoB4_4;
	}

	/**
	 * @return the questaoB4_5
	 */
	public Double getQuestaoB4_5() {
		return questaoB4_5;
	}

	/**
	 * @param questaoB4_5
	 *            the questaoB4_5 to set
	 */
	public void setQuestaoB4_5(Double questaoB4_5) {
		this.questaoB4_5 = questaoB4_5;
	}

	/**
	 * @return the questaoB5_1
	 */
	public Double getQuestaoB5_1() {
		return questaoB5_1;
	}

	/**
	 * @param questaoB5_1
	 *            the questaoB5_1 to set
	 */
	public void setQuestaoB5_1(Double questaoB5_1) {
		this.questaoB5_1 = questaoB5_1;
	}

	/**
	 * @return the questaoB5_1_1
	 */
	public Double getQuestaoB5_1_1() {
		return questaoB5_1_1;
	}

	/**
	 * @param questaoB5_1_1
	 *            the questaoB5_1_1 to set
	 */
	public void setQuestaoB5_1_1(Double questaoB5_1_1) {
		this.questaoB5_1_1 = questaoB5_1_1;
	}

	/**
	 * @return the questaoB5_1_2
	 */
	public Double getQuestaoB5_1_2() {
		return questaoB5_1_2;
	}

	/**
	 * @param questaoB5_1_2
	 *            the questaoB5_1_2 to set
	 */
	public void setQuestaoB5_1_2(Double questaoB5_1_2) {
		this.questaoB5_1_2 = questaoB5_1_2;
	}

	/**
	 * @return the questaoB5_1_3
	 */
	public Double getQuestaoB5_1_3() {
		return questaoB5_1_3;
	}

	/**
	 * @param questaoB5_1_3
	 *            the questaoB5_1_3 to set
	 */
	public void setQuestaoB5_1_3(Double questaoB5_1_3) {
		this.questaoB5_1_3 = questaoB5_1_3;
	}

	/**
	 * @return the questaoB5_1_4
	 */
	public Double getQuestaoB5_1_4() {
		return questaoB5_1_4;
	}

	/**
	 * @param questaoB5_1_4
	 *            the questaoB5_1_4 to set
	 */
	public void setQuestaoB5_1_4(Double questaoB5_1_4) {
		this.questaoB5_1_4 = questaoB5_1_4;
	}

	/**
	 * @return the questaoB5_1_5
	 */
	public Double getQuestaoB5_1_5() {
		return questaoB5_1_5;
	}

	/**
	 * @param questaoB5_1_5
	 *            the questaoB5_1_5 to set
	 */
	public void setQuestaoB5_1_5(Double questaoB5_1_5) {
		this.questaoB5_1_5 = questaoB5_1_5;
	}

	/**
	 * @return the questaoB5_1_6
	 */
	public Double getQuestaoB5_1_6() {
		return questaoB5_1_6;
	}

	/**
	 * @param questaoB5_1_6
	 *            the questaoB5_1_6 to set
	 */
	public void setQuestaoB5_1_6(Double questaoB5_1_6) {
		this.questaoB5_1_6 = questaoB5_1_6;
	}

	/**
	 * @return the questaoB5_1_7
	 */
	public Double getQuestaoB5_1_7() {
		return questaoB5_1_7;
	}

	/**
	 * @param questaoB5_1_7
	 *            the questaoB5_1_7 to set
	 */
	public void setQuestaoB5_1_7(Double questaoB5_1_7) {
		this.questaoB5_1_7 = questaoB5_1_7;
	}

	/**
	 * @return the questaoB5_2
	 */
	public Double getQuestaoB5_2() {
		return questaoB5_2;
	}

	/**
	 * @param questaoB5_2
	 *            the questaoB5_2 to set
	 */
	public void setQuestaoB5_2(Double questaoB5_2) {
		this.questaoB5_2 = questaoB5_2;
	}

	/**
	 * @return the questaoB5_3
	 */
	public Double getQuestaoB5_3() {
		return questaoB5_3;
	}

	/**
	 * @param questaoB5_3
	 *            the questaoB5_3 to set
	 */
	public void setQuestaoB5_3(Double questaoB5_3) {
		this.questaoB5_3 = questaoB5_3;
	}

	/**
	 * @return the questaoB6_1
	 */
	public Double getQuestaoB6_1() {
		return questaoB6_1;
	}

	/**
	 * @param questaoB6_1
	 *            the questaoB6_1 to set
	 */
	public void setQuestaoB6_1(Double questaoB6_1) {
		this.questaoB6_1 = questaoB6_1;
	}

	/**
	 * @return the questaoB6_2
	 */
	public Double getQuestaoB6_2() {
		return questaoB6_2;
	}

	/**
	 * @param questaoB6_2
	 *            the questaoB6_2 to set
	 */
	public void setQuestaoB6_2(Double questaoB6_2) {
		this.questaoB6_2 = questaoB6_2;
	}

	/**
	 * @return the questaoB6_2_1
	 */
	public Double getQuestaoB6_2_1() {
		return questaoB6_2_1;
	}

	/**
	 * @param questaoB6_2_1
	 *            the questaoB6_2_1 to set
	 */
	public void setQuestaoB6_2_1(Double questaoB6_2_1) {
		this.questaoB6_2_1 = questaoB6_2_1;
	}

	/**
	 * @return the questaoB6_2_2
	 */
	public Double getQuestaoB6_2_2() {
		return questaoB6_2_2;
	}

	/**
	 * @param questaoB6_2_2
	 *            the questaoB6_2_2 to set
	 */
	public void setQuestaoB6_2_2(Double questaoB6_2_2) {
		this.questaoB6_2_2 = questaoB6_2_2;
	}

	/**
	 * @return the questaoB6_2_3
	 */
	public Double getQuestaoB6_2_3() {
		return questaoB6_2_3;
	}

	/**
	 * @param questaoB6_2_3
	 *            the questaoB6_2_3 to set
	 */
	public void setQuestaoB6_2_3(Double questaoB6_2_3) {
		this.questaoB6_2_3 = questaoB6_2_3;
	}

	/**
	 * @return the questaoB6_2_4
	 */
	public Double getQuestaoB6_2_4() {
		return questaoB6_2_4;
	}

	/**
	 * @param questaoB6_2_4
	 *            the questaoB6_2_4 to set
	 */
	public void setQuestaoB6_2_4(Double questaoB6_2_4) {
		this.questaoB6_2_4 = questaoB6_2_4;
	}

	/**
	 * @return the questaoB6_2_5
	 */
	public Double getQuestaoB6_2_5() {
		return questaoB6_2_5;
	}

	/**
	 * @param questaoB6_2_5
	 *            the questaoB6_2_5 to set
	 */
	public void setQuestaoB6_2_5(Double questaoB6_2_5) {
		this.questaoB6_2_5 = questaoB6_2_5;
	}

	/**
	 * @return the questaoB6_2_6
	 */
	public Double getQuestaoB6_2_6() {
		return questaoB6_2_6;
	}

	/**
	 * @param questaoB6_2_6
	 *            the questaoB6_2_6 to set
	 */
	public void setQuestaoB6_2_6(Double questaoB6_2_6) {
		this.questaoB6_2_6 = questaoB6_2_6;
	}

	/**
	 * @return the questaoB6_3
	 */
	public Double getQuestaoB6_3() {
		return questaoB6_3;
	}

	/**
	 * @param questaoB6_3
	 *            the questaoB6_3 to set
	 */
	public void setQuestaoB6_3(Double questaoB6_3) {
		this.questaoB6_3 = questaoB6_3;
	}

	/**
	 * @return the questaoB6_3_1
	 */
	public Double getQuestaoB6_3_1() {
		return questaoB6_3_1;
	}

	/**
	 * @param questaoB6_3_1
	 *            the questaoB6_3_1 to set
	 */
	public void setQuestaoB6_3_1(Double questaoB6_3_1) {
		this.questaoB6_3_1 = questaoB6_3_1;
	}

	/**
	 * @return the questaoB6_3_2
	 */
	public Double getQuestaoB6_3_2() {
		return questaoB6_3_2;
	}

	/**
	 * @param questaoB6_3_2
	 *            the questaoB6_3_2 to set
	 */
	public void setQuestaoB6_3_2(Double questaoB6_3_2) {
		this.questaoB6_3_2 = questaoB6_3_2;
	}

	/**
	 * @return the questaoB7
	 */
	public Double getQuestaoB7() {
		return questaoB7;
	}

	/**
	 * @param questaoB7
	 *            the questaoB7 to set
	 */
	public void setQuestaoB7(Double questaoB7) {
		this.questaoB7 = questaoB7;
	}

	/**
	 * @return the questaoC1
	 */
	public Double getQuestaoC1() {
		return questaoC1;
	}

	/**
	 * @param questaoC1
	 *            the questaoC1 to set
	 */
	public void setQuestaoC1(Double questaoC1) {
		this.questaoC1 = questaoC1;
	}

	/**
	 * @return the questaoC2_1
	 */
	public Double getQuestaoC2_1() {
		return questaoC2_1;
	}

	/**
	 * @param questaoC2_1
	 *            the questaoC2_1 to set
	 */
	public void setQuestaoC2_1(Double questaoC2_1) {
		this.questaoC2_1 = questaoC2_1;
	}

	/**
	 * @return the questaoC2_2
	 */
	public Double getQuestaoC2_2() {
		return questaoC2_2;
	}

	/**
	 * @param questaoC2_2
	 *            the questaoC2_2 to set
	 */
	public void setQuestaoC2_2(Double questaoC2_2) {
		this.questaoC2_2 = questaoC2_2;
	}

	/**
	 * @return the questaoC2_3
	 */
	public Double getQuestaoC2_3() {
		return questaoC2_3;
	}

	/**
	 * @param questaoC2_3
	 *            the questaoC2_3 to set
	 */
	public void setQuestaoC2_3(Double questaoC2_3) {
		this.questaoC2_3 = questaoC2_3;
	}

	/**
	 * @return the questaoC2_4
	 */
	public Double getQuestaoC2_4() {
		return questaoC2_4;
	}

	/**
	 * @param questaoC2_4
	 *            the questaoC2_4 to set
	 */
	public void setQuestaoC2_4(Double questaoC2_4) {
		this.questaoC2_4 = questaoC2_4;
	}

	/**
	 * @return the questaoC2_5
	 */
	public Double getQuestaoC2_5() {
		return questaoC2_5;
	}

	/**
	 * @param questaoC2_5
	 *            the questaoC2_5 to set
	 */
	public void setQuestaoC2_5(Double questaoC2_5) {
		this.questaoC2_5 = questaoC2_5;
	}

	/**
	 * @return the questaoD1_1
	 */
	public Double getQuestaoD1_1() {
		return questaoD1_1;
	}

	/**
	 * @param questaoD1_1
	 *            the questaoD1_1 to set
	 */
	public void setQuestaoD1_1(Double questaoD1_1) {
		this.questaoD1_1 = questaoD1_1;
	}

	/**
	 * @return the questaoD1_2
	 */
	public Double getQuestaoD1_2() {
		return questaoD1_2;
	}

	/**
	 * @param questaoD1_2
	 *            the questaoD1_2 to set
	 */
	public void setQuestaoD1_2(Double questaoD1_2) {
		this.questaoD1_2 = questaoD1_2;
	}

	/**
	 * @return the questaoB5_2_1
	 */
	public Double getQuestaoB5_2_1() {
		return questaoB5_2_1;
	}

	/**
	 * @param questaoB5_2_1
	 *            the questaoB5_2_1 to set
	 */
	public void setQuestaoB5_2_1(Double questaoB5_2_1) {
		this.questaoB5_2_1 = questaoB5_2_1;
	}

	/**
	 * @return the questaoB5_2_2
	 */
	public Double getQuestaoB5_2_2() {
		return questaoB5_2_2;
	}

	/**
	 * @param questaoB5_2_2
	 *            the questaoB5_2_2 to set
	 */
	public void setQuestaoB5_2_2(Double questaoB5_2_2) {
		this.questaoB5_2_2 = questaoB5_2_2;
	}

	/**
	 * @return the questaoB5_2_3
	 */
	public Double getQuestaoB5_2_3() {
		return questaoB5_2_3;
	}

	/**
	 * @param questaoB5_2_3
	 *            the questaoB5_2_3 to set
	 */
	public void setQuestaoB5_2_3(Double questaoB5_2_3) {
		this.questaoB5_2_3 = questaoB5_2_3;
	}

	/**
	 * @return the questaoB5_2_4
	 */
	public Double getQuestaoB5_2_4() {
		return questaoB5_2_4;
	}

	/**
	 * @param questaoB5_2_4
	 *            the questaoB5_2_4 to set
	 */
	public void setQuestaoB5_2_4(Double questaoB5_2_4) {
		this.questaoB5_2_4 = questaoB5_2_4;
	}

	/**
	 * @return the questaoB5_2_5
	 */
	public Double getQuestaoB5_2_5() {
		return questaoB5_2_5;
	}

	/**
	 * @param questaoB5_2_5
	 *            the questaoB5_2_5 to set
	 */
	public void setQuestaoB5_2_5(Double questaoB5_2_5) {
		this.questaoB5_2_5 = questaoB5_2_5;
	}

	/**
	 * @return the questaoB5_2_6
	 */
	public Double getQuestaoB5_2_6() {
		return questaoB5_2_6;
	}

	/**
	 * @param questaoB5_2_6
	 *            the questaoB5_2_6 to set
	 */
	public void setQuestaoB5_2_6(Double questaoB5_2_6) {
		this.questaoB5_2_6 = questaoB5_2_6;
	}

	/**
	 * @param tipoEmpreendimento
	 *            the tipoEmpreendimento to set
	 */
	public void setTipoEmpreendimento(Integer tipoEmpreendimento) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	/**
	 * @return the tipoEmpreendimento
	 */
	public Integer getTipoEmpreendimento() {
		return tipoEmpreendimento;
	}

	/**
	 * @return the questaoB6
	 */
	public Double getQuestaoB6() {
		return questaoB6;
	}

	/**
	 * @param questaoB6
	 *            the questaoB6 to set
	 */
	public void setQuestaoB6(Double questaoB6) {
		this.questaoB6 = questaoB6;
	}

	/**
	 * @return the nomeRequerente
	 */
	public String getNomeRequerente() {
		return nomeRequerente;
	}

	/**
	 * @param nomeRequerente
	 *            the nomeRequerente to set
	 */
	public void setNomeRequerente(String nomeRequerente) {
		this.nomeRequerente = nomeRequerente;
	}

	/**
	 * @return the idRequerente
	 */
	public String getIdRequerente() {
		return idRequerente;
	}

	/**
	 * @param idRequerente
	 *            the idRequerente to set
	 */
	public void setIdRequerente(String idRequerente) {
		this.idRequerente = idRequerente;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkImpactoAmbiental = [" + this.pkImpactoAmbiental
				+ "], tipoEmpreendimento = [" + this.tipoEmpreendimento
				+ "], valorInvestimento = [" + this.valorInvestimento
				+ "], numeroProcesso = [" + this.numeroProcesso
				+ "], questaoA1 = [" + this.questaoA1 + "], questaoA2 = ["
				+ this.questaoA2 + "], questaoA3 = [" + this.questaoA3
				+ "], questaoA4 = [" + this.questaoA4 + "], questaoA5 = ["
				+ this.questaoA5 + "], questaoB1_1 = [" + this.questaoB1_1
				+ "], questaoB1_2 = [" + this.questaoB1_2 + "], questaoB2 = ["
				+ this.questaoB2 + "], questaoB3 = [" + this.questaoB3
				+ "], questaoB4 = [" + this.questaoB4 + "], questaoB5_1 = ["
				+ this.questaoB5_1 + "], questaoB5_2 = [" + this.questaoB5_2
				+ "], questaoB5_3 = [" + this.questaoB5_3
				+ "], questaoB6_1 = [" + this.questaoB6_1
				+ "], questaoB6_2 = [" + this.questaoB6_2
				+ "], questaoB6_3 = [" + this.questaoB6_3 + "], questaoB7 = ["
				+ this.questaoB7 + "], questaoC1 = [" + this.questaoC1
				+ "], questaoC2_1 = [" + this.questaoC2_1
				+ "], questaoC2_2 = [" + this.questaoC2_2
				+ "], questaoC2_3 = [" + this.questaoC2_3
				+ "], questaoC2_4 = [" + this.questaoC2_4
				+ "], questaoC2_5 = [" + this.questaoC2_5
				+ "], questaoD1_1 = [" + this.questaoD1_1
				+ "], questaoD1_2 = [" + this.questaoD1_2 + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ImpactoAmbiental> findAll() {
		String order[] = { "" };
		return QueryUtil.<ImpactoAmbiental> findAll(ImpactoAmbiental.class,
				order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<ImpactoAmbiental> findAll(Filter filter) {
		return new PageIterator<ImpactoAmbiental>(ImpactoAmbiental.class,
				filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ImpactoAmbiental
	 */
	public static ImpactoAmbiental findByPrimaryKey(Integer pk) {
		return QueryUtil.find(ImpactoAmbiental.class, pk);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param filter
	 *            Filter Identificador do objeto.
	 * @return ImpactoAmbiental
	 */
	public static ImpactoAmbiental findByPrimaryKey(Filter filter) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		if (parametros != null && parametros.get("pkImpactoAmbiental") != null) {
			Integer pk = (Integer) parametros.get("pkImpactoAmbiental")
					.getValue();
			return QueryUtil.find(ImpactoAmbiental.class, pk);
		} else {
			Log
					.error("[IMPACTO AMBIENTAL] Chave primária do Impacto Ambiental esperado.");
			return null;
		}
	}

	/**
	 * Retorna as Manifestações de Grau de Impacto Ambiental que atendem aos
	 * filtros passados por parametros
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<ImpactoAmbiental> findAllPlus(Filter filter) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		FilterCriteria requerente = parameters.get("requerente");
		FilterCriteria tipoIdentificacao = parameters.get("tipoIdentificacao");
		parameters.remove("tipoIdentificacao");
		FilterCriteria spi = parameters.get("numeroProcesso");
		FilterCriteria cpf = parameters.get("cpf");
		FilterCriteria cnpj = parameters.get("cnpj");
		FilterCriteria tipoEmpreendimento = parameters
				.get("tipoEmpreendimento");
		FilterCriteria tecnico = parameters.get("tecnico");

		String qry = "Select impact From ImpactoAmbiental impact  ";

		boolean where = false;

		/**
		 * FARA A CONSULTA DO REQUERENTE DEPENDENDO DO TIPO SELECIONADO (CPF) OU
		 * (CNPJ) *
		 */
		if (tipoIdentificacao != null
				&& tipoIdentificacao.getValue().equals("cpf") && cpf != null
				&& !cpf.getValue().equals("")) {
			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " Exists ( Select pf From PessoaFisica pf Where pf.cpf = :cpf and pf.pkPessoa = impact.requerente.pkPessoa) ";
		} else if (tipoIdentificacao != null
				&& tipoIdentificacao.getValue().equals("cnpj") && cnpj != null
				&& !cnpj.getValue().equals("")) {
			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " Exists (Select pj From PessoaJuridica pj Where pj.cnpj = :cnpj and pj.pkPessoa = impact.requerente.pkPessoa) ";
		}

		/** Pesquisa pelo numero spi (esta utilizando o atributo numeroProcesso */
		if ((spi != null) && (!spi.getValue().equals(""))) {
			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( impact.numeroProcesso = :numeroProcesso )";
		}

		/**
		 * Pesquisa pelo Tipo de Empreendimento (Obra Linear, Supressão Vegetal
		 * ou Outros)
		 */
		if ((tipoEmpreendimento != null)
				&& (!tipoEmpreendimento.getValue().equals(""))) {
			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( impact.tipoEmpreendimento = :tipoEmpreendimento )";
		}

		/**
		 * Pesquisa pelo Tecnico Responsavel Atual
		 */
		if ((tecnico != null) && (!tecnico.getValue().equals(""))) {
			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry
					+ " Exists (Select pf "
					+ " From PessoaFisica pf "
					+ " Where UPPER(pf.nome) like UPPER(CONCAT(CONCAT(\'%\',:tecnico),\'%\'))  " +
							" And pf.pkPessoa = impact.pessoa.pkPessoa) ";
		}

		/**
		 * Pesquisa pelo Requerente
		 */
		if (requerente != null && !requerente.getValue().equals("")) {
			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry
					+ " ( UPPER(impact.nomeRequerente) like UPPER(CONCAT(CONCAT(\'%\',:requerente),\'%\'))  "
					+ "  OR Exists (Select pf "
					+ " From PessoaFisica pf "
					+ " Where UPPER(pf.nome) like UPPER(CONCAT(CONCAT(\'%\',:requerente),\'%\')) "
					+ " And pf.pkPessoa = impact.requerente.pkPessoa) "
					+ " OR Exists (Select pj "
					+ " From PessoaJuridica pj "
					+ " Where UPPER(pj.razaoSocial) like UPPER(CONCAT(CONCAT(\'%\',:requerente),\'%\')) "
					+ " And pj.pkPessoa = impact.requerente.pkPessoa) )";
		}

		return new PageIterator<ImpactoAmbiental>(ImpactoAmbiental.class,
				filter, qry, "impact");
	}

}
