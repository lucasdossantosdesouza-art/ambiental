package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.TipoTratamentoEfluente;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class TipoTratamentoEfluenteMB extends BaseMB<TipoTratamentoEfluente> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public List<TipoTratamentoEfluente> getList() {
		List<TipoTratamentoEfluente> tipos = super.getList();
		TipoTratamentoEfluente tipo = new TipoTratamentoEfluente();
		
		for(TipoTratamentoEfluente t : tipos){
			if(t.getNome().equals("SEM TRATAMENTO")){
				tipo = t;
			}
		}
		
		tipos.remove(tipo);
		return tipos;
	}
	
	
	
}
