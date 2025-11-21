package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaAtividade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

public class FacadeVerificaAtividadeCAF extends EmptyFacade {
	
 
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException,
			FacadeWarnException {

		Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(
				Integer.valueOf(facadeContext.getFields().get("pessoa.pkPessoa").toString()));
		Iterator<PessoaAtividade> pessoaAtividade = PessoaAtividade.findByPessoa(pessoa.getPkPessoa());
		if (pessoaAtividade == null) {
			throw new FacadeInfoException(
					"Adicione pelo menos uma Atividade antes de solicitar o CAF.");
		}
		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
	}

}
