package br.com.nexen.florestal.facade.insert;

import java.util.Collection;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.ManejoFlorestal;
import br.com.nexen.florestal.model.detalhe.ManejoFlorestalVolumeExploravel;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadePersistManejoFlorestal extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		ManejoFlorestal manejoFlorestal = (ManejoFlorestal) facadeContext
				.getAttribute(ProcessoBO.PERSISTED_MODEL);

		if (manejoFlorestal.getLicenca() == null) {
			/**
			 * Persiste a Essencia
			 */
			persisteEssencia(facadeContext, manejoFlorestal);
		}

	}

	@SuppressWarnings("unchecked")
	private void persisteEssencia(XFacadeContext facadeContext,
			ManejoFlorestal manejoFlorestal) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<ManejoFlorestalVolumeExploravel> manejoFlorestalVolumesExploraveis = (Collection<ManejoFlorestalVolumeExploravel>) session
				.get("essencias");
		// if ( manejoFlorestalVolumesExploraveis == null
		// || manejoFlorestalVolumesExploraveis.isEmpty() ) {
		// throw new FacadeException(
		// "Nenhuma Espécie Cadastrada, favor verifique!" );
		// }

		if (manejoFlorestalVolumesExploraveis != null) {
			for (ManejoFlorestalVolumeExploravel manejoFlorestalVolumeExploravel : manejoFlorestalVolumesExploraveis) {
				manejoFlorestalVolumeExploravel
						.setManejoFlorestal(manejoFlorestal);
				facadeContext.getEntityManager().persist(
						manejoFlorestalVolumeExploravel);
			}
		}

	}

}
