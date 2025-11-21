package br.gov.ms.imasul.siriema.integracao.wrapper.enums;

import br.gov.ms.imasul.siriema.entity.Documento;

public enum TipoDocumentoPosseEnum {
	AOCP,
	CANU,
	CRDU,
	CATP,
	CCDP,
	CCTP,
	CTAF,
	LOCP,
	TDOA,
	TPCR,
	TDRF,
	TDRR,
	TDOF,
	TDOM,
	TRDO,
	TRAT,
	CAOF,
	CPCV,
	DSRU,
	DAMU,
	DCON,
	ADEC;
	
	
	public static TipoDocumentoPosseEnum getTipoDocumentoByDocumento(Documento documento){
		if(documento.getNome().equalsIgnoreCase("AUTORIZAÇÃO DE OCUPAÇÃO DE TERRAS PÚBLICAS")){
			return AOCP;
		}else if(documento.getNome().equalsIgnoreCase("CARTA DE ANUÊNCIA")){
			return CANU;
		}else if(documento.getNome().equalsIgnoreCase("CONCESSÃO REAL DE DIREITO DE USO")){
			return CRDU;
		}else if(documento.getNome().equalsIgnoreCase("CONTRATO DE ALIENAÇÃO DE TERRAS PÚBLICAS")){
			return CATP;
		}else if(documento.getNome().equalsIgnoreCase("CONTRATO DE CONCESSÃO DE DOMÍNIO DE TERRAS PÚBLICAS")){
			return CCDP;
		}else if(documento.getNome().equalsIgnoreCase("CONTRATO DE CONCESSÃO DE TERRAS PÚBLICAS")){
			return CCTP;
		}else if(documento.getNome().equalsIgnoreCase("CONTRATO DE CONCESSÃO DE DOMÍNIO DE TERRAS PÚBLICAS")){
			return CCDP;
		}else if(documento.getNome().equalsIgnoreCase("CONTRATO DE TRANSFERÊNCIA DE AFORAMENTO")){
			return CTAF;
		}else if(documento.getNome().equalsIgnoreCase("LICENÇA DE OCUPAÇÃO DE TERRAS PÚBLICAS")){
			return LOCP;
		}else if(documento.getNome().equalsIgnoreCase("TERMO DE DOAÇÃO")){
			return TDOA;
		}else if(documento.getNome().equalsIgnoreCase("TÍTULO DE PROPRIEDADE SOB CONDIÇÃO RESOLUTIVA")){
			return TPCR;
		}else if(documento.getNome().equalsIgnoreCase("TÍTULO DEFINITIVO, COM RESERVA FLORESTAL, EM CONDOMÍNIO")){
			return TDRF;
		}else if(documento.getNome().equalsIgnoreCase("TÍTULO DEFINITIVO SUJEITO A RE-RATIFICAÇÃO")){
			return TDRR;
		}else if(documento.getNome().equalsIgnoreCase("TÍTULO DEFINITIVO TRANSFERIDO, COM ANUÊNCIA DO ÓRGÃO FUNDIÁRIO")){
			return TDOF;
		}else if(documento.getNome().equalsIgnoreCase("TÍTULO DE DOMÍNIO")){
			return TDOM;
		}else if(documento.getNome().equalsIgnoreCase("TÍTULO DE RECONHECIMENTO DE DOMÍNIO")){
			return TRDO;
		}else if(documento.getNome().equalsIgnoreCase("TÍTULO DE RATIFICAÇÃO")){
			return TRAT;
		}else if(documento.getNome().equalsIgnoreCase("CONTRATO DE ASSENTAMENTO DO ÓRGÃO FUNDIÁRIO")){
			return CAOF;
		}else if(documento.getNome().equalsIgnoreCase("CONTRATO DE PROMESSA DE COMPRA E VENDA")){
			return CPCV;
		}else if(documento.getNome().equalsIgnoreCase("DECLARAÇÃO DO SINDICATO RURAL OU SINDICATO DOS TRABALHADORES RURAIS")){
			return DSRU;
		}else if(documento.getNome().equalsIgnoreCase("DECLARAÇÃO DE ASSENTAMENTO MUNICIPAL")){
			return DAMU;
		}else if(documento.getNome().equalsIgnoreCase("DECLARAÇÃO DOS CONFRONTANTES")){
			return DCON;
		}else if(documento.getNome().equalsIgnoreCase("TERMO DE AUTODECLARAÇÃO")){
			return ADEC;
		}
		
		return null;
	}
}
