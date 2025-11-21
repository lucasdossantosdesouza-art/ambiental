package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Map;

import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeUpdateTipoDescontoTMF extends FacadeUpdate{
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
		StringBuilder qry = new StringBuilder();
		qry.append("select obj from TipoDescontoTMF obj ");
		qry.append("where obj.nome = :nome ");
		qry.append("and obj.pkTipoDescontoTMF <> :pkTipoDescontoTMF");
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("nome",facadeContext.getFields().get("nome") );
		parametros.put("pkTipoDescontoTMF", facadeContext.getRequest().getXOId());
		
		TipoDescontoTMF tipoDescontoTMF = (TipoDescontoTMF ) QueryUtil.getSingleResult(qry.toString(), parametros);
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
