
package br.gov.ms.imasul.siriema.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum AreaInteresse {
	GRF(0, "Gerência de Recursos Florestais"),
	RECURSOS_PESQUEIROS(1, "Recursos Pesqueiros e Fauna");

	private Integer id;
	private final String valor;

}
		