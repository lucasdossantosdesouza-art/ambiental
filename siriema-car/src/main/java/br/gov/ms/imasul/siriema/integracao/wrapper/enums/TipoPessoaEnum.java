package br.gov.ms.imasul.siriema.integracao.wrapper.enums;

import br.gov.ms.imasul.siriema.domain.TipoPessoa;

public enum TipoPessoaEnum {
	PF, PJ;
	
	public static TipoPessoaEnum getTipoByTipoPessoa(TipoPessoa tipoPessoa){
		if(tipoPessoa.equals(TipoPessoa.JURIDICA)){
			return PJ;
		}	
		return PF;
	}
}
