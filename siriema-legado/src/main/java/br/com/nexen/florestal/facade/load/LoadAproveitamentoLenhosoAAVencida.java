package br.com.nexen.florestal.facade.load;

import java.util.List;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoAAVencida;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoAAVencidaDestinoMaterial;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class LoadAproveitamentoLenhosoAAVencida extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );

		AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida =
				(AproveitamentoLenhosoAAVencida) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );
		if ( aproveitamentoLenhosoAAVencida != null
				&& aproveitamentoLenhosoAAVencida.getPkAproveitamentoLenhosoAAVencida() != null ) {

			/**
			 * Carrega as Essências
			 */
			List<AproveitamentoLenhosoAAVencidaDestinoMaterial> essencias =
					AproveitamentoLenhosoAAVencidaDestinoMaterial.findAllByAproveitamentoLenhosoAAVencida( aproveitamentoLenhosoAAVencida );
			session.put( "essencias", essencias );
		}
	}

}
