package br.com.nexen.florestal.facade.insert;

import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

import br.com.nexen.florestal.model.CentroInformacao;
import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.EtapaCentroInformacao;
import br.com.nexen.florestal.model.EtapaEvento;
import br.com.nexen.florestal.model.Evento;
import br.com.nexen.florestal.model.Fluxo;
import br.com.nexen.florestal.model.Parametro;
import br.com.nexen.florestal.model.ValorParametro;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertEtapa extends FacadeInsert {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException {

		String nome = (String) facadeContext.getFields().get("nome");
		Integer fkFluxo = Integer.valueOf(facadeContext.getFields().get("fluxo.pkFluxo").toString());
		Etapa etapaNomeFluxoAtivo = (Etapa) Etapa.findByNomeFluxoAtivo(nome, fkFluxo, Etapa.SIM);
		if (etapaNomeFluxoAtivo != null) {
			throw new FacadeInfoException("Já existe um registro com o nome ["
					+ nome + "]");
		}

		List<Etapa> etapaTipo = Etapa.findEtapaByFkFluxoAndTipoAndAtivo(fkFluxo, Etapa.UNICA);
		if (etapaTipo != null && !etapaTipo.isEmpty()) {
			throw new FacadeInfoException(
					"Já existe uma etapa do tipo ÚNICA cadastrada");
		}

		
		Etapa etapaNomeFluxoAtivoTipo = (Etapa) Etapa.findByNomeFluxoAtivoTipo(nome, fkFluxo, Etapa.SIM, Etapa.PRE_PROCESSO);
		
		if (etapaNomeFluxoAtivoTipo != null) {
			throw new FacadeInfoException(
					"Já existe uma etapa do tipo PRÉ-PROCESSO cadastrada");
		}
		
		
		
		int achouPos = 0;
		int posX = 60;
		int posY = 40;
		while (achouPos == 0) {
			Integer x = posX;
			Integer y = posY;
			Iterator<Etapa> result = Etapa.findEtapaByFkFluxoAndPosxAndPosy(fkFluxo, x, y);
			if (result.hasNext()) {
				posX += 190;
				if (posX > 900) {
					posX = 60;
					posY += 100;
					if (posY > 1500) {
						posY = 40;
						achouPos = 1;
					}
				}
			} else {
				achouPos = 1;
			}
		}
		Integer x = new Integer(posX);
		Integer y = new Integer(posY);
		facadeContext.getFields().put("ativo", Etapa.SIM);
		facadeContext.getFields().put("posx", x);
		facadeContext.getFields().put("posy", y);

	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException {

		Etapa etapa = (Etapa) facadeContext
				.getAttribute(FacadeInsert.PERSISTED_MODEL);
		Integer fkEtapa = etapa.getPkEtapa();
		
		Iterator<ValorParametro> iParametros = ValorParametro.findByEtapa(fkEtapa, facadeContext.getEntityManager());
		if(iParametros!=null){
			while (iParametros.hasNext()) {
				ValorParametro valorParametro = (ValorParametro) iParametros.next();
				facadeContext.getEntityManager().remove(valorParametro);
			}
		}
		Iterator<EtapaEvento> iEventos = EtapaEvento.findByEtapa(fkEtapa, facadeContext.getEntityManager());
		if(iEventos!=null){
			while (iEventos.hasNext()) {
				EtapaEvento etapaEvento = (EtapaEvento) iEventos.next();
				facadeContext.getEntityManager().remove(etapaEvento);
			}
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
				Evento evento = Evento.findByPrimaryKey(pkEvento);
				evento = facadeContext.getEntityManager().merge(evento);
				EtapaEvento etapaEvento = new EtapaEvento();
				etapaEvento.setEtapa(etapa);
				etapaEvento.setEvento(evento);
				facadeContext.getEntityManager().persist(etapaEvento);

				Parametro parametro = Parametro.findByPrimaryKey(pkParametro);
				parametro = facadeContext.getEntityManager().merge(parametro);
				
				ValorParametro valorParametro = new ValorParametro();
				valorParametro.setEtapa(etapa);
				valorParametro.setEvento(evento);
				valorParametro.setParametro(parametro);
				valorParametro.setValor(valor);
				facadeContext.getEntityManager().persist(valorParametro);

			}
		}
		String[] centros = facadeContext.getRequest().getParameterValues(
				"centroInformacao");
		if (centros != null) {
			
			for (int i = 0; i < centros.length; i++) {
				CentroInformacao cI = CentroInformacao.findByPrimaryKey(Integer.valueOf((centros[i])));
				cI = facadeContext.getEntityManager().merge(cI);
				
				EtapaCentroInformacao centroInformacao = new EtapaCentroInformacao();
				centroInformacao.setEtapa(etapa);
				centroInformacao.setCentroInformacao(cI);
				facadeContext.getEntityManager().persist(centroInformacao);
			}
		}

		Fluxo fluxo = Fluxo.findByPrimaryKey(etapa.getFluxo().getPkFluxo());
		fluxo = facadeContext.getEntityManager().merge(fluxo);
		fluxo.setValido(Fluxo.NAO);
	}

}
