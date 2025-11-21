package br.com.nexen.florestal.facade.insert;

import java.util.Collection;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhoso;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoDestinoMaterial;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadePersistAproveitamentoLenhoso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		AproveitamentoLenhoso aproveitamentoLenhoso = (AproveitamentoLenhoso) facadeContext
				.getAttribute(ProcessoBO.PERSISTED_MODEL);

		if (aproveitamentoLenhoso.getLicenca() == null) {
			/**
			 * Persiste a Essencia
			 */
			persisteEssencia(facadeContext, aproveitamentoLenhoso);
		}

	}

	@SuppressWarnings("unchecked")
	private void persisteEssencia(XFacadeContext facadeContext,
			AproveitamentoLenhoso aproveitamentoLenhoso)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<AproveitamentoLenhosoDestinoMaterial> aproveitamentoLenhosoDestinosMateriais = (Collection<AproveitamentoLenhosoDestinoMaterial>) session
				.get("essencias");
		// if ( aproveitamentoLenhosoDestinosMateriais == null
		// || aproveitamentoLenhosoDestinosMateriais.isEmpty() ) {
		// throw new FacadeException(
		// "Nenhuma Espécie Cadastrada, favor verifique!" );
		// }

		if (aproveitamentoLenhosoDestinosMateriais != null) {
			for (AproveitamentoLenhosoDestinoMaterial aproveitamentoLenhosoDestinoMaterial : aproveitamentoLenhosoDestinosMateriais) {
				aproveitamentoLenhosoDestinoMaterial
						.setAproveitamentoLenhoso(aproveitamentoLenhoso);
				facadeContext.getEntityManager().persist(
						aproveitamentoLenhosoDestinoMaterial);
			}
		}

	}

}
