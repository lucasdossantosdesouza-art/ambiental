package br.gov.ms.imasul.siriema.integracao.wrapper.enums;

import br.gov.ms.imasul.siriema.entity.Documento;

public enum TipoDocumentoPropriedadeEnum {
	CREG,
	CCVE,
	EREG,
	ESCR,
	IMPO;
	
	public static TipoDocumentoPropriedadeEnum getTipoByDocumento(Documento documento){
		if(documento.getNome().equalsIgnoreCase("CERTIDÃO DE REGISTRO")){
			return CREG;
		}else if(documento.getNome().equalsIgnoreCase("CONTRATO DE COMPRA E VENDA")){
			return CCVE;
		}else if(documento.getNome().equalsIgnoreCase("EM REGULARIZAÇÃO")){
			return EREG;
		}else if(documento.getNome().equalsIgnoreCase("ESCRITURA PÚBLICA OU DOCUMENTO QUE COMPROVE A PROPRIEDADE")){
			return ESCR;
		}else if(documento.getNome().equalsIgnoreCase("IMISSÃO DE POSSE")){
			return IMPO;
		}
		return null;
	}
}
