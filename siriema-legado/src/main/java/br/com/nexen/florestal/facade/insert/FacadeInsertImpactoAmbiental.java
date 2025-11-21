/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.facade.FacadeValidaImpactoAmbiental;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * @author Daniel Pires Martins
 * @since 19/11/2010
 * 
 */
public class FacadeInsertImpactoAmbiental extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb
	 * .facade.XFacadeContext)
	 */
	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		FacadeValidaImpactoAmbiental facade = new FacadeValidaImpactoAmbiental();
		facade.execute(facadeContext);
		
	}

}
