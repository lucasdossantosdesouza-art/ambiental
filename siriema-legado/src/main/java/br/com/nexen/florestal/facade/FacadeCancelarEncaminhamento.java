package br.com.nexen.florestal.facade;

import java.util.Date;

import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.model.Caminho.StatusEncaminhamento;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeCancelarEncaminhamento extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Processo processo;

	private Caminho caminho;

	private PessoaFisica tecnico;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		this.tecnico = (PessoaFisica) PessoaFisica.findByUser( facadeContext.getRequest().getLoginUser().getPkUser() );

		PessoaProcesso pessoaProcesso = null;
		Integer oId = facadeContext.getRequest().getXOId();
		if ( oId != null && oId > 0 ) {
			pessoaProcesso = PessoaProcesso.findByPrimaryKey( oId );
			if ( pessoaProcesso != null ) {
				this.processo = pessoaProcesso.getProcesso();
				this.caminho =
						Caminho.findByProcessoEncaminhamentoPendente( processo.getPkProcesso(), Caminho.StatusEncaminhamento.PENDENTE );
				this.caminho.setStatusEncaminhamento( StatusEncaminhamento.CANCELADO );
				this.caminho.setParecerRecusa( "Encaminhamento Cancelado p/" + this.tecnico.getNome() );
				this.caminho.setDataSaida( new Date() );
				this.caminho = facadeContext.getEntityManager().merge( this.caminho );
				facadeContext.getEntityManager().persist( this.caminho );

			}
		}
	}
}
