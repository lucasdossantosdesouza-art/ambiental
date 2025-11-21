
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.PapelBO;
import br.gov.ms.imasul.siriema.entity.Papel;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class PapelMB extends BaseMB<Papel> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject PapelBO papelBO;
	
	@Override
	public List<Papel> getList() {

		List<Papel> papeis = new ArrayList<>();
		papeis.add(papelBO.getRequerente());
		papeis.add(papelBO.getProcurador());
		papeis.add(papelBO.getResponsavelTecnico());

		return papeis;
	}

	public List<Papel> getPapeisTransferencia() {
		List<Papel> papeis = new ArrayList<>();

		papeis.add(papelBO.getRequerenteTransferencia());
		papeis.add(papelBO.getProcurador());
		papeis.add(papelBO.getResponsavelTecnico());

		return papeis;
	}

}
				