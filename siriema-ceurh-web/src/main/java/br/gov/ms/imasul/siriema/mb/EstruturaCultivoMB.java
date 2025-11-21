
package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.EstruturaCultivo;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class EstruturaCultivoMB extends BaseMB<EstruturaCultivo> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public List<EstruturaCultivo> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}
	
	

}
	