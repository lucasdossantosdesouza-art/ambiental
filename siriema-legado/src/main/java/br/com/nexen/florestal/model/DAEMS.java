package br.com.nexen.florestal.model;

import java.io.Serializable;

import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Essa classe representa um documento de arrecadação do estado.<br>
 * Ela define um construtor que recebe todos os campos necessários para a
 * geração de um DAEMS.
 * 
 * @author Ronaldo
 */

public class DAEMS implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5684167451237561583L;
	/**
	 * Pode ser qualquer identificado de pessoa física ou jurídica a pagar um
	 * DAEMS.<strong> CPF/CNPJ/IE </strong>
	 */
	private String id = "";
	/** Data do vencimento do DAEMS */
	private String vencimento = "";
	/** @todo verificar o que eh a referencia com a sefaz */
	private String referencia = "";
	/** Valor principal do DAEMS */
	private Double principal = null;
	/** Valor da multa no caso de atraso no pagamento */
	private Double multa = null;
	/** Valor dos juros pelo atraso do pagamento do DAEMS */
	private Double juros = null;
	/** Valor total a ser pago pelo DAEMS */
	private Double total = null;
	/**
	 * Array com as mensagens a serem impressas. Suporta no maximo 5 mensagens
	 * de 34 caracteres.
	 */
	private String[] msg = null;

	/**
	 * 
	 * @param id
	 *            Pode ser qualquer identificado de pessoa física ou jurídica a
	 *            pagar um DAEMS.<br>
	 *            CPF/CNPJ/IE
	 * @param vencimento
	 *            Data do vencimento do DAEMS
	 * @param referencia
	 * @param principal
	 *            Valor principal do DAEMS
	 * @param multa
	 *            Valor da multa no caso de atraso no pagamento
	 * @param juros
	 *            Valor dos juros pelo atraso do pagamento do DAEMS
	 * @param total
	 *            Valor total a ser pago pelo DAEMS
	 * @param msg
	 *            Array com as mensagens a serem impressas. Suporta no maximo 5
	 *            mensagens de 34 caracteres.
	 */
	public DAEMS(String id, String vencimento, String referencia,
			Double principal, Double multa, Double juros, Double total,
			String[] msg) {
		this.id = id;
		this.vencimento = vencimento;
		this.referencia = referencia;
		this.principal = principal;
		this.multa = multa;
		this.juros = juros;
		this.total = total;
		this.msg = msg;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Double getJuros() {
		return juros;
	}

	public void setJuros(Double juros) {
		this.juros = juros;
	}

	public String[] getMsg() {
		return msg;
	}

	public void setMsg(String[] msg) {
		this.msg = msg;
	}

	public Double getMulta() {
		return multa;
	}

	public void setMulta(Double multa) {
		this.multa = multa;
	}

	public Double getPrincipal() {
		return principal;
	}

	public void setPrincipal(Double principal) {
		this.principal = principal;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public String getVencimento() {
		return vencimento;
	}

	public void setVencimento(String vencimento) {
		this.vencimento = vencimento;
	}

	public static PageIterator<DAEMS> findAll(Filter filter) {
		return new PageIterator<DAEMS>(DAEMS.class, filter);
	}
}
