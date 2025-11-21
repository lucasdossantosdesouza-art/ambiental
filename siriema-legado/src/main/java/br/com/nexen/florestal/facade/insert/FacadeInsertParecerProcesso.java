package br.com.nexen.florestal.facade.insert;

import java.util.Date;

import br.com.nexen.florestal.model.ParecerProcesso;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.User;

/**
 * 
 * @author Elben Nabhan Benetti
 *
 */
public class FacadeInsertParecerProcesso extends EmptyFacade {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer pkProcesso = Integer.valueOf(facadeContext.getFields().get("pkProcesso").toString());
		Processo processo = Processo.findByPrimaryKey(pkProcesso);
		String texto = facadeContext.getFields().get("texto").toString();
		Integer tipo = Integer.valueOf(facadeContext.getFields().get("tipo").toString());
		User user = facadeContext.getRequest().getLoginUser();
		Pessoa pessoa = Pessoa.findByUser(user.getPkUser());
		
		ParecerProcesso parecerProcesso = new ParecerProcesso();
		parecerProcesso.setTipo(tipo);
		parecerProcesso.setTexto(texto);
		
		if(facadeContext.getFields().get("arquivo") != null) {
			String arquivo = facadeContext.getFields().get("arquivo").toString();
			parecerProcesso.setArquivo(arquivo);
		}
		
		parecerProcesso.setData(new Date());
		parecerProcesso.setProcesso(processo);
		parecerProcesso.setPessoa(pessoa);
		
		parecerProcesso = facadeContext.getEntityManager().merge(parecerProcesso);
		facadeContext.getEntityManager().persist(parecerProcesso);
	}
 
	
}
