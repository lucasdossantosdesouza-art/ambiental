/**
 *
 */
package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IImovelBO;
import br.gov.ms.imasul.siriema.entity.Imovel;

@Named("searchImovelMB")
@ConversationScoped
public class SearchImovelMB extends SGIComponent {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	@EJB
	private IImovelBO imovelBO;


	private Imovel selected;


	public Imovel getSelected() {
		return selected;
	}


	public void setSelected(Imovel selected) {
		this.selected = selected;
	}

	

}
