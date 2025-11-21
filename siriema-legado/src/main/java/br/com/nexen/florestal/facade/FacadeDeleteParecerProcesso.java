package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.ParecerProcesso;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * 
 * @author Marcelo C.Souza
 * 
 */
public class FacadeDeleteParecerProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade
	 * .XFacadeContext)
	 */
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession()
				.getAttribute("FLORESTAL.PESSOA");
		ParecerProcesso parecerProcesso = ParecerProcesso.findByPrimaryKey(facadeContext
				.getRequest().getXOId());

		if (pessoa != null) {
			// 2. Verificar se o técnico que está excluindo o parecer é o
			// mesmo que o cadastrou
			if (!this.isOwner(pessoa.getPkPessoa(), parecerProcesso)) {
				throw new FacadeWarnException("Usuário sem permissão.");
			}
			facadeContext.setAttribute("parecerProcesso", parecerProcesso);
		}
		if (parecerProcesso.getStatusParecer() != null) {
			if(ParecerProcesso.CONCLUIDO.equals(parecerProcesso.getStatusParecer())) {
				throw new FacadeWarnException("Não é possível excluir um Parecer de um processo que já foi encaminhado. " +
						"Se necessário, crie um novo Parecer.");
			}
		}

		parecerProcesso.setStatusParecer(ParecerProcesso.EXCLUIDO);
		parecerProcesso = facadeContext.getEntityManager().merge(parecerProcesso);
		facadeContext.getEntityManager().persist(parecerProcesso);
	}

	/**
	 * Método para verificar se o usuário de alteração eh o mesmo de inclusão.
	 * 
	 * @param pkPessoa
	 * @return boolean
	 */
	private boolean isOwner(Integer pkPessoa, ParecerProcesso parecerProcesso) {
		if (parecerProcesso != null && pkPessoa > 0) {
			return parecerProcesso.getPessoa().getPkPessoa().equals(pkPessoa);
		}
		return false;
	}

}