package br.gov.ms.imasul.siriema.integracao.wrapper.enums;

import br.gov.ms.imasul.siriema.entity.Documento;

public enum TipoDocConcessionarioEnum {
	CDRU,
	DDIS,
	PRIN,
	RTID,
	TAUS;
	
	public static TipoDocConcessionarioEnum getTipoByDocumento(Documento documento){
		if(documento.getNome().equalsIgnoreCase("CONCESSÃO DE DIREITO REAL DE USO")){
			return CDRU;
		}else if(documento.getNome().equalsIgnoreCase("DECRETO DE DECLARAÇÃO DE INTERESSE SOCIAL EXPEDIDO PELA PRESIDÊNCIA PARA TERRITÓRIOS QUILOMBOLAS")){
			return DDIS;
		}else if(documento.getNome().equalsIgnoreCase("PORTARIA DE RECONHECIMENTO DO INCRA")){
			return PRIN;
		}else if(documento.getNome().equalsIgnoreCase("RELATÓRIO TÉCNICO DE IDENTIFICAÇÃO E DELIMITAÇÃO - RTID")){
			return RTID;
		}else if(documento.getNome().equalsIgnoreCase("TERMO DE AUTORIZAÇÃO DE USO SUSTENTÁVEL - TAUS")){
			return TAUS;
		}
		return null;
	}
}
