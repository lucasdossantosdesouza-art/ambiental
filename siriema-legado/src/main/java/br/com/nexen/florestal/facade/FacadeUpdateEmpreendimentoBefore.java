/**
 * 
 */
package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.model.Papel;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaEmpreendimento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * Classe para recuperação dos registros e inclusão dos mesmos na sessão
 * 
 * @author Daniel Pires Martins
 * @since 02/05/2011
 */
public class FacadeUpdateEmpreendimentoBefore extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );

		Pessoa pessoa = (Pessoa) session.get( "FLORESTAL.PESSOA" );
		Empreendimento empreendimento =
				Empreendimento.findByPrimaryKey( facadeContext.getRequest().getXOId() );

		if ( pessoa != null && empreendimento != null ) {
			if ( pessoa.getTipo().equals( "FISICA" ) || pessoa.getTipo().equals( "JURIDICA" ) ) {
				PessoaEmpreendimento pessoaEmpreendimento =
						PessoaEmpreendimento.findByPessoaEmpreendimento( pessoa, empreendimento );

				if ( !pessoaEmpreendimento.getPapel().getNome().equals( Papel.REQUERENTE )
						&& !pessoaEmpreendimento.getPapel().getNome().equals( Papel.RESPONSAVEL_TECNICO ) ) {
					throw new FacadeErrorException( "Não possui permissão para alterar este empreendimento!" );
				}
			}
		} else {
			if ( pessoa == null ) {
				throw new FacadeErrorException( "Pessoa não localizada!" );
			} else {
				throw new FacadeErrorException( "Empreendimento não localizado!" );
			}
		}

		session.put( "listPessoaEmpreendimento", PessoaEmpreendimento.findByEmpreendimento( facadeContext.getRequest().getXOId() ) );

	}
}
