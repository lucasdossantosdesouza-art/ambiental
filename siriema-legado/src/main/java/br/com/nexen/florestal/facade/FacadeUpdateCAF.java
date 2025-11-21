package br.com.nexen.florestal.facade;

import java.util.List;
import java.util.ListIterator;

import javax.persistence.Query;

import br.com.nexen.florestal.model.PessoaAtividade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

public class FacadeUpdateCAF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException,
			FacadeWarnException {

		if (facadeContext.getRequest().getSession(true).getAttribute(
				"atividades") == null) {
			throw new FacadeInfoException("Adicione pelo menos uma Atividade.");
		}
	}

	@SuppressWarnings("unchecked")
	public void execute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		Integer fkPessoa = new Integer(facadeContext.getFields()
				.get("fkPessoa").toString());

		List<PessoaAtividade> atividades = (List<PessoaAtividade>) facadeContext
				.getRequest().getSession(true).getAttribute("atividades");
		if (atividades != null && !atividades.isEmpty()) {
			String qry = "Delete From PessoaAtividade Where pessoa.pkPessoa = :fkPessoa";
			Query query = facadeContext.getEntityManager().createQuery(qry);
			query.setParameter("fkPessoa", fkPessoa);
			query.executeUpdate();
			
			for (ListIterator<PessoaAtividade> iter = atividades.listIterator(); iter
					.hasNext();) {
				PessoaAtividade pessoaAtividade = (PessoaAtividade) iter.next();
				pessoaAtividade = facadeContext.getEntityManager().merge(pessoaAtividade); //Inclui (Marcelo)
				facadeContext.getEntityManager().persist(pessoaAtividade);
			}
		}
		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
	}

}
