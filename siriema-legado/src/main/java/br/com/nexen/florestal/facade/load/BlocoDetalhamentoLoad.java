/**
 * 
 */
package br.com.nexen.florestal.facade.load;

import java.util.List;

import br.com.nexen.florestal.bo.BlocoDetalhamentoBO;
import br.com.nexen.florestal.model.BlocoDetalhamento;
import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para carregar os blocos de detalhamentos
 * 
 * @author Daniel Pires Martins
 * @since 21/07/2011
 */
public class BlocoDetalhamentoLoad extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Processo processo;

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		// Valida o código do processo
		Validator.assertRequired( facadeContext.getRequest().getXOId(), "Código do processo obrigatório!" );

		Integer pkProcesso = facadeContext.getRequest().getXOId();

		this.processo = Processo.findByPrimaryKey( pkProcesso );

		// Valida se existe este processo
		Validator.assertNotNull( this.processo, "Processo obrigatório!" );
	}

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		BlocoDetalhamentoBO blocoDetalhamentoBO = new BlocoDetalhamentoBO( facadeContext );
		Empreendimento empreendimento = this.processo.getEmpreendimento();

		// Recupera a lista de blocos de detalhamentos referentes ao processo
		List<BlocoDetalhamento> blocos =
				BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso( this.processo.getTipoProcesso(), empreendimento.getTipoEmpreendimento() );
		facadeContext.getRequest().getHttpRequest().setAttribute( "blocos", blocos );

		// Carrega as informações dos blocos de detalhamentos
		facadeContext.getRequest().getHttpRequest().setAttribute( "detalhe", blocoDetalhamentoBO.carregarBlocoDetalhamento( this.processo ) );
	}
}
