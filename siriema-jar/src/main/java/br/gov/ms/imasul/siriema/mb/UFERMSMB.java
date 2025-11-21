
package br.gov.ms.imasul.siriema.mb;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.UFERMS;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named(value="ufermsMB")
@ConversationScoped
public class UFERMSMB extends BaseMB<UFERMS> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
				