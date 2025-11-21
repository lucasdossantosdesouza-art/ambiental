package br.com.nexen.florestal.facade;

import java.util.Iterator;
import java.util.List;

import br.com.nexen.florestal.model.DAEMSTMF;
import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeCancelaAjusteTMF extends EmptyFacade{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		Integer pkTMF = new Integer(facadeContext.getFields().get("pkTMF").toString());
		
		/**
		 * Recuperando o objeto TMF a ser excluido
		 */
		TMF tmf = TMF.findByPrimaryKey(pkTMF);
		
		/**
		 * Desassocia a TMF original da TMF Ajustada 
		 */
		TMF tmfOriginal = tmf.getTmf(); 
		
		tmfOriginal.setTmf(null);
		tmfOriginal.setTipoTMF(TMF.ORIGINAL);
//		tmfOriginal.setTipoTMF(null);
				
		/**
		 * Recuperando os produtos associados a TMF
		 */
		List<ProdutoTMF> iProdutosTMF = ProdutoTMF.findByTMF(pkTMF);
		
		for (Iterator<ProdutoTMF> iterator = iProdutosTMF.iterator(); iterator.hasNext();) {
			ProdutoTMF produtoTMF = iterator.next();
			produtoTMF = facadeContext.getEntityManager().merge(produtoTMF);
			facadeContext.getEntityManager().remove(produtoTMF);
		}
		
		/**
		 * Removendo os descontos associados a TMF
		 */
		List<DescontoTMF> iDescontoTMF = DescontoTMF.findByTMF(pkTMF);
		for (DescontoTMF descontoTMF : iDescontoTMF) {
			descontoTMF = facadeContext.getEntityManager().merge(descontoTMF);
			facadeContext.getEntityManager().remove(descontoTMF);
		}
					
		/**
		 * Removendo os registro DAEMS associados a TMF
		 */
		Iterator<DAEMSTMF> iDAEMSTMF = DAEMSTMF.findByTMF(pkTMF);
		while (iDAEMSTMF.hasNext()) {
			DAEMSTMF daemstmf = iDAEMSTMF.next();
			daemstmf = facadeContext.getEntityManager().merge(daemstmf);
			facadeContext.getEntityManager().remove(daemstmf);
		}
		
		tmfOriginal = facadeContext.getEntityManager().merge(tmfOriginal);
		facadeContext.getEntityManager().persist(tmfOriginal);
		tmf = facadeContext.getEntityManager().merge(tmf);
		facadeContext.getEntityManager().remove(tmf);

	
	}
}
