package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import br.com.nexen.florestal.model.CentroInformacao;
import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.EtapaCentroInformacao;
import br.com.nexen.florestal.model.EtapaEvento;
import br.com.nexen.florestal.model.Evento;
import br.com.nexen.florestal.model.Fluxo;
import br.com.nexen.florestal.model.Parametro;
import br.com.nexen.florestal.model.ValorParametro;
import br.com.nexen.florestal.util.ColecaoUtil;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.Validator;

public class FacadeUpdateEtapa extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException {

		Validator.assertRequired(facadeContext.getFields().get("pkEtapa"),"Favor informar a etapa a ser editada.");
		
		Integer pkEtapa = Integer.valueOf(facadeContext.getFields().get("pkEtapa")
				.toString());
		Etapa etapaAtual = Etapa.findByPrimaryKey(pkEtapa);
		Integer fkFluxo = etapaAtual.getFluxo().getPkFluxo();
		String nome = facadeContext.getFields().get("nome").toString();

		StringBuilder qry = new StringBuilder();
		qry.append(" select obj from Etapa obj ");
		qry.append(" where obj.fluxo.pkFluxo = :fkFluxo ");
		qry.append(" and obj.nome = :nome ");
		qry.append(" and obj.pkEtapa <> :pkEtapa ");
		qry.append(" and obj.ativo = :ativo ");
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("fkFluxo", fkFluxo);
		parametros.put("nome", nome);
		parametros.put("pkEtapa", pkEtapa);
		parametros.put("ativo", Etapa.SIM);

		Etapa etapa = QueryUtil.getSingleResult(qry.toString(), parametros);
		if (etapa != null) {
			throw new FacadeInfoException("Já existe um registro com o nome ["
					+ nome + "]");
		}
	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException {

		Etapa etapa = (Etapa) facadeContext
				.getAttribute(FacadeUpdate.PERSISTED_MODEL);

		String qry = "select vp from ValorParametro vp where vp.etapa.pkEtapa = :fkEtapa";
		List<?> ret = facadeContext.getEntityManager().createQuery(qry)
				.setParameter("fkEtapa", etapa.getPkEtapa()).getResultList();

		Iterator<?> iParametros = ColecaoUtil.getIterator(ret);
		while (iParametros.hasNext()) {
			ValorParametro valorParametro = (ValorParametro) iParametros.next();
			facadeContext.getEntityManager().remove(valorParametro);
		}

		Iterator<EtapaEvento> iEventos = EtapaEvento.findAll();
		while (iEventos.hasNext()) {
			EtapaEvento etapaEvento = (EtapaEvento) iEventos.next();
			etapaEvento = facadeContext.getEntityManager().merge(etapaEvento);
			facadeContext.getEntityManager().remove(etapaEvento);
		}

		String[] eventos = facadeContext.getRequest().getParameterValues(
				"fkParametroEventoEtapa");
		if ((eventos != null) && (eventos.length > 0)) {
			for (int i = 0; i < eventos.length; i++) {
				StringTokenizer values = new StringTokenizer(eventos[i], "-");
				Integer pkEvento = null;
				Integer pkParametro = null;
				String valor = null;
				int j = 0;
				while (values.hasMoreElements()) {
					if (j == 0) {
						pkEvento = new Integer(values.nextToken());
					}
					if (j == 1) {
						pkParametro = new Integer(values.nextToken());
					}
					if (j == 2) {
						valor = values.nextToken();
					}
					j++;
				}

				EtapaEvento etapaEvento = new EtapaEvento();
				etapaEvento.setEtapa(etapa);
				Evento evento = Evento.findByPrimaryKey(pkEvento);
				etapaEvento.setEvento(evento);
				etapaEvento = facadeContext.getEntityManager().merge(
						etapaEvento);
				facadeContext.getEntityManager().persist(etapaEvento);

				ValorParametro valorParametro = new ValorParametro();
				valorParametro.setEtapa(etapa);
				valorParametro.setEvento(evento);
				valorParametro.setParametro(Parametro
						.findByPrimaryKey(pkParametro));
				valorParametro.setValor(valor);
				facadeContext.getEntityManager().persist(valorParametro);

			}
		}

		Integer pkEtapa = new Integer(facadeContext.getFields().get("pkEtapa")
				.toString());
        
		Iterator<EtapaCentroInformacao> iCentros = EtapaCentroInformacao
				.findAll();
		String[] centros = facadeContext.getRequest().getParameterValues(
				"centroInformacao");
		while (iCentros.hasNext()) {
			EtapaCentroInformacao etapaCentroInformacao = (EtapaCentroInformacao) iCentros.next();
			if (etapaCentroInformacao.getEtapa().getPkEtapa().equals(pkEtapa)) {
				etapaCentroInformacao = facadeContext.getEntityManager().merge(etapaCentroInformacao);
				facadeContext.getEntityManager().remove(etapaCentroInformacao);
			}
		}
		if (centros != null) {
			for (int i = 0; i < centros.length; i++) {
				EtapaCentroInformacao etapaCentroInformacao = new EtapaCentroInformacao();
				etapaCentroInformacao.setEtapa(etapa);
				etapaCentroInformacao.setCentroInformacao(CentroInformacao
						.findByPrimaryKey(new Integer(centros[i])));
				etapaCentroInformacao = facadeContext.getEntityManager().merge(
						etapaCentroInformacao);
				facadeContext.getEntityManager().persist(etapaCentroInformacao);
			}
		}
		Fluxo fluxo = Fluxo.findByPrimaryKey(etapa.getFluxo().getPkFluxo());
		fluxo.setValido(Fluxo.NAO);
		fluxo = facadeContext.getEntityManager().merge(fluxo);
		facadeContext.getEntityManager().persist(fluxo);
	}
}
