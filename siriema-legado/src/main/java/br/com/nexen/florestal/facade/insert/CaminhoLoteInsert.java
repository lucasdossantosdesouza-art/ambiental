/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import java.util.Date;
import java.util.List;

import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para incluir o caminho em lote (encaminhamento)
 * 
 * @author Daniel Pires Martins
 * @since 03/08/2011, 15/08/2011
 */
public class CaminhoLoteInsert extends EmptyFacade {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private SessionCollectionUtil session = null;
	private List<Caminho> listCaminho = null;

	@SuppressWarnings( "unchecked" )
	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		session = new SessionCollectionUtil( facadeContext );
		this.listCaminho = (List<Caminho>) session.get( "listCaminho" );
		Validator.assertNotNull( this.listCaminho, "Lista de encaminhamentos vazia." );
		if ( this.listCaminho.size() == 0 ) {
			throw new FacadeErrorException( "A lista de encaminhamentos não pode estar vazia." );
		}
	}

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		try {
			for ( Caminho caminho : this.listCaminho ) {
				Processo processo = Processo.findByPrimaryKey( caminho.getProcesso().getPkProcesso() );
				Caminho caminhoAnterior = processo.getCaminho();

				/**
				 * Atualiza A Data do caminho Anterior
				 */
				caminhoAnterior.setDataSaida( caminho.getDataEntrada() );
				facadeContext.getEntityManager().merge( caminhoAnterior );

				facadeContext.getEntityManager().persist( caminho );

				caminho.getProcesso().setCaminho( caminho );

				facadeContext.getEntityManager().merge( caminho.getProcesso() );

			}
			if ( this.session.get( "listCaminho" ) != null ) {
				this.session.clean( "listCaminho" );
			}
		} catch ( Exception e ) {
			throw new FacadeErrorException( e.getMessage() );
		}

		facadeContext.getRequest().getHttpRequest().setAttribute( "listCaminhoRequest", this.listCaminho );
	}
}