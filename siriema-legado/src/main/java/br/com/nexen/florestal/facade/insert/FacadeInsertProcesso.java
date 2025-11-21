package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.TipoProcesso.Cobranca;
import br.com.nexen.florestal.model.TipoProcesso.EmissaoLicenca;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;

public class FacadeInsertProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeWarnException, FacadeErrorException, FacadeException {
		Processo processo = (Processo) facadeContext.getRequest().getSession().getAttribute("processo");
		ProcessoBO processoBO = new ProcessoBO(facadeContext);
		processoBO.insert(processo);
		if (EmissaoLicenca.Manual.equals(processo.getTipoProcesso().getEmissaoLicenca())) {
			FacadeUtil.sendMessage(facadeContext, "Solicitação realizada com sucesso. Selecione o PRÉ-PROCESSO e " +
					"clique no botão \"Solicitar Guia Recolhimento\". Siga os procedimentos que serão exibidos nessa " +
					"opção e aguarde a guia de recolhimento ser enviada por e-mail.");
		} else if(EmissaoLicenca.Automatico.equals(processo.getTipoProcesso().getEmissaoLicenca()) && Cobranca.Emissao_Boleto.equals(processo.getTipoProcesso().getCobranca())){
			FacadeUtil.sendMessage(facadeContext, "Solicitação realizada com sucesso. Selecione o PRÉ-PROCESSO e " +
					"clique no botão \"Solicitar Guia Recolhimento\". Siga os procedimentos que serão exibidos nessa " +
					"opção e aguarde a guia de recolhimento ser enviada por e-mail. Antes de Solicitar a guia, imprima " +
					"o Rascunho de sua Licença para conferência dos dados preenchidos, utilizando o botão \"Imprimir Licença\"");
		} else {
			FacadeUtil.sendMessage(facadeContext, "Solicitação realizada com sucesso. Sua licença já está disponível para impressão.");
		}
	}
}
