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

public class FacadeUpdateVariaveisTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		/**
		 * Faz a validação dos campos obrigatórios
		 */
		Validator.assertRequired(facadeContext.getFields().get("PATH.CARVAO"), "Favor informar o valor da variável PATH.CARVAO.");
		Validator.assertRequired(facadeContext.getFields().get("CODIGO.PRODUTO.TMF"), "Favor informar o valor da variável CODIGO.PRODUTO.TMF.");
		Validator.assertRequired(facadeContext.getFields().get("CODIGO.UNIDADE.TMF"), "Favor informar o valor da variável CODIGO.UNIDADE.TMF.");
		Validator.assertRequired(facadeContext.getFields().get("CODIGO.TIPOORIGEM.TMF"), "Favor informar o valor da variável CODIGO.TIPOORIGEM.TMF.");
		
		/**
		 * Recupera os valores digitados
		 */
		String pathCarvao = facadeContext.getFields().get("PATH.CARVAO").toString();
		String codigoProdutoTMF = facadeContext.getFields().get("CODIGO.PRODUTO.TMF").toString();
		String codigoUnidadeTMF = facadeContext.getFields().get("CODIGO.UNIDADE.TMF").toString();
		String codigoTipoOrigemTMF = facadeContext.getFields().get("CODIGO.TIPOORIGEM.TMF").toString();
		
		/**
		 * Recupera o ModuleConfiguration
		 */
		Module module = XContext.VariableModule.getModule();
		ModuleConfiguration mcPathCarvao = ModuleConfiguration.findByModuleAndName(module, "PATH.CARVAO");
		ModuleConfiguration mcCodigoProdutoTMF = ModuleConfiguration.findByModuleAndName(module, "CODIGO.PRODUTO.TMF");
		ModuleConfiguration mcCodigoUnidadeTMF = ModuleConfiguration.findByModuleAndName(module, "CODIGO.UNIDADE.TMF");
		ModuleConfiguration mcCodigoTipoOrigemTMF = ModuleConfiguration.findByModuleAndName(module, "CODIGO.TIPOORIGEM.TMF");
		
		/**
		 * Coloca no contexto de persistencia
		 */
		mcPathCarvao = facadeContext.getEntityManager().merge(mcPathCarvao);
		mcCodigoProdutoTMF = facadeContext.getEntityManager().merge(mcCodigoProdutoTMF);
		mcCodigoUnidadeTMF = facadeContext.getEntityManager().merge(mcCodigoUnidadeTMF);
		mcCodigoTipoOrigemTMF = facadeContext.getEntityManager().merge(mcCodigoTipoOrigemTMF);
		
		/**
		 * Seta os novos valores
		 */
		mcPathCarvao.setValue(pathCarvao);
		mcCodigoProdutoTMF.setValue(codigoProdutoTMF);
		mcCodigoUnidadeTMF.setValue(codigoUnidadeTMF);
		mcCodigoTipoOrigemTMF.setValue(codigoTipoOrigemTMF);
		
	}
	
}
