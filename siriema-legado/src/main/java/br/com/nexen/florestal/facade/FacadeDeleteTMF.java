package br.com.nexen.florestal.facade;

import java.util.List;

import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		/**
		 * Se nao for confirmado as informacoes da TMF a mesma devera ser
		 * excluida, junto com os seus objetos relacionados (ProdutoTMF e
		 * DescontoTMF)
		 */

		Integer pkTMF = new Integer(facadeContext.getFields().get("pkTMF")
				.toString());
		/**
		 * Recuperando o objeto TMF a ser excluido
		 */
		TMF tmf = TMF.findByPrimaryKey(pkTMF);
		/**
		 * Recuperando os produtos associados a TMF
		 */
		List<ProdutoTMF> iProdutosTMF = ProdutoTMF.findByTMF(pkTMF);

		/**
		 * Removendo os produtos associados a TMF
		 */
		for (ProdutoTMF produtoTMF : iProdutosTMF) {
			facadeContext.getEntityManager().remove(produtoTMF);

		}

		/**
		 * Recuperando os descontos concedidos associados a TMF
		 */
		List<DescontoTMF> iDescontoTMF = DescontoTMF.findByTMF(pkTMF);
		/**
		 * Removendo os descontos associados a TMF
		 */
		for (DescontoTMF descontoTMF : iDescontoTMF) {
			facadeContext.getEntityManager().remove(descontoTMF);
		}

		/**
		 * Removendo a TMF
		 */
		facadeContext.getEntityManager().remove(tmf);
	}

}
