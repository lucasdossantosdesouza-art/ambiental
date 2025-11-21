package br.com.nexen.florestal.facade.insert;

import java.util.Collection;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.ExploracaoVegetal;
import br.com.nexen.florestal.model.detalhe.ExploracaoVegetalDestinoMaterial;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadePersistExploracaoVegetal extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		ExploracaoVegetal exploracaoVegetal = (ExploracaoVegetal) facadeContext
				.getAttribute(ProcessoBO.PERSISTED_MODEL);

		if (exploracaoVegetal.getLicenca()==null) {
			/**
			 * Persiste a Essencia
			 */
			persisteEssencia(facadeContext, exploracaoVegetal);
		}

	}

	@SuppressWarnings("unchecked")
	private void persisteEssencia(XFacadeContext facadeContext,
			ExploracaoVegetal exploracaoVegetal) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<ExploracaoVegetalDestinoMaterial> exploracaoVegetalDestinosMateriais = (Collection<ExploracaoVegetalDestinoMaterial>) session
				.get("essencias");

		if (exploracaoVegetalDestinosMateriais != null) {
			for (ExploracaoVegetalDestinoMaterial exploracaoVegetalDestinoMaterial : exploracaoVegetalDestinosMateriais) {
				exploracaoVegetalDestinoMaterial
						.setExploracaoVegetal(exploracaoVegetal);
				facadeContext.getEntityManager().persist(
						exploracaoVegetalDestinoMaterial);
			}
		}

	}

}
