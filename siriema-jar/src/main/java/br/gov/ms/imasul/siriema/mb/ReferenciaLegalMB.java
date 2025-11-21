
package br.gov.ms.imasul.siriema.mb;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.ReferenciaLegal;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class ReferenciaLegalMB extends BaseMB<ReferenciaLegal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public void inativar() {
		if (model != null) {
			model.setSituacao(!model.getSituacao());
			bo.save(model);
		}
	}

	@Override
	public String save() {
		model.setSituacao(true);
		return super.save();
	}
	
	

}
				