/**
 * 
 */
package br.gov.ms.imasul.siriema.integracao.wrapper.enums;

import br.gov.ms.imasul.siriema.entity.Imovel;

/**
 * @author dbsilva
 *
 */
public enum TipoImovelEnum {
	
	IRU, AST;
	
	public static TipoImovelEnum getTipoImovelEnumByCAR(Imovel imovel){
		if(imovel.getLoteReformaAgraria() != null && imovel.getLoteReformaAgraria()){
			return AST;
		}
		return IRU;
	}
}
