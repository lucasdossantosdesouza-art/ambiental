package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.User;

public class FacadeUpdateEmailUsuario extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		// Pessoa pessoa = (Pessoa) QueryBuilder.findByPrimaryKey(Pessoa.class,
		// facadeContext.getRequest().getXOId(), broker);
		Integer pkPessoa = (Integer) facadeContext.getFields().get("pkPessoa");
		Pessoa pessoa = (Pessoa) Pessoa.findPessoaByPrimaryKey(pkPessoa);
		// User user = User.findByPrimaryKey(pessoa.getFkUser());
		User user = (User) User.findByPrimaryKey(new Integer(pessoa.getUser().getPkUser()));

		if (facadeContext.getFields().containsKey("email")
				&& !facadeContext.getFields().get("email").toString()
						.equalsIgnoreCase("")) {
			pessoa.setEmail(facadeContext.getFields().get("email").toString());
			if (user != null) {
				user
						.setEmail(facadeContext.getFields().get("email")
								.toString());
			}
		}
		facadeContext.getEntityManager().persist(pessoa);
		facadeContext.getEntityManager().persist(user);

	}
}
