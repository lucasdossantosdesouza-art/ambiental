package br.com.nexen.florestal.facade;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import br.com.nexen.florestal.model.Atividade;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaAtividade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

public class FacadeUpdateAtividadeCAF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void execute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		List<PessoaAtividade> atividades = new ArrayList<PessoaAtividade>();

		Integer fkAtividade = new Integer(facadeContext.getFields().get(
				"atividade.pkAtividade").toString());
		Integer fkPessoa = new Integer(facadeContext.getFields()
				.get("fkPessoa").toString());

		// Recuperando os valores da sessao se existirem
		if (facadeContext.getRequest().getSession(true).getAttribute(
				"atividades") != null) {
			atividades = (List<PessoaAtividade>) facadeContext.getRequest().getSession(true)
					.getAttribute("atividades");

			// Verificando se a atividade ja esta associada ao CAF
			for (ListIterator<PessoaAtividade> iter = atividades.listIterator(); iter.hasNext();) {

				PessoaAtividade pessoaAtividade = (PessoaAtividade) iter.next();
				if (pessoaAtividade.getAtividade().getPkAtividade().equals(fkAtividade)) {
					throw new FacadeInfoException(
							"Essa atividade já está associada ao CAF.");
				}
			}
		}

		PessoaAtividade pessoaAtividade = new PessoaAtividade();
		pessoaAtividade.setAtividade(Atividade.findByPrimaryKey(fkAtividade));
		pessoaAtividade.setPessoa(Pessoa.findPessoaByPrimaryKey(fkPessoa));
		atividades.add(pessoaAtividade);


		facadeContext.getEntityManager().persist(pessoaAtividade);

		facadeContext.getRequest().getSession(true).setAttribute("atividades",
				atividades);
		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);

	}

}
