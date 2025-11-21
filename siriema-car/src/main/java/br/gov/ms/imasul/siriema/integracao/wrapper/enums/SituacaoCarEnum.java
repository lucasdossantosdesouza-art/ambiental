package br.gov.ms.imasul.siriema.integracao.wrapper.enums;

import br.gov.ms.imasul.siriema.entity.CAR;

public enum SituacaoCarEnum {
	IN, AT, PE, CA;
	
	
	public static SituacaoCarEnum getSituacaoCarEnumByCAR(CAR car){
		switch (car.getSituacaoCar()) {
		case INSCRITO:
			return IN;
		case APROVADO:
			return AT;
		case PENDENTE:
			return PE;
		case CANCELADO:
			return CA;	
		default:
			return null;
		}
	}
}
