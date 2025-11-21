package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.CarimboEletronico;
import br.com.nexen.florestal.model.CarimboProduto;
import br.com.nexen.florestal.model.DocumentoProducaoProduto;
import br.com.nexen.florestal.model.Produto;
import br.com.nexen.florestal.model.Unidade;
import br.com.nexen.florestal.util.ConversaoReposicaoUtil;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeDelete;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class CarimboProdutoDelete extends FacadeDelete {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext

	) throws FacadeInfoException, FacadeException, FacadeWarnException {

		// Testa a quantidade de produtos do CarimboProduto
		int count = 0;

		if (facadeContext.getFields().get("fkCarimboEletronico") == null
				|| facadeContext.getFields().get("fkCarimboEletronico")
						.toString().equals("")) {
			throw new FacadeInfoException("Favor informar o carimbo eletrônico");
		}
		CarimboEletronico carimboEletronico = CarimboEletronico
				.findByPrimaryKey(Integer.valueOf(facadeContext.getFields()
						.get("fkCarimboEletronico").toString()));

		Iterator<CarimboProduto> iCarimboProduto = CarimboProduto
				.findByCarimboEletronico(carimboEletronico).listIterator();
		while (iCarimboProduto.hasNext()) {
			count++;
			if (count > 2) {
				throw new FacadeWarnException(
						"Não é permitido inserir mais produtos em ["
								+ facadeContext.getFields().get(
										"fkCarimboEletronico") + "]");
			}
		}

		// Testa se ainda exista quantidade de produto disponível

		if (facadeContext.getFields().get("fkProduto") == null
				|| facadeContext.getFields().get("fkProduto").toString()
						.equals("")) {
			throw new FacadeInfoException(
					"Favor informar o produto a ser excluído.");
		}
		Produto produto = Produto
				.findByPrimaryKey(Integer.valueOf(facadeContext.getFields()
						.get("fkProduto").toString()));
		DocumentoProducaoProduto docProduto = DocumentoProducaoProduto.findByProduto(produto);
		Validator.assertNotNull(facadeContext.getFields().get("unidade"),
				"Favor informar o campo Unidade, para a exclusão.");

		Unidade unidadeCarimboProduto = Unidade.findByPrimaryKey(new Integer(
				facadeContext.getFields().get("unidade").toString()));
		Double quantidade = new Double(facadeContext.getFields().get(
				"quantidade").toString());
		if (!unidadeCarimboProduto.getPkUnidade().equals(
				docProduto.getUnidade())) {
			quantidade = ConversaoReposicaoUtil.converter(docProduto
					.getProduto(), docProduto.getUnidade(), docProduto
					.getProduto(), unidadeCarimboProduto, quantidade);
		}

		Double quantidadeDoc = docProduto.getQuantidade();
		double quantidadeDocumento = quantidadeDoc.doubleValue();
		double quantidadeCarimbo = quantidade.doubleValue();
		quantidadeDocumento = quantidadeDocumento + quantidadeCarimbo;
		docProduto.setQuantidade(quantidadeDocumento);
		docProduto = facadeContext.getEntityManager().merge(docProduto);
		facadeContext.getEntityManager().persist(docProduto);
	}
}
