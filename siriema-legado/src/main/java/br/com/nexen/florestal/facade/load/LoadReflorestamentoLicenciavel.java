package br.com.nexen.florestal.facade.load;

import java.util.List;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.ReflorestamentoLicenciavel;
import br.com.nexen.florestal.model.detalhe.ReflorestamentoLicenciavelPlantio;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class LoadReflorestamentoLicenciavel extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );

		ReflorestamentoLicenciavel reflorestamentoLicenciavel =
				(ReflorestamentoLicenciavel) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );
		if ( reflorestamentoLicenciavel != null
				&& reflorestamentoLicenciavel.getPkReflorestamentoLicenciavel() != null ) {
			/**
			 * Carrega os dados do Plantio
			 */
			List<ReflorestamentoLicenciavelPlantio> essenciasPlantio =
					ReflorestamentoLicenciavelPlantio.findAllByReflorestamentoLicenciavel( reflorestamentoLicenciavel );
			session.put( "essenciasPlantio", essenciasPlantio );
		}
	}

}
