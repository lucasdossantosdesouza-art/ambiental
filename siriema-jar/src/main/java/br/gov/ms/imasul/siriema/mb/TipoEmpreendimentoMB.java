
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.TipoEmpreendimentoBO;
import br.gov.ms.imasul.siriema.entity.TipoEmpreendimento;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class TipoEmpreendimentoMB extends BaseMB<TipoEmpreendimento> {

	@Inject
	TipoEmpreendimentoBO tipoEmpreendimentoBO;


	private static final long serialVersionUID = 1L;

	@Override
	public String viewNew() {
		String retorno =  super.viewNew();
		model.setAtivo(true);
		return retorno;
	}

	@Override
	public List<TipoEmpreendimento> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}

}
				