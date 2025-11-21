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
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 10/12/2010
 */
public class FacadeBeforeDeleteBoleto extends EmptyFacade {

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

			// O boleto só pode ser alterado enquanto estiver com a situação diferente de
			// pago
			if (boleto.getSituacaoBoleto() == Boleto.SituacaoBoleto.PAGO) {
				FacadeUtil.sendMessage(facadeContext, "O boleto está "
						+ boleto.getSituacaoBoleto().getNome()
						+ ", logo não pode ser cancelado!");
			} else {
				facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
				facadeContext.getRequest().setXDestiny(
						"florestal/Boleto/Delete.jsp?OId="
								+ facadeContext.getRequest().getXOId());
			}
		} else {
			throw new FacadeErrorException(
					"Boleto não encontrado, contate o administrador!");
		}
	}
}
