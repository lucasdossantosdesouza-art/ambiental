package br.gov.ms.imasul.siriema.mb;

import java.util.HashMap;
import java.util.Map;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.SubstanciaMineral;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class SubstanciaMineralMB extends BaseMB<SubstanciaMineral> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void loadList() {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("ativo", true);
		try {
			list = bo.findFiltered(SubstanciaMineral.class, param);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
