package br.com.nexen.florestal.facade;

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
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.Validator;

public class FacadePreCancelarEncaminhamento extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Processo processo;

	private PessoaFisica tecnico;

	private Caminho caminho;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		XRequest request = facadeContext.getRequest();

		PessoaProcesso pessoaProcesso = null;
		Integer oId = facadeContext.getRequest().getXOId();
		if ( oId != null && oId > 0 ) {
			pessoaProcesso = PessoaProcesso.findByPrimaryKey( oId );
			if ( pessoaProcesso != null ) {
				this.processo = pessoaProcesso.getProcesso();
				this.tecnico = (PessoaFisica) PessoaFisica.findByUser( facadeContext.getRequest().getLoginUser().getPkUser() );
				Validator.assertNotNull( this.tecnico, "Técnico obrigatório para realizar esta operação." );

				/**
				 * 
				 * Só Cancela o Encaminhamento Se o Usuário Logado for o Responsável pelo Processo e
				 * Se apresenta algum Encaminhamento Pendente
				 * 
				 */

				try {
					if ( processo.getCaminho().getTecnico().getPkPessoa() == null
							|| !processo.getCaminho().getTecnico().getPkPessoa().equals( this.tecnico.getPkPessoa() ) ) {
						FacadeUtil.sendMessage( facadeContext, "O Encaminhamento não pode ser Cancelado, pois você não é o Usuário Responsável!" );
					} else {
						this.caminho =
								Caminho.findByProcessoEncaminhamentoPendente( processo.getPkProcesso(), Caminho.StatusEncaminhamento.PENDENTE );
						if ( this.caminho == null ) {
							FacadeUtil.sendMessage( facadeContext, "Não Existe Encaminhamento Pendente de Aceitação para ser Cancelado nesse Processo!" );
						} else {
							facadeContext.getRequest().getHttpRequest().setAttribute( "ModId", facadeContext.getRequest().getXModId() );
							request.setXDestiny( "florestal/ProcessoAmbiental/CancelarEncaminhamento.jsp?OId="
									+ facadeContext.getRequest().getXOId()
									+ "&ModId="
									+ facadeContext.getRequest().getXModId() );

						}
					}
				} catch ( NullPointerException e ) {
					FacadeUtil.sendMessage( facadeContext, "O Encaminhamento não pode ser Cancelado, pois você não é o Usuário Responsável" );
				}
			}
		}

	}
}
