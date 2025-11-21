/**
 * 
 */
package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 06/12/2010
 */
public class FacadeDeleteBoleto extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb.facade.
	 * XFacadeContext)
	 */
	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Validator.assertRequired(facadeContext.getRequest().getXOId(),
				"Código de identificação do boleto obrigatório!");
		Validator.assertRequired(facadeContext.getFields().get("observacao"),
				"Descreva o motivo do cancelamento!");

		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser(facadeContext.getRequest().getLoginUser()
				.getPkUser());
		if (tecnico != null) {
			facadeContext.getFields().put("tecnico.pkPessoa", tecnico.getPkPessoa());
			facadeContext.getFields().put("centroInformacao.pkCentroInformacao",
					tecnico.getPropriedadesTecnico().getCentroInformacao().getPkCentroInformacao());
		} else {
			throw new FacadeErrorException(
					"Não foi possível recuperar o usuário desta operação!");
		}

		// Situação de cancelado
		facadeContext.getFields().put("situacaoBoleto", 3);
	}
}
