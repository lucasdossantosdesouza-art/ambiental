package br.com.nexen.florestal.facade;

import java.util.List;

import br.com.nexen.florestal.model.DocumentoProducao;
import br.com.nexen.florestal.model.DocumentoProducaoProduto;
import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class PreEditDocumentoProducao extends EmptyFacade{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
//		Caso venha do facade DocumentoProducaoInsert pega o documento recem inserido
		DocumentoProducao documentoProducao = (DocumentoProducao) facadeContext.getAttribute("documentoproducao");
		
		if(documentoProducao == null){
			documentoProducao = DocumentoProducao.findByPrimaryKey(facadeContext.getRequest().getXOId());
		}
		Pessoa pessoa = documentoProducao.getPessoa();
		List<Imovel> imovel = Imovel.findByProprietario(pessoa);
		
		facadeContext.getRequest().getHttpRequest().setAttribute("imoveis", imovel);
		
		List<DocumentoProducaoProduto> produtos = DocumentoProducaoProduto.findByDocumentoProducao(documentoProducao, facadeContext.getEntityManager());
		
		facadeContext.getRequest().getHttpRequest().setAttribute("produtos", produtos);
		facadeContext.getRequest().getHttpRequest().setAttribute("pessoa", pessoa);
		facadeContext.getRequest().setXDestiny("ce/DocumentoProducao/Edit.jsp?OId="+facadeContext.getRequest().getXOId()+"&ModId="+facadeContext.getRequest().getXModId());
	}

	
}
