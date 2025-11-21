package br.com.nexen.florestal.facade.update;

import java.util.Map;

import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.PendenciaProcesso;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.TipoProcesso.EmissaoLicenca;
import br.com.nexen.florestal.util.BeanUtil;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class UpdateProcessoEtapa3 extends EmptyFacade {
	
	 
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)	throws FacadeInfoException, FacadeErrorException, FacadeException, FacadeWarnException {
		Map<String, Object> blocosDetalhamento = facadeContext.getFields();

		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
//		facadeContext.getRequest().setXDestiny("/externo/Informativo/EditEtapa3.jsp");

		Processo processo = (Processo) session.get("processo");

		verificaTipoEmpreendimentoSetaAreaInformada(facadeContext.getFields(), processo);

		facadeContext.getRequest().getSession().setAttribute("blocosDetalhamento", blocosDetalhamento);
//		if(processo.getTipoProcesso().getEmissaoLicenca().equals(EmissaoLicenca.Automatico)){
//			facadeContext.getRequest().setXDestiny("/externo/Informativo/EditEtapa3.jsp");
//		}
		if(EmissaoLicenca.Manual.equals(processo.getTipoProcesso().getEmissaoLicenca())
				&& isPreProcesso(processo)
				|| (EmissaoLicenca.Automatico.equals(processo.getTipoProcesso().getEmissaoLicenca())
				&& !Licenca.Situacao.Emitida.equals(processo.getTipoProcesso().getEmissaoLicenca()))){
				facadeContext.getRequest().setXDestiny("/externo/Informativo/EditEtapa3.jsp");
		}
	}

	private boolean isPreProcesso(Processo processo) {
		return BeanUtil.allNotNull(processo, processo.getCaminho(), processo.getCaminho().getEtapa(), processo.getCaminho(), processo.getCaminho().getEtapa().getTipo())
				&& processo.getCaminho().getEtapa().getTipo().equals(Etapa.PRE_PROCESSO);

	}

	private void verificaTipoEmpreendimentoSetaAreaInformada(Map<String, Object> blocosDetalhamento, Processo processo) {
		String areaAutorizada = processo.getEmpreendimento().getAreaInformada().toString();
		areaAutorizada = areaAutorizada.replace(".", ",");
		switch (processo.getEmpreendimento().getTipoEmpreendimento().getItem()){
			case "9.7.2":
				blocosDetalhamento.put("AproveitamentoLenhoso_areaAutorizada", areaAutorizada);
				break;
			case "9.8.2":
				blocosDetalhamento.put("ExploracaoVegetal_areaAutorizada", areaAutorizada);
				break;
			case "9.10.3":
			case "9.10.4":
			case "9.10.5":
			case "9.10.6":
			case "9.10.7":
				blocosDetalhamento.put("SupressaoVegetal_areaAutorizada", areaAutorizada);
				break;
			case "9.10.8":
				blocosDetalhamento.put("SupressaoVegetalFaixaServidao_areaAutorizada", areaAutorizada);
				break;
			case "9.11.1":
			case "9.11.2":
			case "9.11.3":
			case "9.11.4":
			case "9.11.5":
			case "9.11.6":
			case "9.11.7":
			case "9.11.8":
			case "9.11.9":
				blocosDetalhamento.put("ComunicadoQueima_areaTotalQueimaControlada", areaAutorizada);
				break;
			case "9.13.0":
				blocosDetalhamento.put("Prade_areaProjeto", areaAutorizada);
				break;
			case "9.14.1":
				blocosDetalhamento.put("ManejoFlorestal_areaAutorizada", areaAutorizada);
				break;
			case "9.9.0":
			case "9.9.1":
				blocosDetalhamento.put("Reflorestamento_areaAutorizadaCorte", areaAutorizada);
				break;
			case "9.12.2":
				blocosDetalhamento.put("Ccrf_areaProjetoReflorestamento", areaAutorizada);
				break;
			default:
				return;

		}
	}
}