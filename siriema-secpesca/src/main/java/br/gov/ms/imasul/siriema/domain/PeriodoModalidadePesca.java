
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;
import java.util.Arrays;
import java.util.List;

/**
 * Enum que identifica o Período da Modalidade de Pesca.
 */
@Named
public enum PeriodoModalidadePesca {
	MENSAL(0, "Mensal"),
	TRIMESTRAL(1, "Trimestral"),
	ANUAL(2, "Anual"),
	INDETERMINADO(3, "Indeterminado"),
	SEMANAL(4, "Semanal");

	private PeriodoModalidadePesca(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	public static List<PeriodoModalidadePesca> getPeriodoModalidadePesca() {
		return Arrays.asList(PeriodoModalidadePesca.ANUAL,
				PeriodoModalidadePesca.MENSAL,
				PeriodoModalidadePesca.TRIMESTRAL,
				PeriodoModalidadePesca.SEMANAL);
	}

	private final Integer id;
	
	private final String valor;

	public Integer getId() {
		return id;
	}

	public String getValor() {
		return valor;
	}
}
		