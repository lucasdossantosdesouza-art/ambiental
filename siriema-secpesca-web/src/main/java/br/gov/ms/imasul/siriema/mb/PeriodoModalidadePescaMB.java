
package br.gov.ms.imasul.siriema.mb;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.PeriodoModalidadePesca;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

import java.util.EnumSet;
import java.util.List;

/**
 * 
 */
@Named
public class PeriodoModalidadePescaMB extends BaseEnumMB<PeriodoModalidadePesca> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public List<PeriodoModalidadePesca> listaPeriodos() {
		return PeriodoModalidadePesca.getPeriodoModalidadePesca();
	}
}
				