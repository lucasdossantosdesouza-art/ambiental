/**
 * 
 */
package br.gov.ms.imasul.siriema.mb;

import java.util.Comparator;

import br.gov.ms.imasul.siriema.entity.VariavelColetaParametro;

/**
 * @author hleite
 *
 */
public class ComparableVariavelColetaParametro implements Comparator<VariavelColetaParametro> {

	@Override
	public int compare(VariavelColetaParametro variavelColetaParametro0, VariavelColetaParametro variavelColetaParametro1) {
		return variavelColetaParametro0.getOrdemVariavel().compareTo(variavelColetaParametro1.getOrdemVariavel());
//		String custonString0 = variavelColetaParametro0.getNomeVariavel() ;         
//	    String custonString1 = variavelColetaParametro1.getNomeVariavel() ;
//	    return custonString0.compareToIgnoreCase(custonString1); 
	}
}
