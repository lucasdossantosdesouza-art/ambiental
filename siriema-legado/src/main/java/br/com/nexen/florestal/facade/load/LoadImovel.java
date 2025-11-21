package br.com.nexen.florestal.facade.load;

import br.com.nexen.florestal.model.CartorioImovel;
import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.PessoaImovel;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class LoadImovel extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Validator.assertRequired(facadeContext.getFields().get("pkImovel"), "Favor selecionar um imóvel para a operação.");
		Integer pkImovel = Integer.valueOf(facadeContext.getFields().get("pkImovel").toString());

		Imovel imovel = Imovel.findByPrimaryKey(pkImovel);
		
		facadeContext.getRequest().getHttpRequest().setAttribute("imovel", imovel);
		facadeContext.getRequest().getHttpRequest().setAttribute("listCartorioImovel", CartorioImovel.findByImovel(pkImovel));
		facadeContext.getRequest().getHttpRequest().setAttribute("listPessoaImovel", PessoaImovel.findListByImovel(pkImovel));

	}

}
