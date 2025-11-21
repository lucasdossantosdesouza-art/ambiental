/**
 * 
 */
package br.gov.ms.imasul.siriema.mb;

import java.util.Comparator;

import br.gov.ms.imasul.siriema.entity.VariavelAnalise;
import br.gov.ms.imasul.siriema.entity.VariavelAnaliseParametroMonitoramento;

/**
 * @author jruiz
 *
 */
public class ComparableVariavelAnalise implements Comparator<VariavelAnaliseParametroMonitoramento> {
	
	@Override
	  public int compare(VariavelAnaliseParametroMonitoramento arg0, VariavelAnaliseParametroMonitoramento arg1) {
		 
	    return arg0.getNome().compareTo(arg1.getNome());
	}
}


