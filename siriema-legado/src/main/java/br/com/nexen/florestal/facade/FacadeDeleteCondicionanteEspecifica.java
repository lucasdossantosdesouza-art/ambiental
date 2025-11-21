package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.CondicionanteEspecifica;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeDelete;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Module;
import br.com.nexen.xfweb.util.SecurityUtil;

public class FacadeDeleteCondicionanteEspecifica extends FacadeDelete {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession()
				.getAttribute("FLORESTAL.PESSOA");

		Integer oid = facadeContext.getRequest().getXOId();
		Integer modId = facadeContext.getRequest().getXModId();

		CondicionanteEspecifica condicionanteEspecifica = CondicionanteEspecifica
				.findByPrimaryKey(oid);

		if (!pessoa.isTecnico()) {
			throw new FacadeInfoException(
					"Apenas o técnico que cadastrou a condicionante, ou um revisor, pode excluí-la.");
		}
		Module module = Module.findByPrimaryKey(modId);

		boolean mesmoTecnico = condicionanteEspecifica.getTecnico()
				.getPkPessoa().equals(pessoa.getPkPessoa());

		boolean revisor = SecurityUtil.isRevisor(facadeContext, module);

		if (!mesmoTecnico && !revisor) {
			throw new FacadeInfoException(
					"Apenas o técnico que cadastrou a condicionante, "
							+ "ou um revisor, pode excluí-la.");
		}

	}
}
