package br.com.nexen.florestal.facade.insert;

import java.util.Collection;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.Tct;
import br.com.nexen.florestal.model.detalhe.TctImovelBeneficiado;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadePersistTct extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Tct tct = (Tct) facadeContext.getAttribute(ProcessoBO.PERSISTED_MODEL);

		if (tct.getLicenca() == null) {

			/**
			 * Persiste o Imóvel
			 */
			persisteImovel(facadeContext, tct);
		}
	}

	@SuppressWarnings("unchecked")
	private void persisteImovel(XFacadeContext facadeContext, Tct tct)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<TctImovelBeneficiado> tctImoveisBeneficiados = (Collection<TctImovelBeneficiado>) session
				.get("imoveis");
		// if ( exploracaoVegetalDestinosMateriais == null
		// || exploracaoVegetalDestinosMateriais.isEmpty() ) {
		// throw new FacadeException(
		// "Nenhuma Espécie Cadastrada, favor verifique!" );
		// }

		if (tctImoveisBeneficiados != null) {
			for (TctImovelBeneficiado tctImovelBeneficiado : tctImoveisBeneficiados) {
				tctImovelBeneficiado.setTct(tct);
				facadeContext.getEntityManager().persist(tctImovelBeneficiado);
			}
		}

	}

}
