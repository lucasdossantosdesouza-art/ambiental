/**
 * 
 */
package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 09/12/2010
 */
public class FacadeBeforeUpdateBoleto extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade.XFacadeContext
	 * )
	 */
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Validator.assertRequired(facadeContext.getRequest().getXOId(),
				"Código de identificação do boleto obrigatório!");

		Boleto boleto = Boleto.findByPrimaryKey(facadeContext.getRequest().getXOId());
		if (boleto != null) {

			// O boleto só pode ser alterado enquanto estiver com a situação de emitido.
			if (boleto.getSituacaoBoleto() != Boleto.SituacaoBoleto.EMITIDO) {
				FacadeUtil.sendMessage(facadeContext, "O boleto está "
						+ boleto.getSituacaoBoleto().getNome()
						+ ", logo não pode ser alterado!");
			} else {
//				facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
				facadeContext.getRequest().getHttpRequest().setAttribute("boleto", boleto);
				facadeContext.getRequest().setXDestiny(
						"florestal/Boleto/Edit.jsp?OId="
								+ facadeContext.getRequest().getXOId());
			}
		} else {
			throw new FacadeErrorException(
					"Boleto não encontrado, contate o administrador!");
		}
	}
}
