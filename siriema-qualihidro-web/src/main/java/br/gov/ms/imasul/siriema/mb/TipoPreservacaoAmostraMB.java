package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class TipoPreservacaoAmostraMB extends BaseMB<TipoPreservacaoAmostra> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public List<TipoPreservacaoAmostra> getList() {
		super.orderListBy = "nome";
		return super.getList();
	}
	
	
	

}
