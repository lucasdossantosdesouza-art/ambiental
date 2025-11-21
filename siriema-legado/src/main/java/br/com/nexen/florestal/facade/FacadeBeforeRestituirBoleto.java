/**
 * 
 */
package br.com.nexen.florestal.facade;

import static br.com.nexen.florestal.model.Boleto.SituacaoBoleto.CANCELADO;
import static br.com.nexen.florestal.model.Boleto.SituacaoBoleto.DUPLICADO;
import static br.com.nexen.florestal.model.Boleto.SituacaoBoleto.PAGO;

import java.util.EnumSet;
import java.util.List;

import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.florestal.model.MovimentoBoleto;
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
 * @since 13/12/2010
 */
public class FacadeBeforeRestituirBoleto extends EmptyFacade {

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
		List<MovimentoBoleto> movimentoBoleto = MovimentoBoleto.findByBoleto(boleto);
		if (boleto != null) {

			if (EnumSet.of(PAGO, CANCELADO, DUPLICADO).contains(boleto.getSituacaoBoleto())) {
				if (!movimentoBoleto.isEmpty()) {
					facadeContext.getRequest().setRedirectType(
							XRequest.REDIRECT);
					facadeContext.getRequest().setXDestiny(
							"florestal/Boleto/Restituir.jsp?OId="
									+ facadeContext.getRequest().getXOId());
				}else {
					FacadeUtil
							.sendMessage(
									facadeContext,
									"Não foi possível realizar a restituição do Boleto selecionado, pois não foram encontradas movimentações de pagamento para o mesmo!");
				}
			}else {
				FacadeUtil.sendMessage(facadeContext, "O boleto está "
						+ boleto.getSituacaoBoleto().getNome()
						+ ", logo não pode ser restituído!");
			}
			
		} else {
			throw new FacadeErrorException(
					"Boleto não encontrado, contate o administrador!");
		}
	}
}
