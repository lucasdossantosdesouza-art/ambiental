
package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.ConfiguracaoTMF;
import br.gov.ms.imasul.siriema.entity.Produto;
import br.gov.ms.imasul.siriema.entity.ProdutoUnidade;
import br.gov.ms.imasul.siriema.entity.Unidade;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class ConfiguracaoTMFMB extends BaseMB<ConfiguracaoTMF> {

	@EJB IBaseBO<ConfiguracaoTMF> configuracaoTMFBO;
	
	@EJB IBaseBO<ProdutoUnidade> produtoUnidadeTMFBO;
	//private SelectItem produto;
	//private SelectItem unidade;
	private Produto produto;
	private Unidade unidade;
	private static final long serialVersionUID = 1L;
	
	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public Unidade getUnidade() {
		return unidade;
	}

	public void setUnidade(Unidade unidade) {
		this.unidade = unidade;
	}

	/*
	@Override
	public String viewNew() {
		SelectItem p = new SelectItem();
		p.setLabel(model.getProdutoUnidade().getProduto().getNome());
		p.setValue(model.getProdutoUnidade().getProduto());
		setProduto(p);
		SelectItem u = new SelectItem();
		u.setLabel(model.getProdutoUnidade().getUnidade().getNome());
		u.setValue(model.getProdutoUnidade().getUnidade());
		setUnidade(u);
		beginConversation();
		return "new?faces-redirect=true";
	}
*/
	@Override
	public String save() {
		ProdutoUnidade pu = new ProdutoUnidade();
	//	Produto p = (Produto)produto.getValue();
	//	Unidade u = (Unidade)unidade.getValue();
		pu.setProduto(produto);
		pu.setUnidade(unidade);
		produtoUnidadeTMFBO.save(pu);
		this.model.setProdutoUnidade(pu);
		System.out.println("ConfiguracaoTMFMB.save(): "+ configuracaoTMFBO+ ", " + model);
		model = configuracaoTMFBO.save(model);
		return viewDefaultRedirect();
	}
	
}
				