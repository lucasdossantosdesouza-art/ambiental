
package br.gov.ms.imasul.siriema.domain;

import java.util.EnumSet;

/**
 * Enum que identifica as possíveis situações de um CAR.
 * @author Rayner Correa
 * @since 15/10/2013
 * @version 1.0
 */
public enum SituacaoCar {
	INCOMPLETO(0, "Incompleto"),
	INSCRITO(1, "Inscrito para Análise"),
	APROVADO(2, "Regular"),
	RETIFICADO(3, "Retificado"),
	EM_PROCESSAMENTO(4, "Em Processamento"),
	PENDENTE(5, "Pendente"),
	CANCELADO(6, "Cancelado"),
	EM_RETIFICACAO(7, "Em Retificação"),
	EM_PROCESSAMENTO_ATRASADO(8, "Em Processamento"),
	IRREGULAR(9,"Irregular"),
	SUSPENSO(10,"Suspenso");

	private SituacaoCar(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;
	
	private final String valor;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public Integer getId() {
		return id;
	}
	
	public static EnumSet<SituacaoCar> getCarAtivos(){
		EnumSet<SituacaoCar> situacoes = EnumSet.noneOf(SituacaoCar.class);
		
		situacoes.add(INSCRITO);
		situacoes.add(EM_RETIFICACAO);
		situacoes.add(PENDENTE);
		
		return situacoes;
	}
	
	public boolean isAtivo(){
		return getCarAtivos().contains(this);
	}
}
		