package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Etapa;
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

public class FacadePreFormarProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		XRequest request = facadeContext.getRequest();

		PessoaProcesso pessoaProcesso = null;
		Integer oId = facadeContext.getRequest().getXOId();
		if ( oId != null && oId > 0 ) {
			pessoaProcesso = PessoaProcesso.findByPrimaryKey( oId );
			if ( pessoaProcesso != null ) {
				Processo processo = pessoaProcesso.getProcesso();
				if ( processo.getCaminho().getEtapa().getTipo() != Etapa.PRE_PROCESSO ) {
					FacadeUtil.sendMessage( facadeContext, "Processo Já Formado!" );
					// if (!processo.getNumero().contains("PRE")) {
					// FacadeUtil.sendMessage(facadeContext, "Processo Já Formado!");
				} else {
					facadeContext.getRequest().getHttpRequest().setAttribute( "ModId", facadeContext.getRequest().getXModId() );
					request.setXDestiny( "florestal/ProcessoAmbiental/FormarProcesso.jsp?OId="
							+ facadeContext.getRequest().getXOId() + "&ModId="
							+ facadeContext.getRequest().getXModId() );
				}
			}
		}

	}
}
