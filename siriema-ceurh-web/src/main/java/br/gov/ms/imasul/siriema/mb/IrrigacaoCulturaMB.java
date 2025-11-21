package br.gov.ms.imasul.siriema.mb;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.IrrigacaoCultura;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class IrrigacaoCulturaMB extends BaseMB<IrrigacaoCultura> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public IrrigacaoCulturaMB() {

	}


}
