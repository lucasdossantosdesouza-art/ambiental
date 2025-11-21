package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Essa entidade representa o CAF (Cadastro de Atividade Florestal) da pessoa
 * física ou jurídica. .
 */

@Entity
@Table(name = "f_Caf")
@AttributeOverride(name = "id", column = @Column(name = "pkCaf"))
public class Caf extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2613998048459611682L;

	/**
	 * Códido utilizado para autenticação dos documentos emitidos pelo sistema.
	 */
	private String codigoSeguranca;

	/**
	 * Representa o status do CAF.
	 */
	private Integer status;

	/**
	 * Número do CAF. Valor gerado automaticamente pelo sistema, através de uma
	 * sequência..
	 */
	private String numero;

	/**
	 * Valor atual da taxa do CAF. Este campo é preenchido automaticamente ao
	 * fim do processo de solicitação ou alteração de CAF..
	 */
	private String valor;

	/**
	 * Data de registro do CAF. Este campo é preenchido automaticamente pelo
	 * sistema, com a data em que o CAF foi aprovado..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRegistro;

	/**
	 * Data de validade do CAF, gerada automaticamente pelo sistema através do
	 * cadastro ou revalidação do CAF. Cálculo: último dia útil do mês de março
	 * do ano seguinte à data da última revalidação (que é igual à data de
	 * registro, inicialmente)..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataValidade;

	/**
	 * Data da última revalidação do CAF. Campo necessário para calcular a
	 * próxima data de validade do CAF. Quando o CAF é solicitado, a data da
	 * última revalidação será igual à data de registro..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataUltimaRevalidacao;

	/**
	 * Representa o status da pessoa no processo de cadastramento do CAF onde a
	 * taxa foi paga, mas sua solicitação ainda não foi aprovada por um técnico
	 * da SEMA..
	 */

	public static final int PENDENTE = 0;

	/**
	 * Representa o status em que a pessoa está autorizada a acessar o sistema e
	 * realizar movimentações em suas contas correntes florestais.
	 */

	public static final int ATIVO = 1;

	/**
	 * Representa o status da pessoa no processo de cadastramento do CAF onde
	 * sua solicitação foi analisada por um técnico da SEMA, que identificou
	 * pendências. As pendências estarão listadas no processo que gerou o CAF..
	 */

	public static final int NOTIFICADO = 2;

	/**
	 * Representa o status da pessoa quando está suspensa temporariamente de
	 * suas atividades florestais. Neste status, a pessoa não tem permissão para
	 * acessar o sistema..
	 */

	public static final int SUSPENSO = 3;

	/**
	 * Representa o status da pessoa quando a data de validade de seu CAF
	 * expirou e não foi efetuada a revalidação.
	 */

	public static final int VENCIDO = 4;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * @return the pkCaf
	 */
	public Integer getPkCaf() {
		return this.id;
	}

	/**
	 * @param pkCaf
	 *            the pkCaf to set
	 */
	public void setPkCaf(Integer pkCaf) {
		this.id = pkCaf;
	}

	/**
	 * @return the codigoSeguranca
	 */
	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	/**
	 * @param codigoSeguranca
	 *            the codigoSeguranca to set
	 */
	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	/**
	 * @return the status
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * @param status
	 *            the status to set
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * @return the numero
	 */
	public String getNumero() {
		return numero;
	}

	/**
	 * @param numero
	 *            the numero to set
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}

	/**
	 * @return the valor
	 */
	public String getValor() {
		return valor;
	}

	/**
	 * @param valor
	 *            the valor to set
	 */
	public void setValor(String valor) {
		this.valor = valor;
	}

	/**
	 * @return the dataRegistro
	 */
	public Date getDataRegistro() {
		return dataRegistro;
	}

	/**
	 * @param dataRegistro
	 *            the dataRegistro to set
	 */
	public void setDataRegistro(Date dataRegistro) {
		this.dataRegistro = dataRegistro;
	}

	/**
	 * @return the dataValidade
	 */
	public Date getDataValidade() {
		return dataValidade;
	}

	/**
	 * @param dataValidade
	 *            the dataValidade to set
	 */
	public void setDataValidade(Date dataValidade) {
		this.dataValidade = dataValidade;
	}

	/**
	 * @return the dataUltimaRevalidacao
	 */
	public Date getDataUltimaRevalidacao() {
		return dataUltimaRevalidacao;
	}

	/**
	 * @param dataUltimaRevalidacao
	 *            the dataUltimaRevalidacao to set
	 */
	public void setDataUltimaRevalidacao(Date dataUltimaRevalidacao) {
		this.dataUltimaRevalidacao = dataUltimaRevalidacao;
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
}
