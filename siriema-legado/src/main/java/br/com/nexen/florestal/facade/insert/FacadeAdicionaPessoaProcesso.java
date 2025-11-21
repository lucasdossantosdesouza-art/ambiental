package br.com.nexen.florestal.facade.insert;

import java.util.List;
import java.util.ListIterator;

import br.com.nexen.florestal.model.Papel;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeAdicionaPessoaProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void execute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
//		Map<String,Object> fields = facadeContext.getFields();
//		XRequest request = facadeContext.getRequest();
		
		List<PessoaProcesso> pessoas = null;
		Integer fkPessoa = new Integer(facadeContext.getFields().get("fkPessoa").toString());
		Integer fkPapel = new Integer(facadeContext.getFields().get("fkPapel").toString());
		// resgatando os valores da sessao se existirem
		if (facadeContext.getRequest().getSession(true).getAttribute("pessoas") != null) {
			pessoas = (List<PessoaProcesso>) facadeContext.getRequest().getSession(true).getAttribute("pessoas");
			// Verificando se a pessoa ja esta associada ao Processo
			for (ListIterator<PessoaProcesso> iter = pessoas.listIterator(); iter.hasNext();) {
				PessoaProcesso pessoaProcesso = (PessoaProcesso) iter.next();
				if (pessoaProcesso.getPessoa().getPkPessoa().intValue() == fkPessoa
						.intValue()) {
					throw new FacadeInfoException(
							"Essa pessoa já esta associada ao Processo!");
				}
			}
		}
		PessoaProcesso pessoaProcesso = new PessoaProcesso();
		pessoaProcesso.setPessoa(Pessoa.findPessoaByPrimaryKey(fkPessoa));
		pessoaProcesso.setPapel(Papel.findByPrimaryKey(fkPapel));
		
		// Setando o objeto PessoaProcesso de acordo com a pessoa e o
		// papel selecionados na pagina
		pessoas.add(pessoaProcesso);
		facadeContext.getRequest().getSession(true).setAttribute("pessoas", pessoas);

	}

}
