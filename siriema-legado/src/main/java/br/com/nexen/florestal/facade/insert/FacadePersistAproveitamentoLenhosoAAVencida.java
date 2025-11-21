package br.com.nexen.florestal.facade.insert;

import java.util.Collection;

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

public class FacadePersistAproveitamentoLenhosoAAVencida extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida = (AproveitamentoLenhosoAAVencida) facadeContext
				.getAttribute(ProcessoBO.PERSISTED_MODEL);

		if (aproveitamentoLenhosoAAVencida.getLicenca() == null) {

			/**
			 * Persiste a Essencia
			 */
			persisteEssencia(facadeContext, aproveitamentoLenhosoAAVencida);
		}

	}

	@SuppressWarnings("unchecked")
	private void persisteEssencia(XFacadeContext facadeContext,
			AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<AproveitamentoLenhosoAAVencidaDestinoMaterial> aproveitamentoLenhosoAAVencidaDestinosMateriais = (Collection<AproveitamentoLenhosoAAVencidaDestinoMaterial>) session
				.get("essencias");

		if (aproveitamentoLenhosoAAVencidaDestinosMateriais != null) {
			for (AproveitamentoLenhosoAAVencidaDestinoMaterial aproveitamentoLenhosoAAVencidaDestinoMaterial : aproveitamentoLenhosoAAVencidaDestinosMateriais) {
				aproveitamentoLenhosoAAVencidaDestinoMaterial
						.setAproveitamentoLenhosoAAVencida(aproveitamentoLenhosoAAVencida);
				facadeContext.getEntityManager().persist(
						aproveitamentoLenhosoAAVencidaDestinoMaterial);
			}
		}

	}

}
