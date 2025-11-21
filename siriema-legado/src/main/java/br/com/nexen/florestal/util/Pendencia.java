package br.com.nexen.florestal.util;


/**
 * Essa classe representa um irreguladade, podendo ser de pagamento, vencimento
 * ou do IBAMA.<br>
 * 
 * @author Isis do Val
 */

public class Pendencia {

	private Integer tipo;

	private String descricao;

	/**
	 * Representa o status quando é uma irregularidade de PAGAMENTO.
	 */
	public static final int PAGAMENTO = 0;

	/**
	 * Representa o status quando é uma irregularidade de VENCIMENTO.
	 */
	public static final int VENCIMENTO = 1;

	/**
	 * Representa o status quando é uma irregularidade DO IBAMA.
	 */
	public static final int IBAMA = 2;

	/**
	 * Representa o status quando é uma irregularidade na entrega da
	 * documentação.
	 */
	public static final int DOCUMENTO = 3;

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Integer getTipo() {
		return tipo;
	}

	public void setTipo(Integer tipo) {
		this.tipo = tipo;
	}

}
