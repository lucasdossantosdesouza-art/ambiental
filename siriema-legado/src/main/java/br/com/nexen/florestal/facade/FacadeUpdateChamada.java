package br.com.nexen.florestal.facade;

import java.io.File;

import br.com.nexen.florestal.model.Chamada;
import br.com.nexen.florestal.util.AcentoUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.DateUtil;
import br.com.nexen.xfweb.util.XContext;

public class FacadeUpdateChamada extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		if (facadeContext.getRequest().getParameter("parametros") == null){
			/**
			 * Insere o arquivo na pasta Recursos, renomeado e sem acentos
			 */
			String field = "imagem";
			String nomeArquivo = (String) facadeContext.getFields().get(field);
			XContext.logger.debug(nomeArquivo);
			if (nomeArquivo != null){
			File file = new File(XContext.getRealUploadedPath(nomeArquivo));
				String novoNomeArquivo = AcentoUtil.RemoveAcento(nomeArquivo);
				XContext.logger.debug(novoNomeArquivo);
				file.renameTo(new File(XContext.getRealUploadedPath(novoNomeArquivo)));
				facadeContext.getFields().remove(field);
				facadeContext.getFields().put(field, novoNomeArquivo);
			}

			/** DATA DE PUBLICACAO = DATA ATUAL * */
			String dataPublicacao = DateUtil.getCurrentDateTime();
			Integer publicada = new Integer(facadeContext.getFields().get("publicada").toString());
			if (publicada.intValue() == Chamada.PUBLICADA) {
				facadeContext.getFields().put("dataPublicacao", dataPublicacao);
				XContext.logger.debug("data publicacao = " + dataPublicacao);
			}
		} else {
			facadeContext.getRequest().setXDestiny("florestal/Chamada/CloseWindow.jsp"+facadeContext.getRequest().getParameter("parametros").toString());	
		}
	}
}
