package br.com.nexen.florestal.facade.insert;

import java.io.File;

import br.com.nexen.florestal.util.AcentoUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.DateUtil;
import br.com.nexen.xfweb.util.XContext;

public class FacadeInsertChamada extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		/**
		 * Insere o arquivo na pasta Recursos, renomeado e sem acentos
		 */
		String field = "imagem";
		String nomeArquivo = (String) facadeContext.getFields().get(field);
		if (nomeArquivo != null){
			File file = new File(XContext.getRealUploadedPath(nomeArquivo));
			String novoNomeArquivo = AcentoUtil.RemoveAcento(nomeArquivo);
			file.renameTo(new File(XContext.getRealUploadedPath(novoNomeArquivo)));
			facadeContext.getFields().remove(field);
			facadeContext.getFields().put(field, novoNomeArquivo);
		}

		/** DATA DE PUBLICACAO = DATA ATUAL * */
		String dataPublicacao = DateUtil.getCurrentDateTime();
		facadeContext.getFields().put("dataPublicacao", dataPublicacao);
		XContext.logger.debug("data publicacao = " + dataPublicacao);
	}
}
