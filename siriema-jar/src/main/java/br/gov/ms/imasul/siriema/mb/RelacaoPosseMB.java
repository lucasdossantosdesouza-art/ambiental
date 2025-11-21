
package br.gov.ms.imasul.siriema.mb;

import java.util.Iterator;
import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.TipoRelacaoPosse;
import br.gov.ms.imasul.siriema.entity.RelacaoPosse;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class RelacaoPosseMB extends BaseMB<RelacaoPosse> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public List<RelacaoPosse> listByTipo(TipoRelacaoPosse tipo) {
		try {
			this.loadList();
			Iterator<RelacaoPosse> iterator = list.iterator();
			while(iterator.hasNext()){
				RelacaoPosse relacaoPosse = iterator.next();
				if(relacaoPosse.getTipo() == null){
					iterator.remove();
				}else if(!relacaoPosse.getTipo().equals(tipo)){
					iterator.remove();
				}
			}
			return list;
		} catch (SGIException e) {
			log.error(e);
			facesUtil.addErrorMessage(null, "Erro ao recuperar os tipos de documento.");
		}
		return null;
	}

}
				