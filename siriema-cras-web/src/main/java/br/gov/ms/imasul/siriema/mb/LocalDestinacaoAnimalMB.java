package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.LocalDestinacaoAnimal;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class LocalDestinacaoAnimalMB extends BaseMB<LocalDestinacaoAnimal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	public List<LocalDestinacaoAnimal> getList() {
		super.orderListBy = "local";
		return super.getList();
	}
}
				