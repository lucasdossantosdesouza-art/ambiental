/**
 * 
 */
package br.com.nexen.florestal.facade.load;

import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.florestal.model.TipoProcessoDocumento;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimento;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimentoCondicionanteGeral;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * Classe para carregar as informações do tipo de processo
 * 
 * @author Daniel Pires Martins
 * @since 15/07/2011
 */
public class LoadTipoProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade
	 * .XFacadeContext)
	 */
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext
				.getRequest().getSession());

		/**
		 * CARREGAR A LISTA DE DOCUMENTOS PARA EXIBIR O FORMULÁRIO PREENCHIDO
		 */
		Integer pkTipoProcesso = facadeContext.getRequest().getXOId();
		TipoProcesso tipoProcesso = TipoProcesso
				.findByPrimaryKey(pkTipoProcesso);

		session.put("tipoProcesso", tipoProcesso);

		List<TipoProcessoDocumento> listTipoProcessoDocumento = TipoProcessoDocumento
				.findByTipoProcesso(pkTipoProcesso);
		session.put("listTipoProcessoDocumento", listTipoProcessoDocumento);

		/**
		 * CARREGA OS TIPOS DE EMPREENDIMENTO
		 */
		List<TipoProcessoTipoEmpreendimento> listTipoProcessoTipoEmpreendimento = TipoProcessoTipoEmpreendimento
				.findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso(
						tipoProcesso, facadeContext.getEntityManager());
		session.put("listTipoProcessoTipoEmpreendimento",
				listTipoProcessoTipoEmpreendimento);


		/**
		 * CARREGA AS CONDICIONANTES DOS TIPOS DE EMPREENDIMENTO
		 */
		Map<Integer, List<TipoProcessoTipoEmpreendimentoCondicionanteGeral>> tipoEmpreendimentoCondicionantesGerais = new Hashtable<Integer, List<TipoProcessoTipoEmpreendimentoCondicionanteGeral>>(
				10);
		for (TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento : listTipoProcessoTipoEmpreendimento) {
			List<TipoProcessoTipoEmpreendimentoCondicionanteGeral> condicionantes = TipoProcessoTipoEmpreendimentoCondicionanteGeral
					.findByTipoProcessoTipoEmpreendimento(tipoProcesso,
							tipoProcessoTipoEmpreendimento
									.getTipoEmpreendimento());
			tipoEmpreendimentoCondicionantesGerais.put(tipoProcessoTipoEmpreendimento.getTipoEmpreendimento().getPkTipoEmpreendimento(), condicionantes);
		}
		session.put("mapTipoEmpreendimentoCondicionantes",
				tipoEmpreendimentoCondicionantesGerais);

		/**
		 * CARREGAR OS BLOCOS DE DETALHAMENTO DOS TIPOS DE EMPREENDIMENTO
		 */
		
//		Map<Integer, List<ProcessoEmpreendimentoDetalhamento>> tipoEmpreendimentoBlocoDetalhamento = new Hashtable<Integer, List<ProcessoEmpreendimentoDetalhamento>>(10);
//		for (TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento : listTipoProcessoTipoEmpreendimento) {
//			List<ProcessoEmpreendimentoDetalhamento> blocos = ProcessoEmpreendimentoDetalhamento
//					.findByPrimaryKey(pk)TipoProcessoTipoEmpreendimento(tipoProcesso,
//							tipoProcessoTipoEmpreendimento
//									.getTipoEmpreendimento());
//			tipoEmpreendimentoCondicionantesGerais.put(tipoProcessoTipoEmpreendimento.getTipoEmpreendimento().getPkTipoEmpreendimento(), condicionantes);
//		}1
		session.put("mapTipoEmpreendimentoCondicionantes",
				tipoEmpreendimentoCondicionantesGerais);
		
		
	}
}