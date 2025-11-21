package br.com.nexen.florestal.facade;

import java.io.File;
import java.util.Map;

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

public class DocumentoProcessoDelete extends EmptyFacade {

	/**
	 * 
	 */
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
		ProcessoDocumento pd = documentos.get(facadeContext.getFields().get("pkDocumento").toString());
		if(pd==null || pd.getArquivo()==null){
			FacadeUtil.sendAjaxMessage(facadeContext, "Sem permissão para remover ou arquivo inexistente.");
			return;
		}
		File file = new File(XContext.getRealUploadedPath(pd.getArquivo()));
		if(!file.delete()){
			FacadeUtil.sendAjaxMessage(facadeContext, "Sem permissão para remover ou arquivo inexistente.");
			return;
		}
		pd.setArquivo(null);

		if(pd.getPkProcessoDocumento() != null){
			facadeContext.getEntityManager().merge(pd);
		}

		FacadeUtil.sendAjaxMessage(facadeContext, "ok");
	}

}
