package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.Profissao;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertProfissao extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		/**
		 * Verifica se existe uma profissao com mesmo nome
		 */
		Profissao profissao = Profissao.findByName(facadeContext.getFields().get("nome").toString());
		if (profissao != null) {
			throw new FacadeInfoException(
					"Já existe uma Profissão com esse nome.");
		}
	}

}
