
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IModalidadePeriodoBO;
import br.gov.ms.imasul.siriema.entity.Modalidade;
import br.gov.ms.imasul.siriema.entity.ModalidadePeriodo;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class ModalidadePeriodoMB extends BaseMB<ModalidadePeriodo> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB
	private IModalidadePeriodoBO modalidadePeriodoBO;
	
	private List<ModalidadePeriodo> listModalidadePeriodo = new ArrayList<ModalidadePeriodo>();
	
	/**
	 * @return the listModalidadePeriodo
	 */
	public List<ModalidadePeriodo> getListModalidadePeriodo() {
		return listModalidadePeriodo;
	}

	/**
	 * @param listModalidadePeriodo the listModalidadePeriodo to set
	 */
	public void setListModalidadePeriodo(
			List<ModalidadePeriodo> listModalidadePeriodo) {
		this.listModalidadePeriodo = listModalidadePeriodo;
	}

	public List<ModalidadePeriodo> getListPeriodoModalidadePesca(Modalidade modalidade) throws SGIException {
		try {
			return modalidadePeriodoBO.getListPeriodoModalidadePesca(modalidade);
		} catch (SGIException e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
}
				