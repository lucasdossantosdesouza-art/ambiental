package br.com.nexen.florestal.facade.insert;

import java.util.Map;

import br.com.nexen.florestal.model.*;
import org.apache.commons.lang.StringUtils;

import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XMessage;

public class FacadeProcessoEtapa3 extends EmptyFacade {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeInfoException, FacadeErrorException, FacadeException, FacadeWarnException {

		// verifica se todos os documentos foram preenchidos
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		Processo processo = (Processo) session.get("processo");

		Map<String, ProcessoDocumento> map = (Map<String, ProcessoDocumento>) session.get("documentos");
		Integer fkTipoProcesso = processo.getTipoProcesso().getPkTipoProcesso();
		Integer fkTipoEmpreendimento = processo.getEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento();

		for (ProcessoDocumento processoDocumento : map.values()) {
			Integer fkDocumento = processoDocumento.getDocumento().getPkDocumento();
			TipoProcessoTipoEmpreendimentoDocumento tipoProcessoTipoEmpreendimentoDocumento = TipoProcessoTipoEmpreendimentoDocumento.findByTipoProcessoTipoEmpreendimentobyDocumento(fkTipoProcesso, fkTipoEmpreendimento, fkDocumento);

			boolean docObrigatorio = false;
			if(processoDocumento.getPessoaGRF() != null) {
				docObrigatorio = true;
			}else if(tipoProcessoTipoEmpreendimentoDocumento!=null){
				docObrigatorio = tipoProcessoTipoEmpreendimentoDocumento.isDocObrigatorio();
			}else{
				TipoProcessoDocumento tipoProcessoDocumento = TipoProcessoDocumento.findTipoProcessoDocumentoByTipoProcessoAndDocumento(fkTipoProcesso, fkDocumento);
				if(tipoProcessoDocumento!=null){
					docObrigatorio = tipoProcessoDocumento.isDocObrigatorio();
				}
			}

			if (StringUtils.isEmpty(processoDocumento.getArquivo()) && docObrigatorio) {
				new XMessage(XMessage.INFO, "Favor anexar os arquivos que são obrigatórios", facadeContext);
				session.put("mensagemDeErro", true);

				if (processo.getPkProcesso() == null) {
					facadeContext.getRequest().setXDestiny("/externo/Informativo/Etapa3.jsp");

				} else {
					facadeContext.getRequest().setXDestiny("/externo/Informativo/EditEtapa3.jsp");
				}

				return;

			}
		}
	}
}
