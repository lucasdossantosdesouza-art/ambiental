package br.com.nexen.florestal.facade.insert;

import java.text.SimpleDateFormat;
import java.util.Date;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 22/10/2010
 */
public class FacadeInsertCoeficienteTMF extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb
	 * .facade.XFacadeContext)
	 */
	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		if (facadeContext.getFields().get("active") == null) {
			facadeContext.getFields().put("active", "0");
		}

		Validator.assertRequired(facadeContext.getFields().get("dataCadastro"),
				"Data de cadastro obrigatória!");

		if (facadeContext.getFields().get("precoPautaInicial") == null
				&& facadeContext.getFields().get("precoPautaFinal") == null) {
			throw new FacadeErrorException("Pauta Inicial e Final não podem ser ambas vazias!");
		}

		Validator.assertRequired(facadeContext.getFields().get("percentualTMF"),
				"Percentual da TMF obrigatório!");

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");

		// Recupera a data do sistema para incluir no banco de dados.
		facadeContext.getFields().put("dataCadastro", sdf.format(new Date()));

		Pessoa pessoa = Pessoa.findByUser(facadeContext.getRequest().getLoginUser().getPkUser());
		if (pessoa != null) {
			facadeContext.getFields().put("pessoa.pkPessoa", pessoa.getPkPessoa());
		} else {
			throw new FacadeErrorException("Não foi possível recuperar o usuário desta operação!");
		}
	}
}
