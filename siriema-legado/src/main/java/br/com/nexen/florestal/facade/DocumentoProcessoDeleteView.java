package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.ProcessoDocumento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.XContext;

import java.io.File;
import java.util.Map;


/*
	Remove do banco ao passar o pkDocumento.
 */
public class DocumentoProcessoDeleteView extends EmptyFacade {

	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		if (facadeContext.getFields().get("pkDocumento") == null) {
			FacadeUtil.sendAjaxMessage(facadeContext, "O identificador do arquivo não foi informado, arquivo não removido ou inexistente.");
			return;
		}

		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Map<String, ProcessoDocumento> documentos = (Map<String, ProcessoDocumento>) session.get("documentos");

		ProcessoDocumento processoDocumento = documentos.get(facadeContext.getFields().get("pkDocumento"));
		if(processoDocumento==null || processoDocumento.getArquivo()==null){
			FacadeUtil.sendAjaxMessage(facadeContext, "Sem permissão para remover ou arquivo inexistente.");
			return;
		}

		File file = new File(XContext.getRealUploadedPath(processoDocumento.getArquivo()));
		if(!file.delete()){
			FacadeUtil.sendAjaxMessage(facadeContext, "Sem permissão para remover ou arquivo inexistente.");
			return;
		}
		processoDocumento.setArquivo(null);

		facadeContext.getEntityManager().merge(processoDocumento);

		FacadeUtil.sendAjaxMessage(facadeContext, "ok");
	}

}
