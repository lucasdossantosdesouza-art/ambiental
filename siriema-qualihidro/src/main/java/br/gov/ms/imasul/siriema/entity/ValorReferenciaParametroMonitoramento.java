package br.gov.ms.imasul.siriema.entity;

import java.text.DecimalFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.Operador;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Valores de Referência estabelecidos para conservação de determinado Padrão de Qualidade e que irão apoiar na definição dos resultados das Análises dos Parâmetros de Monitoramento.
 */
@Entity
@Table(name = "f_ValorReferenciaParametroMonitoramento")
@NamedQueries({
	@NamedQuery(name = "ValorReferenciaParametroMonitoramento.findAllByParametroMonitoramento", query = "Select a1 From ValorReferenciaParametroMonitoramento a1 Where a1.parametroMonitoramento = :parametroMonitoramento"),
	@NamedQuery(name = "ValorReferenciaParametroMonitoramento.findByParametroMonitoramentoMatriz", query = "Select a1 From ValorReferenciaParametroMonitoramento a1 Where a1.parametroMonitoramento = :parametroMonitoramento and a1.padraoQualidade = :padraoQualidade")
})
public class ValorReferenciaParametroMonitoramento extends BaseEntity {



	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Valor de Referência do Parâmetro de Monitoramento para este Padrão de Qualidade.
	 */
	private Double valorReferencia;

	/**
	 * Valor de Referência Mínimo do Parâmetro de Monitoramento para este Padrão de Qualidade.
	 */
	private Double valorReferenciaMinimo;

	/**
	 * Valor de Referência Máximo do Parâmetro de Monitoramento para este Padrão de Qualidade.
	 */
	private Double valorReferenciaMaximo;

	/**
	 * Operador utilizado para definição do Valor de Referência.
	 */
	@Column(name = "operador_id")
	@Enumerated(EnumType.ORDINAL)
	private Operador operador;

	/**
	 * Padrão de Qualidade referente ao Valor de Referência estabelecido para o Parâmetro de Monitoramento.
	 */
	@JoinColumn(name = "padraoQualidade_id")
	@ManyToOne(targetEntity = PadraoQualidade.class)
	private PadraoQualidade padraoQualidade;

	/**
	 * Parâmetro de Monitoramento para qual o Valor de Referência foi estabelecido.
	 */
	@JoinColumn(name = "parametroMonitoramento_id")
	@ManyToOne(targetEntity = ParametroMonitoramento.class)
	private ParametroMonitoramento parametroMonitoramento;

	@Transient
	private String valor;

	/**
	 *
	 */
	public Double getValorReferencia() {
		return this.valorReferencia;
	}

	public String getValor() {
		DecimalFormat f = new DecimalFormat("###,###,##0.00#####");
		String valorReferenciaF = null;

		if (valorReferencia != null)
			valorReferenciaF = f.format(valorReferencia);

		if (operador != null && operador.equals(Operador.ENTRE)) {
			String valorReferenciaMinimoF = f.format(valorReferenciaMinimo);
	        String valorReferenciaMaximoF = f.format(valorReferenciaMaximo);
			return valorReferenciaMinimoF + " a " + valorReferenciaMaximoF;
		}
		if (operador != null && operador.equals(Operador.IGUAL_A)) {
			return valorReferenciaF;
		}
		if (operador != null && operador.equals(Operador.MENOR_OU_IGUAL_A)) {
			return "&le; " + valorReferenciaF;
		}
		if (operador != null && operador.equals(Operador.MAIOR_OU_IGUAL_A)) {
			return "&ge; " + valorReferenciaF;
		}
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	/**
	 *
	 */
	public void setValorReferencia(Double valorReferencia) {
		this.valorReferencia = valorReferencia;
	}

	/**
	 *
	 */
	public Double getValorReferenciaMinimo() {
		return this.valorReferenciaMinimo;
	}

	/**
	 *
	 */
	public void setValorReferenciaMinimo(Double valorReferenciaMinimo) {
		this.valorReferenciaMinimo = valorReferenciaMinimo;
	}

	/**
	 *
	 */
	public Double getValorReferenciaMaximo() {
		return this.valorReferenciaMaximo;
	}

	/**
	 *
	 */
	public void setValorReferenciaMaximo(Double valorReferenciaMaximo) {
		this.valorReferenciaMaximo = valorReferenciaMaximo;
	}

	/**
	 *
	 */
	public Operador getOperador() {
		return this.operador;
	}

	/**
	 *
	 */
	public void setOperador(Operador operador) {
		this.operador = operador;
	}

	/**
	 *
	 */
	public PadraoQualidade getPadraoQualidade() {
		return this.padraoQualidade;
	}

	/**
	 *
	 */
	public void setPadraoQualidade(PadraoQualidade padraoQualidade) {
		this.padraoQualidade = padraoQualidade;
	}

	/**
	 *
	 */
	public ParametroMonitoramento getParametroMonitoramento() {
		return this.parametroMonitoramento;
	}

	/**
	 *
	 */
	public void setParametroMonitoramento(ParametroMonitoramento parametroMonitoramento) {
		this.parametroMonitoramento = parametroMonitoramento;
	}

}