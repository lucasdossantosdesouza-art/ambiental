
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os Tipos de Intervenções realizadas que interferem em um corpo d'água.
 */
@Named
public enum TipoIntervencao {
	TRANSPOSICAODENIVEISETRAVESSIASRODOFERROVIARIAS(0, "Transposição de Níveis e Travessias Rodo-ferroviárias"),
	TRANSPORTEAQUAVIARIO(1, "Transporte Aquaviário"),
	RETIFICACAOCANALIZACAOOUOBRASDEMACRODRENAGEM(2, "Retificação, Canalização ou Obras de Macro Drenagem"),
	TRANSPOSICAODEBACIAS(3, "Transposição de Bacias"),
	DIQUEOUDESVIOEMCORPODAGUA(4, "Dique ou Desvio em Corpo D\'água"),
	DESASSOREAMENTOELIMPEZADECORPODAGUA(5, "Desassoreamento e Limpeza de Corpo D\'água"),
	OUTROS(6, "Outros");

	private TipoIntervencao(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;

	/**
	 * 
	 */
	private final String valor;

	/**
	 * 
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

}
	