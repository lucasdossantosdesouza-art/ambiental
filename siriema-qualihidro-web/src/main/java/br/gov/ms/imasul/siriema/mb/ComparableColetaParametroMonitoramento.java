/**
 * 
 */
package br.gov.ms.imasul.siriema.mb;

import java.util.Comparator;

import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;

/**
 * @author hleite
 *
 */
public class ComparableColetaParametroMonitoramento implements Comparator<ColetaParametroMonitoramento> {
	
	@Override
	public int compare(ColetaParametroMonitoramento coletaParametroMonitoramento0, ColetaParametroMonitoramento coletaParametroMonitoramento1) {
		String custonString0 = coletaParametroMonitoramento0.getParametroMonitoramento().getNome();         
	    String custonString1 = coletaParametroMonitoramento1.getParametroMonitoramento().getNome();

	    return custonString0.compareToIgnoreCase(custonString1); 
	}
}
