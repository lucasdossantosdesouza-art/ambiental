package br.com.nexen.florestal.facade.delete;

import javax.persistence.Query;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.SupressaoVegetalFaixaServidao;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DeleteSupressaoVegetalFaixaServidao extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		SupressaoVegetalFaixaServidao supressaoVegetal =
				(SupressaoVegetalFaixaServidao) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if ( supressaoVegetal != null && supressaoVegetal.getPkSupressaoVegetalFaixaServidao() != null ) {

			/**
			 * Exclui as Essências
			 */
			String qryString =
					"Delete From SupressaoVegetalFaixaServidaoDestinoMaterial svdm Where svdm.supressaoVegetalFaixaServidao.pkSupressaoVegetalFaixaServidao = :pkSupressaoVegetalFaixaServidao";
			Query query = facadeContext.getEntityManager().createQuery( qryString );
			query.setParameter( "pkSupressaoVegetalFaixaServidao", supressaoVegetal.getPkSupressaoVegetalFaixaServidao());
			query.executeUpdate();
		}
	}

}
