package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
 * Title: Model de representação da entidade Apuracao.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa o pagamento de uma ou mais TMFs do tipo
 * pós-pagas no periodo. .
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
 * @see TMF
 * @see Caf
 */
@Entity
@Table(name = "f_Apuracao")
@NamedQueries( {
		@NamedQuery(name = "findAllApuracao", query = "Select a From Apuracao a Order By a.dataInicio"),
		@NamedQuery(name = "findApuracaoByPeriodo", query = "Select a From Apuracao a Where a.dataInicio = :dataInicio and a.dataFim = :dataFim ") })
public class Apuracao  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2757575747372987928L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkApuracao;

	/**
	 * Data de inicio do periodo de apuracao.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicio;

	/**
	 * Data final do período de apuração..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataFim;

	@Enumerated(EnumType.ORDINAL)
	private StatusPagamento statusPagamento;
	/**
	 * Status do pagamento da Apuracao.
	 */
	//private Integer statusPagamento;

	/**
	 * ENUM do Status de Pagamento
	 * @author Ronaldo
	 *
	 */
	public static enum StatusPagamento{
		PAGO("Pago"),
		NAO_PAGO("Não Pago");
		
		private String nome;
		
		private StatusPagamento(String nome){
			this.nome = nome;
		}
		
		public String getNome(){
			return this.nome;
		}
	}


	/**
	 * Status do pagamento da Apuracao.
	 */
	private Integer statusImpressao;

	/**
	 * Data da impressao da apuracao.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataImpressao;

	/**
	 * Data de emissao da apuracao.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissao;

	/**
	 * Valor total de produtos para emissão da TMF.
	 */
	private Double valorTotalProdutos;

	/**
	 * Valor total do desconto para emissão da apuracao.
	 */
	private Double valorTotalDesconto;

	/**
	 * Valor total devido por essa apuracao
	 */
	private Double valorDevido;

	/**
	 * Data de pagamento da apuracao.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPagamento;

	/**
	 * Valor pago no DAEMS para essa arrecadacao
	 */
	private Double valorPago;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Caf.class)
	@JoinColumn(name = "fkCaf")
	private Caf caf;

	/**
	 * Data limite de pagamento da apuracao
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimento;

	/**
	 * Numero do DAEMS usado para pagar essa Apuracao
	 */
	private String numeroDAEMS;

	/**
	 * .
	 */
//	public static final int NAO_PAGO = 0;
//	/**
//	 * .
//	 */
//	public static final int PAGO = 1;

	/**
	 * .
	 */
	public static final int PENDENTE = 0;
	/**
	 * .
	 */
	public static final int IMPRESSO = 1;
	/**
	 * .
	 */
	public static final int CANCELADO = 2;

	/**
	 * Retorna o valor do pkApuracao.
	 * 
	 * @return Integer
	 */
	public Integer getPkApuracao() {
		return this.pkApuracao;
	}

	/**
	 * Define o valor do atributo pkApuracao.
	 * 
	 * @param pkApuracao
	 *            Integer
	 */
	public void setPkApuracao(Integer pkApuracao) {
		this.pkApuracao = pkApuracao;
	}

	/**
	 * Retorna o valor do dataInicio.
	 * 
	 * @return String
	 */
	public Date getDataInicio() {
		return this.dataInicio;
	}

	/**
	 * Define o valor do atributo dataInicio.
	 * 
	 * @param dataInicio
	 *            String
	 */
	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	/**
	 * Retorna o valor do dataFim.
	 * 
	 * @return String
	 */
	public Date getDataFim() {
		return this.dataFim;
	}

	/**
	 * Define o valor do atributo dataFim.
	 * 
	 * @param dataFim
	 *            String
	 */
	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}

	/**
	 * Retorna o valor do statusPagamento.
	 * 
	 * @return Integer
	 */
	public StatusPagamento getStatusPagamento() {
		return this.statusPagamento;
	}

	/**
	 * Define o valor do atributo statusPagamento.
	 * 
	 * @param statusPagamento
	 *            Integer
	 */
	public void setStatusPagamento(StatusPagamento statusPagamento) {
		this.statusPagamento = statusPagamento;
	}
	
	@SuppressWarnings("static-access")
	public void setStatusPagamento(Integer indiceStatusPagamento) {
		if(indiceStatusPagamento == 0) {
			this.statusPagamento = this.statusPagamento.PAGO;
		} else {
			this.statusPagamento = this.statusPagamento.NAO_PAGO;
		}
	}

	/**
	 * Retorna o valor do dataImpressao.
	 * 
	 * @return Integer
	 */
	public Date getDataImpressao() {
		return this.dataImpressao;
	}

	/**
	 * Define o valor do atributo dataImpressao.
	 * 
	 * @param dataImpressao
	 *            Integer
	 */
	public void setDataImpressao(Date dataImpressao) {
		this.dataImpressao = dataImpressao;
	}

	/**
	 * Retorna o valor do dataEmissao.
	 * 
	 * @return String
	 */
	public Date getDataEmissao() {
		return this.dataEmissao;
	}

	/**
	 * Define o valor do atributo dataEmissao.
	 * 
	 * @param dataEmissao
	 *            String
	 */
	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	/**
	 * Retorna o valor do valorTotalProdutos.
	 * 
	 * @return Float
	 */
	public Double getValorTotalProdutos() {
		return this.valorTotalProdutos;
	}

	/**
	 * Define o valor do atributo valorTotalProdutos.
	 * 
	 * @param valorTotalProdutos
	 *            Float
	 */
	public void setValorTotalProdutos(Double valorTotalProdutos) {
		this.valorTotalProdutos = valorTotalProdutos;
	}

	/**
	 * Retorna o valor do valorTotalDesconto.
	 * 
	 * @return Float
	 */
	public Double getValorTotalDesconto() {
		return this.valorTotalDesconto;
	}

	/**
	 * Define o valor do atributo valorTotalDesconto.
	 * 
	 * @param valorTotalDesconto
	 *            Float
	 */
	public void setValorTotalDesconto(Double valorTotalDesconto) {
		this.valorTotalDesconto = valorTotalDesconto;
	}

	/**
	 * Retorna o valor do dataPagamento.
	 * 
	 * @return String
	 */
	public Date getDataPagamento() {
		return this.dataPagamento;
	}

	/**
	 * Define o valor do atributo dataPagamento.
	 * 
	 * @param dataPagamento
	 *            String
	 */
	public void setDataPagamento(Date dataPagamento) {
		this.dataPagamento = dataPagamento;
	}

	/**
	 * Define o valor do atributo/objeto caf.
	 * 
	 * @param caf
	 *            Caf
	 */
	public void setCaf(Caf caf) {
		this.caf = caf;
	}

	/**
	 * Retorna o valor do objeto caf.
	 * 
	 * @return Caf
	 */
	public Caf getCaf() {
		return this.caf;
	}

	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	public Date getDataVencimento() {
		return dataVencimento;
	}

	public void setValorDevido(Double valorDevido) {
		this.valorDevido = valorDevido;
	}

	public Double getValorDevido() {
		return valorDevido;
	}

	public void setValorPago(Double valorPago) {
		this.valorPago = valorPago;
	}

	public Double getValorPago() {
		return valorPago;
	}

	public void setNumeroDAEMS(String numeroDAEMS) {
		this.numeroDAEMS = numeroDAEMS;
	}

	public String getNumeroDAEMS() {
		return numeroDAEMS;
	}

	public Integer getStatusImpressao() {
		return statusImpressao;
	}

	public void setStatusImpressao(Integer statusImpressao) {
		this.statusImpressao = statusImpressao;
	}

	public String getValorStatusImpressao() {
		String valorStatusImpressao = null;
		switch (this.statusImpressao.intValue()) {
		case 0: {
			valorStatusImpressao = "PENDENTE";
			break;
		}
		case 1: {
			valorStatusImpressao = "IMPRESSO";
			break;
		}
		case 2: {
			valorStatusImpressao = "CANCELADA";
			break;
		}
		}

		return valorStatusImpressao;
	}

/*** Comentei aqui pois agora esta sendo utilizado Enum para o StatusPagamento
//	public String getValorStatusPagamento() {
//		String valorStatusPagamento = null;
//		switch (this.statusPagamento.intValue()) {
//		case 0: {
//			valorStatusPagamento = "NÃO PAGO";
//			break;
//		}
//		case 1: {
//			valorStatusPagamento = "PAGO";
//			break;
//		}
//		}
//		return valorStatusPagamento;
//
//	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkApuracao = [" + this.pkApuracao + "], dataInicio = ["
				+ this.dataInicio + "], dataFim = [" + this.dataFim
				+ "], statusPagamento = [" + this.statusPagamento
				+ "], dataImpressao = [" + this.dataImpressao
				+ "], dataEmissao = [" + this.dataEmissao
				+ "], valorTotalProdutos = [" + this.valorTotalProdutos
				+ "], valorTotalDesconto = [" + this.valorTotalDesconto
				+ "], dataPagamento = [" + this.dataPagamento + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Apuracao> findAll() {
		return QueryUtil.<Apuracao> getResultListFromNamedQuery(
				"findAllApuracao").listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Apuracao> findAll(Filter filter) {
		return new PageIterator<Apuracao>(Apuracao.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Apuracao
	 */
	public static Apuracao findByPrimaryKey(Integer pk) {
		return QueryUtil.<Apuracao> find(Apuracao.class, pk);
	}

	public static Apuracao findByPeriodo(Date dataInicio, Date dataFim) {
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("dataInicio", dataInicio);
		map.put("dataFim", dataFim);

		return QueryUtil.<Apuracao>getSingleResultFromNamedQuery("findApuracaoByPeriodo", map);
	}

}
