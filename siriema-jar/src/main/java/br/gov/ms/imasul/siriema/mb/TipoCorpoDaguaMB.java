
package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ITipoCorpoDaguaBO;
import br.gov.ms.imasul.siriema.entity.TipoCorpoDagua;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class TipoCorpoDaguaMB extends BaseMB<TipoCorpoDagua> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	
	@EJB
	private ITipoCorpoDaguaBO tipoCorpoDaguaBO;
	
	@Override
	public String save(Boolean endConversation) {
		try {
			tipoCorpoDaguaBO.save(model);
			if (!getConversation().isTransient() && endConversation) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return viewDefaultRedirect();
	}

	@Override
	public List<TipoCorpoDagua> getList() {
		setOrderListBy("nome");
		return super.getList();
	}
	
	

	
}
				