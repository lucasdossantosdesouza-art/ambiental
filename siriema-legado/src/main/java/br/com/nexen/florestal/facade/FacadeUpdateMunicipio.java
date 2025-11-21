package br.com.nexen.florestal.facade;

/**
 * Facade de insercao da entidade Pais
 */
import java.util.HashMap;
import java.util.Map;

import br.com.nexen.florestal.model.Municipio;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeUpdateMunicipio extends FacadeUpdate {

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
		qry.append("select obj from Municipio obj ");
		qry.append("where obj.nome = :nome ");
		qry.append("and obj.estado.pkEstado = :fkEstado ");
		qry.append("and obj.pkMunicipio <> :pkMunicipio ");
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("nome", facadeContext.getFields().get("nome"));
		parametros.put("fkEstado", facadeContext.getFields().get("fkEstado"));
		parametros.put("pkMunicipio", facadeContext.getRequest().getXOId());
		
		Municipio municipio = (Municipio) QueryUtil.getSingleResult(qry.toString(), parametros);
		if (municipio != null) {
			throw new FacadeInfoException(
					"Já existe um Município com esse nome.");
		}
	}
}