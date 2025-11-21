package br.com.nexen.florestal.facade.update;

import java.util.Date;

import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para alteração do caminho
 * 
 * @author Daniel Pires Martins
 * @since 22/07/2011
 */
public class CaminhoUpdate extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Validator.assertRequired( facadeContext.getFields().get( "statusEncaminhamento" ), "Resposta obrigatória." );

		// Se a resposta foi RECUSADO, então a justificativa eh obrigatória.
		if ( facadeContext.getFields().get( "statusEncaminhamento" ).equals( String.valueOf( Caminho.StatusEncaminhamento.RECUSADO.ordinal() ) ) ) {
			Validator.assertRequired( facadeContext.getFields().get( "parecerRecusa" ), "Justificativa da recusa obrigatória." );
		}
	}

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#afterExecute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void afterExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Caminho caminho = (Caminho) facadeContext.getAttribute( FacadeUpdate.PERSISTED_MODEL );
		if ( !caminho.getStatusEncaminhamento().equals( Caminho.StatusEncaminhamento.RECUSADO ) ) {
			Processo processo = facadeContext.getEntityManager().merge( caminho.getProcesso() );
			processo.setCaminho( caminho );
		} else {
			caminho.setDataSaida( new Date() );
		}
	}
}