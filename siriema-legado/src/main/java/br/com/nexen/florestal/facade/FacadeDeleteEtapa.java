package br.com.nexen.florestal.facade;

import javax.persistence.Query;

import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.Fluxo;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteEtapa extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException {
		facadeContext.getFields().put("ativo", Etapa.NAO);

	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException {
		Etapa etapa = (Etapa) facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);
		
		String qryEtapaAnterior = "Delete From Transicao tr Where tr.etapaAnterior.pkEtapa = :fkEtapaAnterior";
		Query queryEtapaAnterior = facadeContext.getEntityManager().createQuery(qryEtapaAnterior);
		queryEtapaAnterior.setParameter("fkEtapaAnterior", etapa.getPkEtapa());
		queryEtapaAnterior.executeUpdate();
		
		String qryProximaEtapa = "Delete From Transicao tr Where tr.proximaEtapa.pkEtapa = :fkProximaEtapa";
		Query queryProximaEtapa = facadeContext.getEntityManager().createQuery(qryProximaEtapa);
		queryProximaEtapa.setParameter("fkProximaEtapa", etapa.getPkEtapa());
		queryProximaEtapa.executeUpdate();

		String qryValorParametro = "Delete From ValorParametro vp Where vp.etapa.pkEtapa = :fkEtapa";
		Query queryValorParametro = facadeContext.getEntityManager().createQuery(qryValorParametro);
		queryValorParametro.setParameter("fkEtapa", etapa.getPkEtapa());
		queryValorParametro.executeUpdate();
		
		String qryEtapaEvento = "Delete From EtapaEvento ev Where ev.etapa.pkEtapa = :fkEtapa";
		Query queryEtapaEvento = facadeContext.getEntityManager().createQuery(qryEtapaEvento);
		queryEtapaEvento.setParameter("fkEtapa", etapa.getPkEtapa());
		queryEtapaEvento.executeUpdate();

		String qryEtapaCentroInformacao = "Delete From EtapaCentroInformacao ec Where ec.etapa.pkEtapa = :fkEtapa ";
		Query queryEtapaCentroInformacao = facadeContext.getEntityManager().createQuery(qryEtapaCentroInformacao);
		queryEtapaCentroInformacao.setParameter("fkEtapa", etapa.getPkEtapa());
		queryEtapaCentroInformacao.executeUpdate();
		
		Fluxo fluxo = Fluxo.findByPrimaryKey(etapa.getFluxo().getPkFluxo());
		fluxo.setValido(Fluxo.NAO);
		fluxo = facadeContext.getEntityManager().merge(fluxo);
		facadeContext.getEntityManager().persist(fluxo);
	}
}
