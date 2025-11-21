
package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ProdutoBO;
import br.gov.ms.imasul.siriema.entity.Produto;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class ProdutoMB extends BaseMB<Produto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<Produto> listHabilitados;

	@Inject ProdutoBO produtoBO;


	/**
	 * @return the listHabilitados
	 * @throws SGIException 
	 */
	public List<Produto> getListHabilitados() throws SGIException {
		listHabilitados = produtoBO.findAllHabilitados();
		return listHabilitados;
	}

	/**
	 * @param listHabilitados the listHabilitados to set
	 */
	public void setListHabilitados(List<Produto> listHabilitados) {
		this.listHabilitados = listHabilitados;
	}
	

	
	
}
	