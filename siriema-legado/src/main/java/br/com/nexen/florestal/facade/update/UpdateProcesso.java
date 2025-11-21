package br.com.nexen.florestal.facade.update;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;

public class UpdateProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		/**
		 * Pega o gerenciador de sessao.
		 */
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		/**
		 * Recupera o processo
		 */
		Processo processo = (Processo) session.get("processo");

		/**
		 * Recupera o BO de processo
		 */
		ProcessoBO processoBO = new ProcessoBO(facadeContext);

		/**
		 * Persiste o processo
		 */
		processoBO.update(processo);

		if(processo.getDataFormacao()==null) {
            if (TipoProcesso.EmissaoLicenca.Manual.equals(processo.getTipoProcesso().getEmissaoLicenca())) {
            	if (Processo.StatusPagamento.Pago.equals(processo.getStatusPagamento()) || Processo.StatusPagamento.Isento.equals(processo.getStatusPagamento())) {
					FacadeUtil.sendMessage(facadeContext, "Solicitação realizada com sucesso.");
				} else {
					FacadeUtil.sendMessage(facadeContext, "Solicitação realizada com sucesso. Selecione o PRÉ-PROCESSO e " +
							"clique no botão \"Solicitar Guia Recolhimento\". Siga os procedimentos que serão exibidos nessa " +
							"opção e aguarde a guia de recolhimento ser enviada por e-mail.");
				}
            } else if(TipoProcesso.EmissaoLicenca.Automatico.equals(processo.getTipoProcesso().getEmissaoLicenca()) && TipoProcesso.Cobranca.Emissao_Boleto.equals(processo.getTipoProcesso().getCobranca())){
                FacadeUtil.sendMessage(facadeContext, "Solicitação realizada com sucesso. Selecione o PRÉ-PROCESSO e " +
                        "clique no botão \"Solicitar Guia Recolhimento\". Siga os procedimentos que serão exibidos nessa " +
                        "opção e aguarde a guia de recolhimento ser enviada por e-mail. Antes de Solicitar a guia, imprima " +
                        "o Rascunho de sua Licença para conferência dos dados preenchidos, utilizando o botão \"Imprimir Licença\"");
            } else {
                FacadeUtil.sendMessage(facadeContext, "Solicitação realizada com sucesso. Sua licença já está disponível para impressão.");
            }
		}else{
			FacadeUtil.sendMessage(facadeContext, "Solicitação realizada com sucesso.");
		}

	}

}
