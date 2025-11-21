
package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.faces.event.ValueChangeEvent;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ProdutoUnidadeBO;
import br.gov.ms.imasul.siriema.entity.Produto;
import br.gov.ms.imasul.siriema.entity.ProdutoUnidade;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class ProdutoUnidadeMB extends BaseMB<ProdutoUnidade> {

	@Inject ProdutoUnidadeBO produtoUnidadeBO;
	
	private List<ProdutoUnidade> produtoUnidades;
	
	private static final long serialVersionUID = 1L;
	
	private Produto produto;
	
	
	public void  findAllByProdutoId(ValueChangeEvent event) {
		try {
			setProdutoUnidades(produtoUnidadeBO.findAllByProdutoId(((Produto)event.getNewValue()).getId()));
		} catch (SGIException e) {
			facesUtil.addMessage(e);;
		}
	}


	/**
	 * @return the produtoUnidades
	 */
	public List<ProdutoUnidade> getProdutoUnidades() {
		return produtoUnidades;
	}




	/**
	 * @param produtoUnidades the produtoUnidades to set
	 */
	public void setProdutoUnidades(List<ProdutoUnidade> produtoUnidades) {
		this.produtoUnidades = produtoUnidades;
	}




	/**
	 * @return the produto
	 */
	public Produto getProduto() {
		return produto;
	}




	/**
	 * @param produto the produto to set
	 */
	public void setProduto(Produto produto) {
		this.produto = produto;
	}

}
	