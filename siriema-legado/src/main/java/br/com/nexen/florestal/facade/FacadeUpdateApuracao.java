package br.com.nexen.florestal.facade;

/**
 * Facade de atualização de apuração
 */
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

public class FacadeUpdateApuracao extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#afterExecute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void afterExecute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		Integer pkApuracao = facadeContext.getRequest().getXOId();
		
		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
		facadeContext.getRequest().setXDestiny("externo/DAEMSApuracao/Info.jsp?OId=" + pkApuracao.toString());
		
		super.afterExecute(facadeContext);
	}
}