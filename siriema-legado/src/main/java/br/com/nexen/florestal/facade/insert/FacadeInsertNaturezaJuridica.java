package br.com.nexen.florestal.facade.insert;

import org.apache.commons.lang.StringUtils;

import br.com.nexen.florestal.model.NaturezaJuridica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertNaturezaJuridica extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		if (StringUtils.isEmpty(facadeContext.getFields().get("nome").toString())) {
			throw new FacadeInfoException("É necessário informar o nome");
		}
		
		/**
		 * Verifica se existe um pais com mesmo nome
		 */
		NaturezaJuridica naturezaJuridica = NaturezaJuridica.findByName(facadeContext.getFields().get("nome").toString());
		if (naturezaJuridica != null) {
			throw new FacadeInfoException(
					"Já existe uma Natureza Jurídica com esse nome.");
		}
	}
}
