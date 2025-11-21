
package br.gov.ms.imasul.siriema.mb;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.TipoImovel;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

import java.util.EnumSet;

/**
 *
 */
@Named
public class TipoImovelMB extends BaseEnumMB<TipoImovel> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public EnumSet<TipoImovel> getTiposImovelVersaoAtual() {
		return TipoImovel.tiposImovelVersaoAtual();
	}

	public EnumSet<TipoImovel> getTiposImovelVersaoAntigo() {
		return TipoImovel.tiposImovelVersaoAntiga();
	}
}