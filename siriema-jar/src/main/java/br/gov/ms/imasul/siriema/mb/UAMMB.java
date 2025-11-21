
package br.gov.ms.imasul.siriema.mb;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.UAM;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named(value="uamMB")
@ConversationScoped
public class UAMMB extends BaseMB<UAM> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	

}
				