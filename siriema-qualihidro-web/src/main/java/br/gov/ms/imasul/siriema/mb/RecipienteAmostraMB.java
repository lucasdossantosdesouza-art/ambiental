
package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.RecipienteAmostra;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 *
 */
@Named
@ConversationScoped
public class RecipienteAmostraMB extends BaseMB<RecipienteAmostra> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public List<RecipienteAmostra> getList() {
		super.orderListBy = "nome";
		return super.getList();
	}
	
	
}