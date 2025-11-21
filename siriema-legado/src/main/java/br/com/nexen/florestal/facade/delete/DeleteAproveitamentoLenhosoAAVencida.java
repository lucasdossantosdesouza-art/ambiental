package br.com.nexen.florestal.facade.delete;

import javax.persistence.Query;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoAAVencida;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DeleteAproveitamentoLenhosoAAVencida extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida =
				(AproveitamentoLenhosoAAVencida) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if ( aproveitamentoLenhosoAAVencida != null
				&& aproveitamentoLenhosoAAVencida.getPkAproveitamentoLenhosoAAVencida() != null ) {

			/**
			 * Exclui as Essências
			 */
			String qryString =
					"Delete From AproveitamentoLenhosoAAVencidaDestinoMaterial alvdm Where alvdm.aproveitamentoLenhosoAAVencida.pkAproveitamentoLenhosoAAVencida = :pkAproveitamentoLenhosoAAVencida";
			Query query = facadeContext.getEntityManager().createQuery( qryString );
			query.setParameter( "pkAproveitamentoLenhosoAAVencida", aproveitamentoLenhosoAAVencida.getPkAproveitamentoLenhosoAAVencida() );
			query.executeUpdate();
		}
	}

}
