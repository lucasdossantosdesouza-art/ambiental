package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;

public class FacadeInsertTipoDescontoTMF extends FacadeInsert{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeWarnException, FacadeErrorException, FacadeInfoException, FacadeException {
		
		/**
		 * Verifica se já existe um registro com o nome informado
		 */
		TipoDescontoTMF tipoDescontoTMF = TipoDescontoTMF.findTipoDescontoTMFByNome(facadeContext.getFields().get("nome").toString());
		if (tipoDescontoTMF != null) {
			throw new FacadeInfoException(
					"Já existe um tipo de desconto com esse nome.");
		}
		/**
		 * Verifica se o percentual informado é válido
		 */
		Double percentual = NumberUtil.convertToDouble(facadeContext.getFields().get("percentual").toString());
		
		if (percentual < 0.0 || percentual > 100.0 ){
			throw new FacadeWarnException("Informe um percentual válido (entre 0 e 100).");
		}
	}
}
