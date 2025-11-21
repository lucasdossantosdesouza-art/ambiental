package br.com.nexen.florestal.facade;

import java.util.Iterator;
import java.util.List;

import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.Fluxo;
import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.florestal.model.Transicao;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteFluxo extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)	throws FacadeInfoException {
		Integer pkFluxo = facadeContext.getRequest().getXOId();
		Fluxo fluxo = Fluxo.findByPrimaryKey(pkFluxo);
		
		List<TipoProcesso> listTipoProcesso = TipoProcesso.findTipoProcessoByFluxo(fluxo.getPkFluxo());
		if (listTipoProcesso != null && listTipoProcesso.size() > 0) {
			throw new FacadeInfoException("Não é possivel excluir este fluxo, pois esta associado a um tipo de processo!");
		} else {
			Iterator<?> iTransicoes = fluxo.getTransicoes();
			if (iTransicoes != null && iTransicoes.hasNext()) {
				while (iTransicoes.hasNext()) {
					Transicao transicao = (Transicao) iTransicoes.next();
					transicao = facadeContext.getEntityManager().merge(transicao);
					facadeContext.getEntityManager().remove(transicao);
				}
				Iterator<?> iEtapas = fluxo.getEtapas();
				while (iEtapas.hasNext()) {
					Etapa etapa = (Etapa) iEtapas.next();
					etapa.setAtivo(Etapa.NAO);
					etapa = facadeContext.getEntityManager().merge(etapa);
					facadeContext.getEntityManager().persist(etapa);
				}
			}
			
			facadeContext.getFields().put("ativo", Fluxo.NAO);
			facadeContext.getFields().put("valido", Fluxo.NAO);
		}
		
	}

}
