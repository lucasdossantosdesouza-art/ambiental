package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.ProcessoDocumento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.FacadeUtil;

import java.util.Date;
import java.util.Map;

public class DocumentoProcessoViewFacade extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		Map<String, Object> fields = facadeContext.getFields();
		
		if(fields.get("pkDocumento")==null){
			FacadeUtil.sendAjaxMessage(facadeContext, "Favor informar o documento que está sendo entregue.");
		}
		
		if(fields.get("arquivo")==null){
			FacadeUtil.sendAjaxMessage(facadeContext, "Favor informar o arquivo digital do documento que está sendo entregue.");
		}

		// Pega a colecao de documentos na memoria
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Map<String, ProcessoDocumento> processoDocumentos = (Map<String, ProcessoDocumento>) session.get("documentos");
		ProcessoDocumento processoDocumento = processoDocumentos.get(fields.get("pkDocumento"));

		processoDocumento.setArquivo(fields.get("arquivo").toString());
		processoDocumento.setDataCriacao(new Date());
		facadeContext.getEntityManager().merge(processoDocumento);
		processoDocumentos.put(processoDocumento.getKeyDocumentoParticipante(), processoDocumento);

		facadeContext.getRequest().setRedirectType(XRequest.DISPATCH);
		FacadeUtil.sendAjaxMessage(facadeContext, fields.get("arquivo").toString());
	}
	
}
