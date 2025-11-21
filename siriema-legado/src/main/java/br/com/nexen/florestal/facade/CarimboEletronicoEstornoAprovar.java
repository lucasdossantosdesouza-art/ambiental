package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.CarimboProduto;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 *
 * <p>Title: CFLORESTAL - Sistema de Controle Florestal</p>
 * <p>Description: SEMARH - Sistema de Controle Florestal</p>
 * <p>Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004. Copyright (c) 2004</p>
 * <p>Company: Nexen Tecnologia </p>
 * @author not attributable
 * @version 1.0
 */

public class CarimboEletronicoEstornoAprovar extends FacadeUpdate {

	  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
	                            
	                            ) throws
	      FacadeInfoException, FacadeException, FacadeWarnException {
		  
		  CarimboProduto carimboProduto = CarimboProduto.findByPrimaryKey(new Integer(facadeContext.getRequest().getXOId().toString()));
		  
		  Pessoa autorEstorno = carimboProduto.getEntidadeEstorno();
		  if (autorEstorno != null){  
			  if (autorEstorno.getPkPessoa().equals(facadeContext.getRequest().getLoginUser().getPkUser().intValue())){
				  throw new FacadeWarnException(
	            "O usuário que estornou o produto não pode ser o mesmo a aprovar o estorno.");
			  }
		  }

	  }
}
