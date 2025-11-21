package br.com.nexen.florestal.facade;

/**
 * Facade de insercao da entidade Pais
 */
import java.util.HashMap;
import java.util.Map;

import br.com.nexen.florestal.model.Estado;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeUpdateEstado extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		/**
		 * Verifica se existe um pais com mesmo nome
		 */
		StringBuilder qry = new StringBuilder();
		qry.append("select obj from Estado obj ");
		qry.append("where obj.nome = :nome ");
		qry.append("and obj.pais.pkPais = :fkPais ");
		qry.append("and obj.pkEstado <> :pkEstado");
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("nome", facadeContext.getFields().get("nome"));
		parametros.put("fkPais", facadeContext.getFields().get("fkPais"));
		parametros.put("pkEstado", facadeContext.getRequest().getXOId());
		
		Estado estado = (Estado) QueryUtil.getSingleResult(qry.toString(), parametros);
		if (estado != null) {
			throw new FacadeInfoException("Já existe um Estado com esse nome.");
		}
	}
}