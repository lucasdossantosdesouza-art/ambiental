
package br.gov.ms.imasul.siriema.mb;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.SituacaoAutoInfracao;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class SituacaoAutoInfracaoMB extends BaseMB<SituacaoAutoInfracao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	public String save() {
		return super.save();
	}
	

}
				