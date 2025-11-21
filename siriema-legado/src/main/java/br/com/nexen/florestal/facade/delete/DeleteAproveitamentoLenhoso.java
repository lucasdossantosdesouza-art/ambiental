package br.com.nexen.florestal.facade.delete;

import javax.persistence.Query;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhoso;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DeleteAproveitamentoLenhoso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		AproveitamentoLenhoso aproveitamentoLenhoso =
				(AproveitamentoLenhoso) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if ( aproveitamentoLenhoso != null && aproveitamentoLenhoso.getPkAproveitamentoLenhoso() != null ) {

			/**
			 * Exclui as Essências
			 */
			String qryString =
					"Delete From AproveitamentoLenhosoDestinoMaterial svdm Where svdm.aproveitamentoLenhoso.pkAproveitamentoLenhoso = :pkAproveitamentoLenhoso";
			Query query = facadeContext.getEntityManager().createQuery( qryString );
			query.setParameter( "pkAproveitamentoLenhoso", aproveitamentoLenhoso.getPkAproveitamentoLenhoso() );
			query.executeUpdate();
		}
	}

}
