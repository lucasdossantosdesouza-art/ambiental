package br.com.nexen.florestal.facade.delete;

import javax.persistence.Query;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoPequenoVolume;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DeleteAproveitamentoLenhosoPequenoVolume extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		AproveitamentoLenhosoPequenoVolume aproveitamentoLenhosoPequenoVolume =
				(AproveitamentoLenhosoPequenoVolume) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if ( aproveitamentoLenhosoPequenoVolume != null
				&& aproveitamentoLenhosoPequenoVolume.getPkAproveitamentoLenhosoPequenoVolume() != null ) {

			/**
			 * Exclui as Essências
			 */
			String qryString =
					"Delete From AproveitamentoLenhosoPequenoVolumeQtdeExploravel alpvqe Where alpvqe.aproveitamentoLenhosoPequenoVolume.pkAproveitamentoLenhosoPequenoVolume = :pkAproveitamentoLenhosoPequenoVolume";
			Query query = facadeContext.getEntityManager().createQuery( qryString );
			query.setParameter( "pkAproveitamentoLenhosoPequenoVolume", aproveitamentoLenhosoPequenoVolume.getPkAproveitamentoLenhosoPequenoVolume() );
			query.executeUpdate();
		}
	}

}
