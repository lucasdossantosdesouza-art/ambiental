package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.Validator;

public class ValidaLicencaFacade extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Validator.assertRequired( facadeContext.getFields().get( "codigoSeguranca" ), "Favor informar o código de segurança." );

		String codigoSeguranca = facadeContext.getFields().get( "codigoSeguranca" ).toString();
		Licenca licenca = Licenca.findLicencaByCodigoSeguranca( codigoSeguranca );
		if ( licenca == null ) {
			facadeContext.getRequest().getHttpRequest().setAttribute( "msg", "O código de segurança não é válido." );
			facadeContext.getRequest().setXDestiny( "main/documento/licencainvalida.jsp" );
		} else if ( licenca.getSituacao().equals( Licenca.Situacao.Cancelada ) ) {
			facadeContext.getRequest().getHttpRequest().setAttribute( "msg", "Essa Licença está Cancelada." );
			facadeContext.getRequest().setXDestiny( "main/documento/licencainvalida.jsp" );
		} else if ( licenca.getSituacao().equals( Licenca.Situacao.Suspensa ) ) {
			facadeContext.getRequest().getHttpRequest().setAttribute( "msg", "Essa Licença está Suspensa." );
			facadeContext.getRequest().setXDestiny( "main/documento/licencainvalida.jsp" );
		} else {
			facadeContext.setAttribute( "licenca", licenca );
			facadeContext.getRequest().setAnonymous( true );
			FacadeImprimirLicenca facadeImprime = new FacadeImprimirLicenca();
			facadeImprime.execute( facadeContext );
			facadeContext.getRequest().setRedirectType( XRequest.DISPATCH );
		}

	}

}
