package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.DeclaracaoAtividadeIsentas;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * 
 * @author Marcelo C.Souza
 * 
 */
public class FacadeDeleteDeclaracaoAtividadeIsentas extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade
	 * .XFacadeContext)
	 */
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer pkDeclaracaoAtividadeIsentas =
				Integer.valueOf( facadeContext.getFields().get( "pkDeclaracaoAtividadeIsentas" ).toString() );
		DeclaracaoAtividadeIsentas declaracaoAtividadeIsentas =
				DeclaracaoAtividadeIsentas.findByPrimaryKey( pkDeclaracaoAtividadeIsentas );

		if ( declaracaoAtividadeIsentas.getStatus() == DeclaracaoAtividadeIsentas.CANCELADO ) {
			throw new FacadeInfoException( "Declaração Ambiental já Está Cancelada!" );
		} else {
			declaracaoAtividadeIsentas.setStatus( DeclaracaoAtividadeIsentas.CANCELADO );
			declaracaoAtividadeIsentas = facadeContext.getEntityManager().merge( declaracaoAtividadeIsentas );
			facadeContext.getEntityManager().persist( declaracaoAtividadeIsentas );
		}
	}
}