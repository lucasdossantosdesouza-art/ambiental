package br.com.nexen.florestal.facade.insert;

/**
 * Facade de insercao da entidade Pais
 */
import br.com.nexen.florestal.model.Pais;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertPais extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		/**
		 * Verifica se existe um pais com mesmo nome
		 */
		Pais pais = Pais.findByName(facadeContext.getFields().get("nome").toString());
		if (pais != null) {
			throw new FacadeInfoException("Já existe um País com esse nome.");
		}
	}
}
