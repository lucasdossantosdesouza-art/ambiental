package br.com.nexen.florestal.facade.delete;

import javax.persistence.Query;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.ReflorestamentoLicenciavel;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DeleteReflorestamentoLicenciavel extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		ReflorestamentoLicenciavel reflorestamentoLicenciavel =
				(ReflorestamentoLicenciavel) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if ( reflorestamentoLicenciavel != null
				&& reflorestamentoLicenciavel.getPkReflorestamentoLicenciavel() != null ) {
			/**
			 * Excluir os dados do Plantio
			 */
			String qryString =
					"Delete From ReflorestamentoLicenciavelPlantio rlp Where rlp.reflorestamentoLicenciavel.pkReflorestamentoLicenciavel = :pkReflorestamentoLicenciavel";
			Query query = facadeContext.getEntityManager().createQuery( qryString );
			query.setParameter( "pkReflorestamentoLicenciavel", reflorestamentoLicenciavel.getPkReflorestamentoLicenciavel() );
			query.executeUpdate();

		}
	}

}
