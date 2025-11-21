/**
 * 
 */
package br.com.nexen.florestal.facade.update;

import br.com.nexen.florestal.bo.BlocoDetalhamentoBO;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * Classe de edição do bloco de detalhamento
 * 
 * @author Daniel Pires
 * @since 18/07/2011
 */
public class BlocoDetalhamentoUpdate extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.florestal.facade.insert.FacadeInsertProcesso#execute(br.com.nexen.xfweb.facade.XFacadeContext
	 * )
	 */
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeWarnException, FacadeErrorException, FacadeException {
		BlocoDetalhamentoBO blocoDetalhamentoBO = new BlocoDetalhamentoBO( facadeContext );

		// Recupera o processo
		Integer pkProcesso = facadeContext.getRequest().getXOId();
		Processo processo = Processo.findByPrimaryKey( pkProcesso );

		processo = facadeContext.getEntityManager().merge( processo );

		// Remove os blocos de detalhamentos
		blocoDetalhamentoBO.removerBlocosDetalhamento( processo );

		// Salva os blocos de detalhamentos
		blocoDetalhamentoBO.saveOrUpdate( processo, facadeContext );
	}
}