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
 * @author Rayner Correa
 * @since 16/08/2013
 */
public class FacadeBeforeDarBaixaBoleto extends EmptyFacade {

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

			if (boleto.getSituacaoBoleto() == Boleto.SituacaoBoleto.PAGO) {
				FacadeUtil.sendMessage(facadeContext, "O boleto já está Pago!");
				
			} else if(boleto.getSituacaoBoleto() == Boleto.SituacaoBoleto.CANCELADO){ 
				FacadeUtil.sendMessage(facadeContext, "O boleto está Cancelado!");
				
			} else if(boleto.getSituacaoBoleto() == Boleto.SituacaoBoleto.RESTITUIDO){ 
				FacadeUtil.sendMessage(facadeContext, "O boleto já foi Restituído!");
				
			} else if(boleto.getSituacaoBoleto() == Boleto.SituacaoBoleto.DUPLICADO){ 
				FacadeUtil.sendMessage(facadeContext, "O boleto está Duplicado!!");
				
			}else {
				facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
				facadeContext.getRequest().setXDestiny(
						"florestal/Boleto/DarBaixa.jsp?OId="
								+ facadeContext.getRequest().getXOId());
			}
		} else {
			throw new FacadeErrorException(
					"Boleto não encontrado, contate o administrador!");
		}
	}
}
