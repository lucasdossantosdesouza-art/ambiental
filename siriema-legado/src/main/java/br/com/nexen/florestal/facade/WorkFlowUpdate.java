package br.com.nexen.florestal.facade;

import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.Fluxo;
import br.com.nexen.florestal.model.Transicao;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

public class WorkFlowUpdate extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext) throws FacadeInfoException, FacadeException {
		try {

			Integer OId = new Integer(facadeContext.getRequest().getParameter("FluxoId"));
			Fluxo fluxo = Fluxo.findByPrimaryKey(OId);
			Iterator<Transicao> iTransicoes = fluxo.getTransicoes();

			if (iTransicoes != null) {

				while (iTransicoes.hasNext()) {
					Transicao transicao = (Transicao) iTransicoes.next();

					transicao = facadeContext.getEntityManager().merge(transicao);
					facadeContext.getEntityManager().remove(transicao);

				}
			}

			/**
			 * Recebe as ligações existentes, monta e grva as novas transições.
			 */
			StringTokenizer ligacoes = new StringTokenizer(facadeContext.getRequest().getParameter("ligacoes"), ";");
			while (ligacoes.hasMoreElements()) {
				StringTokenizer ligacaoToken = new StringTokenizer(ligacoes.nextToken(), ",");
				Integer fkEtapaAnterior = new Integer(ligacaoToken.nextToken());
				Integer fkProximaEtapa = new Integer(ligacaoToken.nextToken());
				Transicao transicao = new Transicao();
				transicao.setEtapaAnterior(Etapa.findByPrimaryKey(fkEtapaAnterior));
				transicao.setProximaEtapa(Etapa.findByPrimaryKey(fkProximaEtapa));
				facadeContext.getEntityManager().persist(transicao);
			}

			/**
			 * Atualiza a posição das etapas na tela do Workflow
			 */
			StringTokenizer posicoes = new StringTokenizer(facadeContext.getRequest().getParameter("posicoes"), ";");
			while (posicoes.hasMoreElements()) {
				String token = posicoes.nextToken();
				StringTokenizer posicaoToken = new StringTokenizer(token, ",");
				Integer pkEtapa = new Integer(posicaoToken.nextToken());
				Integer posX = new Integer(posicaoToken.nextToken());
				Integer posY = new Integer(posicaoToken.nextToken());
				Etapa etapa = Etapa.findByPrimaryKey(pkEtapa);
				etapa.setPosx(posX);
				etapa.setPosy(posY);
				etapa.setFluxo(Fluxo.findByPrimaryKey(OId));
				etapa = facadeContext.getEntityManager().merge(etapa);
				facadeContext.getEntityManager().persist(etapa);
			}

			//Verifica se o fluxo possui uma etapa do tipo UNICA, nesse caso ele é valido.
			List<Etapa> etapaUnica = Etapa.findEtapaByFkFluxoAndTipoAndAtivo(fluxo.getPkFluxo(), Etapa.UNICA);

			if (etapaUnica.isEmpty()) {

				Iterator<Etapa> result = Etapa.findEtapaByFkFluxoAndTipoAndAtivo(fluxo.getPkFluxo(), Etapa.PRE_PROCESSO, Etapa.SIM).listIterator();

				if (!result.hasNext()) {
					throw new FacadeInfoException("O Fluxo não pode ser validado, pois não existe um Início definido.\n " + "Favor criar uma etapa do tipo Pré-Processo.");
				}

				// result =
				// Etapa.findFluxoByFkFluxoAndTipoAndAtivo(fluxo.getPkFluxo(),
				// Etapa.ARQUIVAMENTO, Etapa.SIM);
				result = Etapa.findEtapaByFkFluxoAndDeferidoOrIndeferidoAndAtivo(fluxo.getPkFluxo(), Etapa.ARQUIVO_DEFERIDO, Etapa.ARQUIVO_INDEFERIDO, Etapa.SIM);

				if (!result.hasNext()) {
					throw new FacadeInfoException("O Fluxo não pode ser validado, pois não existe um Final definido.\n "
							+ "Favor criar pelo menos uma etapa do tipo Arquivamento.");
				}
			}
			
			fluxo.setValido(Fluxo.SIM);
			fluxo = facadeContext.getEntityManager().merge(fluxo);
			facadeContext.getEntityManager().persist(fluxo);
			facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
		} catch (FacadeInfoException ex) {
			throw new FacadeException(ex.getMessage());
		}
	}

}
