package br.com.nexen.florestal.facade.load;

import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para carregar o caminho através do processo
 * 
 * @author Daniel Pires Martins
 * @since 22/07/2011
 */
public class CaminhoLoad extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Processo processo;

	private PessoaFisica tecnico;

	private Caminho caminho;

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Validator.assertRequired( facadeContext.getRequest().getXOId(), "Número do processo obrigatório." );

		this.processo = PessoaProcesso.findByPrimaryKey( facadeContext.getRequest().getXOId() ).getProcesso();

		Validator.assertNotNull( this.processo, "Processo não encontrado." );

		this.tecnico = (PessoaFisica) PessoaFisica.findByUser( facadeContext.getRequest().getLoginUser().getPkUser() );

		Validator.assertNotNull( this.tecnico, "Técnico obrigatório para realizar esta operação." );

		this.caminho =
				Caminho.findByProcessoUsuario( this.processo.getPkProcesso(), this.tecnico.getPkPessoa(), Caminho.StatusEncaminhamento.PENDENTE );

		if ( this.caminho == null ) {
			this.caminho =
					Caminho.findByProcessoCentroInformacao( this.processo.getPkProcesso(), this.tecnico.getPropriedadesTecnico().getCentroInformacao().getPkCentroInformacao(), Caminho.StatusEncaminhamento.PENDENTE );

			Validator.assertNotNull( this.caminho, "O processo não está encaminhado para este técnico e/ou para centro de informação." );
		}

		if ( !caminho.getStatusEncaminhamento().equals( Caminho.StatusEncaminhamento.PENDENTE ) ) {
			throw new FacadeInfoException( "Este encaminhamento já foi processado." );
		}
	}

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		facadeContext.getRequest().getHttpRequest().setAttribute( "caminho", this.caminho );
		facadeContext.getRequest().getHttpRequest().setAttribute( "processo", this.processo );
		facadeContext.getRequest().setXOId( this.caminho.getPkCaminho() );
	}
}
