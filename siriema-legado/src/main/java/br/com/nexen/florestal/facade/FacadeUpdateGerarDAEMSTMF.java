/**
 * 
 */
package br.com.nexen.florestal.facade;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

/**
 * @author Daniel Pires Martins
 * @since 10/05/2010
 *
 */
public class FacadeUpdateGerarDAEMSTMF extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.FacadeUpdate#execute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeWarnException, FacadeInfoException, FacadeErrorException {

		Integer pkTMF = facadeContext.getRequest().getXOId();
		
		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
		facadeContext.getRequest().setXDestiny("externo/DAEMS/Info.jsp?OId=" + pkTMF.toString());
		
		super.execute(facadeContext);
	}
}
