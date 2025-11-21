package br.com.nexen.florestal.facade.insert;

import java.util.Collection;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoPequenoVolume;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoPequenoVolumeQtdeExploravel;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadePersistAproveitamentoLenhosoPequenoVolume extends
		EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		AproveitamentoLenhosoPequenoVolume aproveitamentoLenhosoPequenoVolume = (AproveitamentoLenhosoPequenoVolume) facadeContext
				.getAttribute(ProcessoBO.PERSISTED_MODEL);

		if (aproveitamentoLenhosoPequenoVolume.getLicenca() == null) {
			persisteEssencia(facadeContext, aproveitamentoLenhosoPequenoVolume);
		}
	}

	@SuppressWarnings("unchecked")
	private void persisteEssencia(
			XFacadeContext facadeContext,
			AproveitamentoLenhosoPequenoVolume aproveitamentoLenhosoPequenoVolume)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> aproveitamentoLenhosoPequenoVolumeQtdeExploraveis = (Collection<AproveitamentoLenhosoPequenoVolumeQtdeExploravel>) session
				.get("essencias");

		if (aproveitamentoLenhosoPequenoVolumeQtdeExploraveis != null) {
			for (AproveitamentoLenhosoPequenoVolumeQtdeExploravel aproveitamentoLenhosoPequenoVolumeQtdeExploravel : aproveitamentoLenhosoPequenoVolumeQtdeExploraveis) {
				aproveitamentoLenhosoPequenoVolumeQtdeExploravel
						.setAproveitamentoLenhosoPequenoVolume(aproveitamentoLenhosoPequenoVolume);
				facadeContext.getEntityManager().persist(
						aproveitamentoLenhosoPequenoVolumeQtdeExploravel);
			}
		}

	}
}
