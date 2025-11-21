package br.com.nexen.florestal.facade;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Module;
import br.com.nexen.xfweb.model.ModuleConfiguration;
import br.com.nexen.xfweb.util.Validator;
import br.com.nexen.xfweb.util.XContext;

public class FacadePreUpdateVariaveisTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		/**
		 * Recupera o ModuleConfiguration
		 */
		Module module = XContext.VariableModule.getModule();
		ModuleConfiguration mcPathCarvao = ModuleConfiguration.findByModuleAndName(module, "PATH.CARVAO");
		ModuleConfiguration mcCodigoProdutoTMF = ModuleConfiguration.findByModuleAndName(module, "CODIGO.PRODUTO.TMF");
		ModuleConfiguration mcCodigoUnidadeTMF = ModuleConfiguration.findByModuleAndName(module, "CODIGO.UNIDADE.TMF");
		ModuleConfiguration mcCodigoTipoOrigemTMF = ModuleConfiguration.findByModuleAndName(module, "CODIGO.TIPOORIGEM.TMF");

		/**
		 * Valida a existencia das variaveis
		 */
		
		Validator.assertNotNull(mcPathCarvao, "A variável [PATH.CARVAO] precisa ser criada antes que possa ser atualizada.");
		Validator.assertNotNull(mcCodigoProdutoTMF, "A variável [CODIGO.PRODUTO.TMF] precisa ser criada antes que possa ser atualizada.");
		Validator.assertNotNull(mcCodigoUnidadeTMF, "A variável [CODIGO.UNIDADE.TMF] precisa ser criada antes que possa ser atualizada.");
		Validator.assertNotNull(mcCodigoTipoOrigemTMF, "A variável [CODIGO.TIPOORIGEM.TMF] precisa ser criada antes que possa ser atualizada.");
		
		/**
		 * Coloca o valor no request
		 */
		facadeContext.getRequest().getHttpRequest().setAttribute("pathCarvao", mcPathCarvao.getValue());
		facadeContext.getRequest().getHttpRequest().setAttribute("codigoProdutoTMF", mcPathCarvao.getValue());
		facadeContext.getRequest().getHttpRequest().setAttribute("codigoUnidadeTMF", mcPathCarvao.getValue());
		facadeContext.getRequest().getHttpRequest().setAttribute("codigoTipoOrigemTMF", mcPathCarvao.getValue());
		
	}

}
