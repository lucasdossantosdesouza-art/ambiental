
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

/**
 * 
 */
@Named
public class TipoPessoaMB extends BaseEnumMB<TipoPessoa> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	public List<TipoPessoa> getListSemTecnico() {
		List<TipoPessoa> list = new ArrayList<>();
		list.add(TipoPessoa.FISICA);
		list.add(TipoPessoa.JURIDICA);
		return list;
	}

}
				