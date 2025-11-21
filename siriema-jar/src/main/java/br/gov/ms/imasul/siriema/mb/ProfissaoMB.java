
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.faces.model.SelectItem;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.Profissao;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class ProfissaoMB extends BaseMB<Profissao> {

	private static final long serialVersionUID = 1L;

	
	public List<SelectItem> listSelectOrderedBy(String order){
		List<Profissao> listProf = super.listOrderedBy(order);
		List<SelectItem> listItem = new ArrayList<SelectItem>(500);
		for (Profissao profissao : listProf) {
			listItem.add(new SelectItem(profissao, profissao.getNome()));
		}
		return listItem;
	}
}
				