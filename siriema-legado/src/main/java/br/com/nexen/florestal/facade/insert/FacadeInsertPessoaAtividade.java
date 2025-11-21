package br.com.nexen.florestal.facade.insert;

import java.util.HashMap;
import java.util.Map;

import br.com.nexen.florestal.model.PessoaAtividade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeInsertPessoaAtividade extends FacadeInsert {
 
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		/**
		 * Verifica se a atividade ja esta associada à pessoa
		 */
		StringBuilder qry = new StringBuilder();
		qry.append("select obj from PessoaAtividade obj ");
		qry.append("where obj.atividade.pkAtividade = :fkAtividade ");
		qry.append("and obj.pessoa.pkPessoa = :fkPessoa ");
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("fkAtividade",facadeContext.getFields().get("fkAtividade"));
		parametros.put("fkPessoa" ,facadeContext.getFields().get("fkPessoa"));
		
		PessoaAtividade pessoaAtividade = (PessoaAtividade) QueryUtil.getSingleResult(qry.toString(), parametros);
		if (pessoaAtividade != null) {
			throw new FacadeInfoException("A pessoa já possui esta atividade.");
		}
		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
	}
}
