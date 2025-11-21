package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.ConfiguracaoTMF;
import br.com.nexen.florestal.model.ProdutoUnidade;
import br.com.nexen.florestal.model.TipoOrigem;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

public class FacadeInsertConfiguracaoTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		Validator.assertRequired(facadeContext.getFields().get(
				"produto.pkProduto"),
				"Favor informar o produto da configuração de TMF");
		Validator
				.assertRequired(facadeContext.getFields().get(
						"unidade.pkUnidade"),
						"Favor informar o produto a unidade do produto para a configuração de TMF");
		Validator.assertRequired(facadeContext.getFields().get(
				"tipoOrigem.pkTipoOrigem"),
				"Favor informar o tipo de origem da configuração de TMF");
		Validator.assertRequired(facadeContext.getFields().get("valor"),
				"Favor informar o valor da configuração de TMF");

		/**
		 * Verifica se existe uma ConfiguracaoTMF para o Produto/TipoOrigem
		 */
		Integer fkProduto = Integer.valueOf(facadeContext.getFields().get(
				"produto.pkProduto").toString());
		Integer fkUnidade = Integer.valueOf(facadeContext.getFields().get(
				"unidade.pkUnidade").toString());
		Integer fkTipoOrigem = Integer.valueOf(facadeContext.getFields().get(
				"tipoOrigem.pkTipoOrigem").toString());
		ProdutoUnidade produtoUnidade = ProdutoUnidade.findByProdutoUnidade(
				fkProduto, fkUnidade);
		if (produtoUnidade != null) {
			Integer fkProdutoUnidade = (Integer) produtoUnidade
					.getPkProdutoUnidade();

			ConfiguracaoTMF configuracaoTMF = (ConfiguracaoTMF) ConfiguracaoTMF
					.findByProdutoUnidadeTipoOrigem(fkProdutoUnidade,
							fkTipoOrigem);
			if (configuracaoTMF != null) {
				throw new FacadeInfoException(
						"Já existe uma Configuração de TMF para esse Produto/Tipo de Origem.");
			}
		}

		ConfiguracaoTMF configuracaoTMF = new ConfiguracaoTMF();
		configuracaoTMF.setProdutoUnidade(produtoUnidade);
		configuracaoTMF
				.setTipoOrigem(TipoOrigem.findByPrimaryKey(fkTipoOrigem));

		configuracaoTMF.setValor(NumberUtil.convertToDouble(facadeContext
				.getFields().get("valor").toString()));
		configuracaoTMF.setCoeficienteTMFAtual(NumberUtil
				.convertToDouble(facadeContext.getFields().get(
						"coeficienteTMFAtual").toString()));

		// setValor(facadeContext.getFields().get("valor").toString());
		facadeContext.getEntityManager().persist(configuracaoTMF);
	}

}
