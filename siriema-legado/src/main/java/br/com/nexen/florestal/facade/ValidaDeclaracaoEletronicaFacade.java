package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.DeclaracaoAtividadeIsentas;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.Validator;

public class ValidaDeclaracaoEletronicaFacade extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Validator.assertRequired(
				facadeContext.getFields().get("codigoSeguranca"),
				"Favor informar o código de segurança.");

		String codigoSeguranca = facadeContext.getFields()
				.get("codigoSeguranca").toString();
		DeclaracaoAtividadeIsentas da = DeclaracaoAtividadeIsentas
				.findByCodigoSeguranca(codigoSeguranca);
		if (da == null) {
			facadeContext.getRequest().getHttpRequest()
					.setAttribute("msg", "O código de segurança não é válido.");
			facadeContext.getRequest().setXDestiny(
					"main/documento/declaracaoinvalida.jsp");
		} else if (da.getStatus().equals(DeclaracaoAtividadeIsentas.CANCELADO)) {
			facadeContext.getRequest().getHttpRequest()
					.setAttribute("msg", "Essa Declaração está cancelada.");
			facadeContext.getRequest().setXDestiny(
					"main/documento/declaracaoinvalida.jsp");
		} else {
			facadeContext.setAttribute("declaracaoAtividadeIsentas", da);
			facadeContext.getRequest().setAnonymous(true);
			FacadeImprimeDeclaracaoAtividadeIsentas facadeImprime = new FacadeImprimeDeclaracaoAtividadeIsentas();
			facadeImprime.execute(facadeContext);
			facadeContext.getRequest().setRedirectType(XRequest.DISPATCH);
		}

	}

}
