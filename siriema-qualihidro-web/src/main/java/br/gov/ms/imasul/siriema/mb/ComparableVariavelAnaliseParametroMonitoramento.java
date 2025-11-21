/**
 * 
 */
package br.gov.ms.imasul.siriema.mb;

import java.util.Comparator;

import br.gov.ms.imasul.siriema.entity.VariavelAnaliseParametroMonitoramento;

/**
 * @author hleite
 *
 */
public class ComparableVariavelAnaliseParametroMonitoramento implements Comparator<VariavelAnaliseParametroMonitoramento> {
	
	@Override
	public int compare(VariavelAnaliseParametroMonitoramento arg0, VariavelAnaliseParametroMonitoramento arg1) {
		return arg0.getOrdem().compareTo(arg1.getOrdem());
	}
}
