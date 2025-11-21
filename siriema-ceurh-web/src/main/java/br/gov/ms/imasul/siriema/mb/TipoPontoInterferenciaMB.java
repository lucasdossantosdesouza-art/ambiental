package br.gov.ms.imasul.siriema.mb;

import java.util.EnumSet;
import java.util.Set;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

/**
 * 
 */
@Named
public class TipoPontoInterferenciaMB extends BaseEnumMB<TipoPontoInterferencia> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public Set<?> getTiposPontoInterferenciaExceptOutrosUsos() {
		Set<TipoPontoInterferencia> tiposPontoInterferencia = EnumSet.allOf(TipoPontoInterferencia.class);
		tiposPontoInterferencia.remove(TipoPontoInterferencia.OUTROSUSOS);
		
		return tiposPontoInterferencia;
	}
}
	