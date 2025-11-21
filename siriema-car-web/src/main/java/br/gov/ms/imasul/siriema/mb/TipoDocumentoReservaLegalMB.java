
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.TipoDocumentoReservaLegal;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * 
 */
@Named
public class TipoDocumentoReservaLegalMB extends BaseEnumMB<TipoDocumentoReservaLegal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Retorna uma listagem de TipoDocumentoReservaLegal excluindo os Objetos recebidos como parametro
	 * @param TipoDocumentoReservaLegal
	 * @return List 
	 */
	public List<TipoDocumentoReservaLegal> getListTipoDocumentoReservaLegalExcluding(TipoDocumentoReservaLegal documentoReservaLegal){
		try {
			List<TipoDocumentoReservaLegal> list = new ArrayList<>(Arrays.asList(this.getList()));
			Iterator<TipoDocumentoReservaLegal> iterator = list.iterator();
			while(iterator.hasNext()){
				TipoDocumentoReservaLegal tipoDocumento = iterator.next();
				if(documentoReservaLegal.equals(tipoDocumento)){
					iterator.remove();
					break;
				}
			}
			return list;
		} catch (SGIException e) {
			FacesUtil.getFacesContext().addMessage(null, new FacesMessage(e.getMessage()));
			return null;
		}
	}
}
				