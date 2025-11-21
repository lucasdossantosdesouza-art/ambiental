/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import java.util.Map;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para inclusão do plantio
 * 
 * @author Marcelo C. Souza
 * @since 21/05/2012
 * 
 */
public class FacadePersistPlantio extends EmptyFacade {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		Object obj = facadeContext.getAttribute(ProcessoBO.PERSISTED_MODEL);
		if (!(obj instanceof Processo)) {
			Map<String, Object> blocosDetalhamento = (Map<String, Object>) facadeContext
					.getRequest().getSession()
					.getAttribute("blocosDetalhamento");

			if (blocosDetalhamento == null) {
				blocosDetalhamento = facadeContext.getFields();
			}
			Validator.assertRequiredAtLeast(
					"Pelo menos um Clone ou Semente deve ser Selecionado!",
					blocosDetalhamento.get("Plantio_procedenciaClone"),
					blocosDetalhamento.get("Plantio_procedenciaMelhoramento"));

			String clone = blocosDetalhamento.get("Plantio_procedenciaClone")
					.toString();
			String semente = blocosDetalhamento.get(
					"Plantio_procedenciaMelhoramento").toString();

			if (clone.equals("") && semente.equals("")) {
				throw new FacadeInfoException(
						"Pelo menos um Clone ou Semente deve ser Selecionado!");
			}
		}
	}

}
