
package br.gov.ms.imasul.siriema.mb;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.AtividadesTuristicas;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class AtividadesTuristicasMB extends BaseMB<AtividadesTuristicas> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private RamoAtividadeMB ramoAtividadeMB;
	
	@Override
	public String save(Boolean endConversation) {
		model.setRamoAtividade(ramoAtividadeMB.getRamoAtividade());
		
		validacaoUtil.assertRequired(model.getRamoAtividade(), "Ramo de Atividade - Preenchimento obrigatório");
		if (!validacaoUtil.isValid()) {
			return null;
		}
		
		return super.save(endConversation);
	}

	/**
	 * 
	 */
	@Override
	public String viewEdit() {
		ramoAtividadeMB.setRamoAtividade(model.getRamoAtividade());
		return super.viewEdit();
	}
	
	

}
	