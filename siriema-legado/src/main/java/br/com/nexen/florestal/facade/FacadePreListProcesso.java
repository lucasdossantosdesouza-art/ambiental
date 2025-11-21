package br.com.nexen.florestal.facade;

import org.apache.axis.utils.StringUtils;

import br.com.nexen.florestal.model.Papel;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

public class FacadePreListProcesso extends EmptyFacade{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		session.cleanAll();
		XRequest request = facadeContext.getRequest();
		if(facadeContext.getRequest().getSession().getAttribute("FLORESTAL.PESSOA")!=null){
			Pessoa pessoa = (Pessoa)facadeContext.getRequest().getSession().getAttribute("FLORESTAL.PESSOA");
			request.getHttpRequest().setAttribute("pkPessoa", pessoa.getPkPessoa());
		}
		if(request.getParameter("papel")==null || StringUtils.isEmpty(request.getParameter("papel").toString())){
//			request.getHttpRequest().setAttribute("papel", Papel.findByName("REQUERENTE").getPkPapel());
			request.getHttpRequest().setAttribute("papelNome","Requerente");
		}else{
			request.getHttpRequest().setAttribute("papel",Integer.valueOf(request.getParameter("papel")));
			request.getHttpRequest().setAttribute("papelNome", Papel.findByPrimaryKey(Integer.valueOf(request.getParameter("papel"))).getNome().toLowerCase());
		}
		request.getHttpRequest().setAttribute("statusProcesso", Processo.StatusProcesso.Ativo);
		request.setXDestiny(request.getXDestiny()+"?ModId="+request.getXModId());
	}
}
