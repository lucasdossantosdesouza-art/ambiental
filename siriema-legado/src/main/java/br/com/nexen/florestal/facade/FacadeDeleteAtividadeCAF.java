package br.com.nexen.florestal.facade;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import br.com.nexen.florestal.model.PessoaAtividade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteAtividadeCAF extends EmptyFacade{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		List<PessoaAtividade> atividades = (List<PessoaAtividade>) facadeContext.getRequest().getSession(true).getAttribute("atividades");
		List<PessoaAtividade> new_atividades = new ArrayList<PessoaAtividade>();
		
		Integer fkAtividade = new Integer(facadeContext.getRequest().getParameter("fkAtividade").toString());
		PessoaAtividade pa = PessoaAtividade.findByPrimaryKey(fkAtividade);
		for (ListIterator<PessoaAtividade> iter = atividades.listIterator(); iter.hasNext();) {
			PessoaAtividade pessoaAtividade = (PessoaAtividade) iter.next();
			if (pessoaAtividade.getPkPessoaAtividade() == null || 
					!pessoaAtividade.getPkPessoaAtividade().equals(fkAtividade)){
				new_atividades.add(pessoaAtividade);
			}
		}
		if (new_atividades.isEmpty()){
			throw new FacadeWarnException("Pelo menos uma Atividade deve estar Selecionada. Selecione a Nova Atividade antes de Excluir Esta");
		}
		facadeContext.getRequest().getSession(true).setAttribute("atividades", new_atividades);
		pa = facadeContext.getEntityManager().merge(pa); 
		facadeContext.getEntityManager().remove(pa);

	} 


}
