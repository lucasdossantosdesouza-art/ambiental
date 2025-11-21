package br.com.nexen.florestal.facade.update;

import java.util.Date;

import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para atualizar o caminho do processo
 * 
 * @author Helton Mendonça Leite
 * @since 12/08/2011
 */

public class AceitarRecusarLoteUpdate extends EmptyFacade {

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

		Validator.assertRequired( facadeContext.getFields().get( "statusEncaminhamento" ), "Status do encaminhamento invalido." );
		Integer statusEncaminhamento =
				Integer.valueOf( facadeContext.getFields().get( "statusEncaminhamento" ).toString() );

		if ( statusEncaminhamento.equals( Caminho.StatusEncaminhamento.RECUSADO.ordinal() ) ) {
			Validator.assertRequired( facadeContext.getFields().get( "parecerRecusa" ), "Justificativa obrigatória." );
		}

		Validator.assertRequired( facadeContext.getFields().get( "processo.pkProcesso" ), "Número do processo obrigatório." );

		this.processo =
				Processo.findByPrimaryKey( Integer.valueOf( facadeContext.getFields().get( "processo.pkProcesso" ).toString() ) );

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
		Integer statusEncaminhamento =
				Integer.valueOf( facadeContext.getFields().get( "statusEncaminhamento" ).toString() );
		String resultadoExecucao = "";
		String justificativa = facadeContext.getFields().get( "parecerRecusa" ).toString();
		caminho.setParecerRecusa( justificativa );

		boolean atualizarEncaminhamento = false;

		if ( statusEncaminhamento.equals( Caminho.StatusEncaminhamento.ACEITO.ordinal() ) ) {
			caminho.setStatusEncaminhamento( Caminho.StatusEncaminhamento.ACEITO );
			atualizarEncaminhamento = true;
			resultadoExecucao = "Processo aceito com sucesso!";
		} else if ( statusEncaminhamento.equals( Caminho.StatusEncaminhamento.RECUSADO.ordinal() ) ) {
			caminho.setStatusEncaminhamento( Caminho.StatusEncaminhamento.RECUSADO );
			caminho.setDataSaida( new Date() );
			resultadoExecucao = "Processo recusado com sucesso!";
		}

		facadeContext.getEntityManager().merge( caminho );
		facadeContext.getEntityManager().flush();

		if ( atualizarEncaminhamento ) {
			processo.setCaminho( caminho );
			facadeContext.getEntityManager().merge( processo );
			facadeContext.getEntityManager().flush();
		}

		facadeContext.getRequest().setXDestiny( "florestal/ProcessoAmbiental/AceitarRecusarLote.jsp?${random}&parecerRecusa="
				+ justificativa + "&resultadoExecucao=" + resultadoExecucao );

		facadeContext.getRequest().setRedirectType( XRequest.REDIRECT );
	}

}
